package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.service.StatusService;
import ru.namibios.bdofishbot.bot.status.StatusCut;
import ru.namibios.bdofishbot.bot.template.StatusCutTemplate;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

@Slf4j
public class StatusCutState extends State {
	private StatusService<StatusCutTemplate> statusService;
	private final Stats stats;

	StatusCutState(FishBot fishBot) {

		super(fishBot);
		this.beforeStart = Application.getInstance().DELAY_BEFORE_STATUS_CUT();
		this.afterStart = Application.getInstance().DELAY_AFTER_STATUS_CUT();

		this.isInterrupt = true;
		this.maxStep = Application.getInstance().STATE_CUT_OVERFLOW();

		this.statusService = new StatusService<>();

		stats = fishBot.getStats();

		stats.initStatusCutStart();

		log.info("Check status cut fish");
	}

	@Override
	public void onInterrupt() {
		log.info("Status not identified... Go to FilterLoot..");
		fishBot.setState(new FilterLootState(fishBot));
	}

	@Override
	public void onStep() {

		try {

			StatusCutTemplate status = statusService.getTemplate(new StatusCut());
			if (status == null) {
				return;
			}

			switch ( status ) {
				case PERFECT:{
					log.info("PERFECT. Go filter loot..");
					fishBot.setState(new FilterLootState(fishBot));
					break;
				}
				case GOOD: {
					log.info("GOOD. Go parse captcha");
					fishBot.setState(new CaptchaState(fishBot));
					break;
				}
				case BAD: {
					log.info("BAD. Back to start...");
					fishBot.setState(new StartFishState(fishBot));
					break;
				}
			}

			stats.initStatusCutEndAndStatus(status.name());

		} catch (Exception e) {
			log.info(String.format(Message.LOG_FORMAT_ERROR, e));
			log.error(ExceptionUtils.getString(e));
			
			fishBot.setState(new CaptchaState(fishBot));
		}
		
	}

}