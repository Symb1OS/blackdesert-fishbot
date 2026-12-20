package ru.namibios.bdofishbot.bot.state;

import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.command.Command;
import ru.namibios.bdofishbot.bot.service.SlotService;
import ru.namibios.bdofishbot.bot.service.input.InputService;
import ru.namibios.bdofishbot.cli.Application;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class SlotTaskModeStateTest {

    @Mock
    private FishBot fishBot;

    @Mock
    private InputService inputService;

    @Mock
    private SlotService slotService;

    private SlotTaskModeState slotTaskModeState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(inputService);
        when(fishBot.getSlotService()).thenReturn(slotService);
        slotTaskModeState = new SlotTaskModeState(fishBot);
    }

    @Test
    @Ignore
    public void testSlotReadyWithCalendar() throws IOException {

        Application.getInstance().setProperty("bot.state.skip_calendar", "true");

        when(slotService.isActiveTasks()).thenReturn(true);
        when(slotService.isReady()).thenReturn(true);
        when(slotService.getKey()).thenReturn("1");
        when(inputService.send(any(Command.class))).thenReturn(true);

        slotTaskModeState.onStep();

        verify(slotService).isReady();
        verify(fishBot).call();
        verify(slotService).getKey();
        verify(inputService,times(2)).send(any(Command.class));

    }

    @Test
    public void testSlotReadyWithoutCalendar() throws IOException {

        Application.getInstance().setProperty("bot.state.skip_calendar", "false");

        when(slotService.isActiveTasks()).thenReturn(true);
        when(slotService.isReady()).thenReturn(true);
        when(slotService.getKey()).thenReturn("1");
        when(inputService.send(any(Command.class))).thenReturn(true);

        slotTaskModeState.onStep();

        verify(slotService).isReady();
        verify(fishBot).call();
        verify(slotService).getKey();
        verify(inputService).send(any(Command.class));

    }

    @Test
    public void testNoActiveSlot() {

        when(slotService.isActiveTasks()).thenReturn(false);

        slotTaskModeState.onStep();

        verify(fishBot).setRunned(false);

    }

}