package ru.namibios.bdofishbot.bot.state;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.Stats;
import ru.namibios.bdofishbot.bot.command.FishLoot;
import ru.namibios.bdofishbot.bot.command.LootWindow;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

@Slf4j
public class FilterLootState extends State {
	private final Stats stats;

	FilterLootState(FishBot fishBot) {
		super(fishBot);
		
		this.beforeStart = Application.getInstance().DELAY_BEFORE_FILTER_LOOT();
		this.afterStart = Application.getInstance().DELAY_AFTER_FILTER_LOOT();
		this.stats = fishBot.getStats();

		stats.initFilterLootStart();
	}

	@Override
	public void onStep() {
		log.info("Check loot...");
		
		try {

			if (new LootWindow().getKey().isEmpty()) {
				fishBot.setState(new StartFishState(fishBot));
			} else {
				inputService.send(new FishLoot(stats));
				fishBot.setState(new UseSlotState(fishBot));
			}

			stats.initFilterLootEnd();

		} catch (Exception e) {
			log.info(String.format(Message.LOG_FORMAT_ERROR, e));
			log.error(ExceptionUtils.getString(e));
			
			fishBot.setState(new StartFishState(fishBot));
		}
		
	}

}