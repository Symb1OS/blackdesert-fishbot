package ru.namibios.bdofishbot.bot.state;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.command.Command;
import ru.namibios.bdofishbot.bot.command.DebufStatus;
import ru.namibios.bdofishbot.bot.service.input.InputService;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.*;


@RunWith(MockitoJUnitRunner.class)
public class DebufStateTest {

    @Mock
    private FishBot fishBot;

    @Mock
    private InputService inputService;

    @Mock
    private DebufStatus debufStatus;

    private DebufState debufState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(inputService);
        debufState = new DebufState(fishBot);
        java.lang.reflect.Field field = DebufState.class.getDeclaredField("debufStatus");
        field.setAccessible(true);
        field.set(debufState, debufStatus);
    }

    @Test
    public void testDebufDay() throws IOException {

        when(debufStatus.getKey()).thenReturn("DAY");

        debufState.onStep();

        verify(debufStatus).getKey();
        verify(inputService).send(isA(Command.class));
        verify(fishBot).call();

    }

    @Test
    public void testDebufNight() throws IOException {

        when(debufStatus.getKey()).thenReturn("NIGHT");

        debufState.onStep();

        verify(debufStatus).getKey();
        verify(inputService).send(isA(Command.class));
        verify(fishBot).call();

    }

    @Test
    public void testEmpty() throws IOException {

        when(debufStatus.getKey()).thenReturn("");

        debufState.onStep();

        verify(debufStatus).getKey();
        verifyNoMoreInteractions(debufStatus, inputService);

    }
}