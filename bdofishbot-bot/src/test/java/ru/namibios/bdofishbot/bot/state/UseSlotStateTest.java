package ru.namibios.bdofishbot.bot.state;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.command.Command;
import ru.namibios.bdofishbot.bot.command.ShortCommand;
import ru.namibios.bdofishbot.bot.service.SlotService;
import ru.namibios.bdofishbot.bot.service.input.InputService;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

@RunWith(MockitoJUnitRunner.class)
public class UseSlotStateTest {

    @Mock
    private FishBot fishBot;

    @Mock
    private InputService inputService;

    @Mock
    private SlotService slotService;

    private UseSlotState useSlotState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(inputService);
        when(fishBot.getStats()).thenReturn(mock(Stats.class));
        when(fishBot.getSlotService()).thenReturn(slotService);
        useSlotState = new UseSlotState(fishBot);
    }

    @Test
    public void testUseSlot() throws IOException {

        when(slotService.isReady()).thenReturn(true);
        when(slotService.getKey()).thenReturn("1");
        when(inputService.send(any(Command.class))).thenReturn(true);

        useSlotState.onStep();

        verify(slotService).isReady();
        verify(slotService).getKey();
        verify(inputService).send(any(Command.class));
        verify(fishBot).setState(isA(StartFishState.class));

    }

    @Test
    public void testStop() {

        when(slotService.isReady()).thenReturn(true);
        when(slotService.getKey()).thenReturn(ShortCommand.STOP.getKey());
        doNothing().when(fishBot).setRunned(false);

        useSlotState.onStep();

        verify(slotService).isReady();
        verify(slotService).getKey();
        verify(fishBot).setRunned(false);
        verify(fishBot).setState(isA(StartFishState.class));

    }

    @Test
    public void testExit() throws IOException {

        when(slotService.isReady()).thenReturn(true);
        when(slotService.getKey()).thenReturn(ShortCommand.EXIT.getKey());
        doNothing().when(fishBot).setRunned(false);

        useSlotState.onStep();

        verify(slotService).isReady();
        verify(slotService).getKey();

        verify(inputService).send(any(Command.class));

        verify(fishBot).setRunned(false);
        verify(fishBot).setState(isA(StartFishState.class));

    }
}