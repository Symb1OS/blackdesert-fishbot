package ru.namibios.bdofishbot.bot.state;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.command.FishLoot;
import ru.namibios.bdofishbot.bot.service.input.InputService;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.isA;


import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class FilterLootStateTest {

    @Mock
    private FishBot fishBot;

    @Mock
    private InputService inputService;

    private FilterLootState filterLootState;

    @Before
    public void setUp() throws Exception {
        when(fishBot.getInputService()).thenReturn(inputService);
        when(fishBot.getStats()).thenReturn(mock(Stats.class));
        filterLootState = new FilterLootState(fishBot);
    }

    @Test
    public void testFilter() throws IOException {

        filterLootState.onStep();

        verify(fishBot).setState(isA(StartFishState.class));
    }

    @Test
    public void testException() throws Exception {

        Stats failingStats = mock(Stats.class);
        doThrow(new NullPointerException("test")).when(failingStats).initFilterLootEnd();
        java.lang.reflect.Field field = FilterLootState.class.getDeclaredField("stats");
        field.setAccessible(true);
        field.set(filterLootState, failingStats);

        filterLootState.onStep();

        verify(fishBot, org.mockito.Mockito.times(2)).setState(isA(StartFishState.class));
    }
}