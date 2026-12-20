package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.command.Mark;
import ru.namibios.bdofishbot.bot.command.ShortCommand;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

@Slf4j
public class SelfThiefState extends State {
    public SelfThiefState(FishBot fishBot) {
        super(fishBot);

        this.beforeStart = Application.getInstance().DELAY_SELF_THIEF_BEFORE();
        this.afterStart = Application.getInstance().DELAY_SELF_THIEF_AFTER();
    }

    @Override
    public void onStep() {

        try{

            if (Application.getInstance().MARK_SELT_THIEF()) {
                log.info("Check mark self thief");
                Mark mark = new Mark();
                if (mark.getKey().isEmpty()) {
                    inputService.send(ShortCommand.MARK);
                }
            }

        } catch (Exception e) {
            log.info(String.format(Message.LOG_FORMAT_ERROR, e));
            log.error(ExceptionUtils.getString(e));
        }

        fishBot.setState(new CheckEquipState(fishBot));

    }

}