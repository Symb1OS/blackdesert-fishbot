package ru.namibios.bdofishbot.bot.state;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.Timer;
import ru.namibios.bdofishbot.bot.command.WaitFish;
import ru.namibios.bdofishbot.bot.service.HttpService;
import ru.namibios.bdofishbot.bot.service.input.InputService;
import ru.namibios.bdofishbot.cli.Application;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class WaitFishStateTest {

    @Mock
    private FishBot fishBot;

    @Mock
    private Timer timer;

    @Mock
    private InputService inputService;

    private WaitFishState waitFishState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(inputService);
        when(fishBot.getStats()).thenReturn(mock(Stats.class));
        when(fishBot.getHttpService()).thenReturn(mock(HttpService.class));
        waitFishState = new WaitFishState(fishBot);
        java.lang.reflect.Field field = State.class.getDeclaredField("timer");
        field.setAccessible(true);
        field.set(waitFishState, timer);
    }

    @Test
    public void testBite() throws IOException {

        Mockito.when(inputService.send(any(WaitFish.class))).thenReturn(true);

        waitFishState.onStep();

        Mockito.verify(inputService).send(isA(WaitFish.class));
        Mockito.verify(fishBot).setState(isA(CutFishState.class));

    }

    @Test
    public void testChangeRod() throws IOException {

        Mockito.when(inputService.send(any(WaitFish.class))).thenReturn(false);
        Mockito.when(timer.isOver(Application.getInstance().TIME_CHANGE_ROD())).thenReturn(true);

        waitFishState.onStep();

        Mockito.verify(inputService).send(isA(WaitFish.class));
        Mockito.verify(timer).isOver(Application.getInstance().TIME_CHANGE_ROD());
        Mockito.verify(fishBot).setState(isA(ChangeRodState.class));

    }
}