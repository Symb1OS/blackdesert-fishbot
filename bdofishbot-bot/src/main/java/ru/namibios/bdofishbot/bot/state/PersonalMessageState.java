package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.command.PersonalMessage;
import ru.namibios.bdofishbot.bot.command.ShortCommand;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

import java.awt.*;

@Slf4j
public class PersonalMessageState extends State {
	private PersonalMessage pm;

	PersonalMessageState(FishBot fishBot) throws AWTException {
		super(fishBot);
		this.beforeStart = 0;
		this.afterStart = 0;

		pm = new PersonalMessage(Application.getInstance().PM_COEF());
	}

	@Override
	public void onStep() {
		
		try {

			if(pm.isDetected() && !fishBot.isPmDetected()) {

				log.info("Chat activity detected.");
				fishBot.notifyUser(Message.RECEIVED_PRIVATE_MESSAGE);

				if (Application.getInstance().PM_AUTOFISH()) {
					log.info("Received a private message. Switch to autofish...");
					fishBot.notifyUser(Message.TURN_AUTOFISH);
					fishBot.setRunned(false);
				}
				else if (Application.getInstance().PM_EXIT_GAME()) {
					log.info("Received a private message. Exit game...");
					fishBot.notifyUser(Message.EXIT_GAME);
					fishBot.setRunned(false);
					inputService.send(ShortCommand.EXIT);
				}
				
				fishBot.setPmDetected(true);
			}

			fishBot.setState(new SelfThiefState(fishBot));

		} catch (Exception e) {
			log.info(String.format(Message.LOG_FORMAT_ERROR, e));
			log.error(ExceptionUtils.getString(e));
		}

	}
}