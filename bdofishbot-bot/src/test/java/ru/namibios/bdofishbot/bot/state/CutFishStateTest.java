package ru.namibios.bdofishbot.bot.state;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.Timer;
import ru.namibios.bdofishbot.bot.command.Line;
import ru.namibios.bdofishbot.bot.service.input.InputService;
import ru.namibios.bdofishbot.cli.Application;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class CutFishStateTest {

    @Mock
    private FishBot fishBot;

    @Mock
    private Timer timer;

    @Mock
    private InputService inputService;

    private CutFishState cutFishState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(inputService);
        when(fishBot.getStats()).thenReturn(mock(Stats.class));
        cutFishState = new CutFishState(fishBot);
        java.lang.reflect.Field field = State.class.getDeclaredField("timer");
        field.setAccessible(true);
        field.set(cutFishState, timer);
    }

    @Test
    public void testCutFish() throws IOException {

        when(inputService.send(any(Line.class))).thenReturn(true);

        cutFishState.onStep();

        verify(inputService).send(isA(Line.class));
        verify(fishBot).setState(isA(StatusCutState.class));

    }

    @Test
    public void testChangeRod() throws IOException {

        Mockito.when(inputService.send(any(Line.class))).thenReturn(false);
        Mockito.when(timer.isOver(Application.getInstance().TIME_CHANGE_ROD())).thenReturn(true);

        cutFishState.onStep();

        Mockito.verify(inputService).send(isA(Line.class));
        Mockito.verify(timer).isOver(Application.getInstance().TIME_CHANGE_ROD());
        Mockito.verify(fishBot).setState(isA(ChangeRodState.class));

    }

}