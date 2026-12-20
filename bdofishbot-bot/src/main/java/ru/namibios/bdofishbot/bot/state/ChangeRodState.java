package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.service.RodService;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

@Slf4j
public class ChangeRodState extends State{
	private RodService rodService;
	private final Stats stats;

	ChangeRodState(FishBot fishBot) {
		super(fishBot);
		this.beforeStart = Application.getInstance().DELAY_BEFORE_CHANGE_ROD();
		this.afterStart = Application.getInstance().DELAY_AFTER_CHANGE_ROD();

		this.rodService = fishBot.getRodService();
		this.stats = fishBot.getStats();

	}

	@Override
	public boolean onPremium() {
		if (!Application.getUser().isPremium()) {
			log.info("Change rod available only for premium user");
			fishBot.setRunned(false);
			return false;
		}

		return true;
	}

	@Override
	public void onStep() {

		log.info("Start change rod...");

		try {

			stats.initChangeRod();

			log.info("Checking availability fishing rod..");
			if (rodService.hasNext()) {

				log.info("New fishing rod found. Use..");
				log.info("Available: " + rodService.getCountAvailableRods() + "/" + RodService.MAX_RODS);

				fishBot.call();
				fishBot.notifyUser("Started change fishing rod. Available: " + rodService.getCountAvailableRods() + "/" + Application.getInstance().COUNT_ROD());

				String nextFree = rodService.getNext();
				inputService.send( () -> nextFree);

				fishBot.setState(new StartFishState(fishBot));

			}else {
				log.info("Free fishing rods are locked. Finish work.");
				fishBot.notifyUser(Message.OUT_RODS);
				fishBot.setRunned(false);
			}

		}catch (Exception e) {
			log.info(String.format(Message.LOG_FORMAT_ERROR, e));
			log.error(ExceptionUtils.getString(e));
		}

	}
	
}