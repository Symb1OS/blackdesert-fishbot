package ru.namibios.bdofishbot.bot.state;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.command.Captcha;
import ru.namibios.bdofishbot.bot.command.Command;
import ru.namibios.bdofishbot.bot.service.input.InputService;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class CaptchaStateTest {

    @Mock
    private InputService inputService;

    @Mock
    private FishBot fishBot;

    @Mock
    private Captcha captcha;

    private CaptchaState captchaState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(inputService);
        when(fishBot.getStats()).thenReturn(mock(Stats.class));
        captchaState = new CaptchaState(fishBot);
        java.lang.reflect.Field field = CaptchaState.class.getDeclaredField("captcha");
        field.setAccessible(true);
        field.set(captchaState, captcha);
    }

    @Test
    public void testSendToInput() throws IOException {

        when(captcha.getKey()).thenReturn("wasd");
        when(inputService.send(any(Command.class))).thenReturn(true);

        captchaState.onStep();

        verify(captcha).getKey();
        verify(inputService).send(isA(Command.class));
        verify(fishBot).setState(isA(StatusCaptchaState.class));

    }

    @Test
    public void testReturnToStart() throws IOException {

        when(captcha.getKey()).thenReturn("");
        when(inputService.send(any(Command.class))).thenReturn(false);

        captchaState.onStep();

        verify(captcha).getKey();
        verify(inputService).send(isA(Command.class));
        verify(fishBot).setState(isA(StartFishState.class));

    }

    @Test
    public void testEndWork() {

        when(captcha.getKey()).thenReturn("Client need update");

        captchaState.onStep();

        verify(captcha).getKey();
    }
}