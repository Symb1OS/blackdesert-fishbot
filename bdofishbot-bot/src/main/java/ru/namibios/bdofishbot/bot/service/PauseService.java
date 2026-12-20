package ru.namibios.bdofishbot.bot.service;

import org.apache.commons.lang3.time.DurationFormatUtils;
import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.HotSlot;
import ru.namibios.bdofishbot.bot.Timer;
import ru.namibios.bdofishbot.utils.DelayUtils;

@Slf4j
public class PauseService {
    private Timer timer;

    private HotSlot hotSlot;

    public PauseService(HotSlot hotSlot) {
        this.hotSlot = hotSlot;
        this.timer = new Timer();
    }

    public void rest(){

        long periodWithRandom = hotSlot.getPeriodWithRandom();
        log.info("Paused work on " + format(periodWithRandom));

        DelayUtils.delay(periodWithRandom);

        timer.reset();

        log.info("Continue work.. Next pause over " + format(hotSlot.getDelay()) + " - " + format(hotSlot.getRandomDelay()));
    }

    private String format(long time){
        return DurationFormatUtils.formatDuration(time, "HH:mm:ss.S");
    }

    public boolean isReady() {
        return hotSlot.isActive() && timer.isOver(hotSlot.getDelayWithRandom());
    }

}