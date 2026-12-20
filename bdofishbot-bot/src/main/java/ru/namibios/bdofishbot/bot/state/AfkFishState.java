package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.command.Command;
import ru.namibios.bdofishbot.bot.command.WaitFish;
import ru.namibios.bdofishbot.bot.service.SlotService;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

@Slf4j
public class AfkFishState extends State {
    private final SlotService slotService;

    public AfkFishState(FishBot fishBot) {
        super(fishBot);

        this.beforeStart = Application.getInstance().DELAY_BEFORE_AFK_FISH();
        this.afterStart = Application.getInstance().DELAY_AFTER_AFK_FISH();

        this.slotService = fishBot.getSlotService();
    }

    @Override
    public boolean onPremium() {
        if (!Application.getUser().isPremium()) {
            log.info("Use slots/tasks available only for premium user");
            return false;
        }

        return true;
    }

    @Override
    public void onStep() {

        try {

            Command command = new WaitFish(Application.getInstance().SPACE());
            if (command.getKey().isEmpty()) {
                timer.reset();
            }

            if (timer.isOver(Application.getInstance().TIME_CHANGE_AFK_FISH_ROD())) {
                 fishBot.setState(new ChangeRodState(fishBot));
            }

            if (slotService.isReady()) {
                log.info("Slot ready.. Use");

                fishBot.call();

                String key = slotService.getKey();
                inputService.send(() -> key);
            }

        } catch (Exception e) {
            log.info(String.format(Message.LOG_FORMAT_ERROR, e));
            log.error(ExceptionUtils.getString(e));
        }

    }
}
