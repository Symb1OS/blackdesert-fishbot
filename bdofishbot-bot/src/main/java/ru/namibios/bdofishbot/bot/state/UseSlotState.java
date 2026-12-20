package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.command.ShortCommand;
import ru.namibios.bdofishbot.bot.service.SlotService;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

@Slf4j
public class UseSlotState extends State {
	private SlotService slotService;

	public UseSlotState(FishBot fishBot) {
		super(fishBot);
		this.beforeStart = 0;
		this.afterStart = 1000;

		slotService = fishBot.getSlotService();
	}

	private void stop(){
		log.info("Task: auto stop complete");
		fishBot.setRunned(false);
		fishBot.notifyUser(Message.AUTO_STOP);
	}

	private void exit(){
		log.info("Task: auto exit");
		fishBot.setRunned(false);
		fishBot.notifyUser(Message.EXIT_GAME);
	}

	@Override
	public boolean onPremium() {
		if (!Application.getUser().isPremium()) {
			log.info("Use slots available only for premium user");
			fishBot.setState(new StartFishState(fishBot));
			return false;
		}

		return true;
	}

	@Override
	public void onStep() {

	    log.info("Check slots..");

	    try {

			if (slotService.isReady()) {
				log.info("Slot ready.. Use");
				fishBot.call();

				String key = slotService.getKey();
				if (key.startsWith(ShortCommand.STOP.getKey())) {
					stop();
				} else if (key.startsWith(ShortCommand.EXIT.getKey())) {
					exit();
					inputService.send(() -> key);
				} else {
					inputService.send(() -> key);
				}

			}

			fishBot.setState(new StartFishState(fishBot));

		} catch (Exception e) {
			log.info(String.format(Message.LOG_FORMAT_ERROR, e));
			log.error(ExceptionUtils.getString(e));

			fishBot.setState(new StartFishState(fishBot));
		}

	}

}