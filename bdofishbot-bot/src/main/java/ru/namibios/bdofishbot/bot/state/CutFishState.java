package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.command.Line;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

@Slf4j
public class CutFishState extends State {
	private final Stats stats;

	CutFishState(FishBot fishBot) {
		super(fishBot);
		
		this.beforeStart = Application.getInstance().DELAY_BEFORE_CUT_FISH();
		this.afterStart = Application.getInstance().DELAY_AFTER_CUT_FISH();
		this.stats = fishBot.getStats();

		stats.initCutFishStart();
	}

	@Override
	public void onStep() {
		
		try{

			if(inputService.send(new Line())) {
				log.info("Cut the fish...");
				fishBot.setState(new StatusCutState(fishBot));

			} else if (timer.isOver(Application.getInstance().TIME_CHANGE_ROD())) {
				log.info("Waiting time for fish is out..");
				fishBot.setState(new ChangeRodState(fishBot));
			}

			stats.initCutFishEnd();

		}catch (Exception e) {
			log.info(String.format(Message.LOG_FORMAT_ERROR, e));
			log.error(ExceptionUtils.getString(e));
			
		}
		
	}

}