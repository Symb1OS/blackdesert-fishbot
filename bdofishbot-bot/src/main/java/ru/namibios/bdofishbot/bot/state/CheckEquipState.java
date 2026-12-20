package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.command.Command;
import ru.namibios.bdofishbot.bot.command.WaitFish;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

@Slf4j
public class CheckEquipState extends State {
    private int cntActivityButton = 0;

    public CheckEquipState(FishBot fishBot) {
        super(fishBot);

        this.beforeStart = Application.getInstance().DELAY_BEFORE_CHECK_EQUIP();
        this.afterStart = Application.getInstance().DELAY_AFTER_CHECK_EQUIP();

        this.isInterrupt = true;
        this.maxStep = Application.getInstance().CHECK_EQUIP_ITERATION();

        log.info("Check equipment..");
    }

    @Override
    public void onInterrupt() {
        fishBot.setState(new WaitFishState(fishBot));
    }

    @Override
    public void onStep() {

        try {

            if (cntActivityButton > 0) {
                fishBot.setState(new ChangeRodState(fishBot));
            }

            Command command = new WaitFish(Application.getInstance().SPACE());
            if (!command.getKey().isEmpty()) {
                cntActivityButton++;
            }

        } catch (Exception e) {
            log.info(String.format(Message.LOG_FORMAT_ERROR, e));
            log.error(ExceptionUtils.getString(e));
        }

    }

}