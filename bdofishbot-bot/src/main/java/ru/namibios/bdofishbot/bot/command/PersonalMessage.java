package ru.namibios.bdofishbot.bot.command;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.ImageParser;
import ru.namibios.bdofishbot.bot.Screen;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Path;

import java.awt.*;

@Slf4j
public class PersonalMessage {
	private Screen screen;
	
	private double allowableCoef;
	
	public PersonalMessage(double coef) throws AWTException {
		log.info("Check chat");

		this.screen = new Screen(Application.getInstance().CHAT());
		this.allowableCoef = coef;

		if (Application.getInstance().DEBUG_SCREEN() || Application.getInstance().DEBUG_PM_MESSAGE()) {
			screen.saveImage(Path.DEBUG_PM_MESSAGE);

		}
	}
	
	public boolean isDetected() {
		ImageParser imageParser = new ImageParser(screen);
		imageParser.parse(Screen.GRAY);

		double coefWhite = imageParser.getCoefWhite();
		log.debug("Chat coef: " + coefWhite);

		return coefWhite > allowableCoef;
	}
}