package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.utils.DelayUtils;
import ru.namibios.bdofishbot.utils.TimeUtils;

@Slf4j
public class DeferredStartState extends State {
    public DeferredStartState(FishBot fishBot) {
        super(fishBot);

        if (Application.getInstance().TASK_START().isActive()) {
            log.info("Bot starting over " + TimeUtils.getStringTime(Application.getInstance().TASK_START().getDelay()));
        }
    }

    @Override
    public void onStep() {

        if (!Application.getInstance().TASK_START().isActive() || timer.isOver(Application.getInstance().TASK_START().getDelay())) {
            fishBot.setState(new UseSlotState(fishBot));
            return;
        }

        DelayUtils.delay(1000);
    }
}
