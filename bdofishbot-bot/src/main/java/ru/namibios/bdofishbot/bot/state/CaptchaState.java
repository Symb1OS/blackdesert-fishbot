package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.command.Captcha;
import ru.namibios.bdofishbot.bot.command.Command;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

import java.util.Date;

@Slf4j
public class CaptchaState extends State {
    private final String name;
	private Command captcha;
	private final Stats stats;

	CaptchaState(FishBot fishBot) {
		super(fishBot);
		
		this.beforeStart = Application.getInstance().DELAY_BEFORE_KAPCHA();
		this.afterStart = Application.getInstance().DELAY_AFTER_KAPCHA();

		this.stats = fishBot.getStats();
		stats.initCaptchaStart();

        this.name = new Date().getTime() + "_" + Application.getUser().getHash();
        this.captcha = new Captcha(name);

    }

	@Override
	public void onStep() {
	
		log.info("Parsing captcha...");
		
		try {

			String key = captcha.getKey();

			if (!key.matches(Captcha.REGEX)) {
				log.error(key);
				fishBot.setRunned(false);
				return;
			}

			if (inputService.send(() -> key)){
				log.info("Go check status parsing captcha...");
				stats.setRecognizedCaptcha(true);
				fishBot.setState(new StatusCaptchaState(fishBot, name));
			}
			else {
				log.info("Captcha is not recognized. Return to start...");
				stats.setRecognizedCaptcha(false);
				fishBot.setState(new StartFishState(fishBot));
			}

			stats.initCaptchaEnd();

		} catch (Exception e) {
			log.info(String.format(Message.LOG_FORMAT_ERROR, e));
			log.error(ExceptionUtils.getString(e));
			
			fishBot.setState(new StartFishState(fishBot));
		}
		
	}

}