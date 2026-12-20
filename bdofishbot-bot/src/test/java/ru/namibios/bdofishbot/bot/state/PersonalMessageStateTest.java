package ru.namibios.bdofishbot.bot.state;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.command.Command;
import ru.namibios.bdofishbot.bot.command.PersonalMessage;
import ru.namibios.bdofishbot.bot.service.input.InputService;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class PersonalMessageStateTest {

    @Mock
    private FishBot fishBot;

    @Mock
    private PersonalMessage pm;

    @Mock
    private InputService inputService;

    private PersonalMessageState personalMessageState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(inputService);
        personalMessageState = new PersonalMessageState(fishBot);
        java.lang.reflect.Field field = PersonalMessageState.class.getDeclaredField("pm");
        field.setAccessible(true);
        field.set(personalMessageState, pm);
    }

    @Test
    public void testDetectedAutoFish() {

        Application.getInstance().setProperty("bot.pm.event.autofish","true");
        Application.getInstance().setProperty("bot.pm.event.exitgame","false");

        when(pm.isDetected()).thenReturn(true);
        when(fishBot.isPmDetected()).thenReturn(false);

        personalMessageState.onStep();

        verify(fishBot).notifyUser(Message.RECEIVED_PRIVATE_MESSAGE);
        verify(fishBot).notifyUser(Message.TURN_AUTOFISH);
        verify(fishBot).setRunned(false);

        verify(fishBot).setPmDetected(true);
        verify(fishBot).setState(isA(SelfThiefState.class));

    }

    @Test
    public void testDetectedExitGame() throws IOException {

        Application.getInstance().setProperty("bot.pm.event.autofish","false");
        Application.getInstance().setProperty("bot.pm.event.exitgame","true");

        when(pm.isDetected()).thenReturn(true);
        when(fishBot.isPmDetected()).thenReturn(false);

        personalMessageState.onStep();

        verify(fishBot).notifyUser(Message.RECEIVED_PRIVATE_MESSAGE);
        verify(fishBot).notifyUser(Message.EXIT_GAME);
        verify(fishBot).setRunned(false);
        verify(inputService).send(any(Command.class));

        verify(fishBot).setPmDetected(true);
        verify(fishBot).setState(isA(SelfThiefState.class));
    }
}