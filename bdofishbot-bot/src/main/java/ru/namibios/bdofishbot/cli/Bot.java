package ru.namibios.bdofishbot.cli;

import com.sun.jna.platform.win32.WinDef;
import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.state.DeferredStartState;
import ru.namibios.bdofishbot.bot.state.FishBot;
import ru.namibios.bdofishbot.bot.state.SlotTaskModeState;
import ru.namibios.bdofishbot.bot.state.StartFishState;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.utils.DelayUtils;
import ru.namibios.bdofishbot.utils.WinAPI;

@Slf4j
public class Bot extends Thread {
	

	private FishBot fishBot;
	
	public Bot() {
		log.debug("init new " + this);
	}

	public FishBot getFishBot() {
		return fishBot;
	}

	private void restart(){
		long pause = Application.getInstance().RESTART_PAUSE();
		log.info("Need Restart. Restarted after " + pause / 1000 + " second...");
		DelayUtils.delay(pause);

		fishBot.setRunned(true);
		fishBot.setRestart(false);

		process();
	}

	private void process(){

		log.info(getName() + " start...");

		WinDef.HWND windowGame = WinAPI.findWindow(Application.getInstance().GAME_TITLE());
		if (windowGame == null) {
			log.info("The game is not running");
			Application.closeBot(Application.CODE_GAME_NOT_RUNNING);
		}
		if (fishBot == null) {
			fishBot = new FishBot(true);
		}

		DelayUtils.delay(3000);

		switch (Application.getInstance().MODE()) {
			case FISHING:
				log.info("Bot started on FISHING mode..");
				fishBot.setState(new DeferredStartState(fishBot));
				break;
			case AFK_FISH:
				log.info("Bot started on AFK Fishing mode..");
				fishBot.setState(new StartFishState(fishBot));
				break;
			case TASK_SLOT:
				log.info("Bot started on TASK/SLOT mode..");
				fishBot.setState(new SlotTaskModeState(fishBot));
				break;
			default:
				log.info("Undefined mode.. Started FISHING mode by default..");
		}

		while (fishBot.isRunned()) fishBot.getState().process();

		if(fishBot.isRestart()) restart();

		log.info(getName() + " stop.");

	}

	@Override
	public void run() {

		process();

		fishBot.notifyUser(Message.END_WORK);
		fishBot.stopExecutors();

		fishBot.saveStats();

		log.info(getName() + " end work.");

	}

}