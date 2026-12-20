package ru.namibios.bdofishbot.bot.state;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.Timer;
import ru.namibios.bdofishbot.bot.service.HttpService;
import ru.namibios.bdofishbot.bot.service.StatusService;
import ru.namibios.bdofishbot.bot.status.Status;
import ru.namibios.bdofishbot.bot.template.StatusCaptchaTemplate;
import ru.namibios.bdofishbot.cli.Application;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class StatusCaptchaStateTest {

    @Mock
    private FishBot fishBot;

    @Mock
    private StatusService statusService;

    @Mock
    private HttpService httpService;

    private StatusCaptchaState statusCaptchaState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(null);
        when(fishBot.getStats()).thenReturn(mock(Stats.class));
        statusCaptchaState = new StatusCaptchaState(fishBot, "file");
        java.lang.reflect.Field statusField = StatusCaptchaState.class.getDeclaredField("statusService");
        statusField.setAccessible(true);
        statusField.set(statusCaptchaState, statusService);
        java.lang.reflect.Field httpField = StatusCaptchaState.class.getDeclaredField("httpService");
        httpField.setAccessible(true);
        httpField.set(statusCaptchaState, httpService);
    }

/*    @Test
    public void testSuccess() {

        when(statusService.getTemplate(any(Status.class))).thenReturn(StatusCaptchaTemplate.SUCCESS);

        statusCaptchaState.onStep();

        verify(statusService).getTemplate(isA(Status.class));
        verify(fishBot).setState(isA(FilterLootState.class));

    }*/

    @Test
    public void testFailure() throws IOException {

        String name = "file";

        when(statusService.getTemplate(any(Status.class))).thenReturn(StatusCaptchaTemplate.FAILED);

        statusCaptchaState.setFilename(name);
        statusCaptchaState.onStep();

        verify(statusService).getTemplate(isA(Status.class));
        verify(fishBot).setState(isA(StartFishState.class));
        verify(httpService).markFail(name);

    }

    @Test
    public void testTransitionsToFilterLootWhenParsingTimeoutIsOver() throws Exception {

        long maxTime = Application.getInstance().STATE_STATUS_CAPTCHA_MAX_TIME();

        when(statusService.getTemplate(any(Status.class))).thenReturn(null);

        Timer expiredTimer = new Timer() {
            @Override
            public boolean isOver(long period) {
                return true;
            }
        };
        java.lang.reflect.Field timerField = State.class.getDeclaredField("timer");
        timerField.setAccessible(true);
        timerField.set(statusCaptchaState, expiredTimer);

        statusCaptchaState.onStep();

        verify(statusService).getTemplate(isA(Status.class));
        verify(fishBot).setState(isA(FilterLootState.class));
        verify(fishBot, never()).setState(isA(StartFishState.class));
        Assert.assertTrue("Configured captcha timeout must be positive", maxTime > 0);
    }

    @Test
    public void testThrowException(){

        when(statusService.getTemplate(any(Status.class))).thenThrow(new NullPointerException("Test Exception"));

        statusCaptchaState.onStep();

        verify(fishBot).setState(isA(FilterLootState.class));
    }

}