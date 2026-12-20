package ru.namibios.bdofishbot.gui.controller;

import lombok.extern.slf4j.Slf4j;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

@Slf4j
public class TestController implements ActionListener{
	public TestController() {
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {

    }

    private static void printFact(){
	    log.info(String.format("Position [%s, %s]", (int) MouseInfo.getPointerInfo().getLocation().getLocation().getX(),
                (int) MouseInfo.getPointerInfo().getLocation().getLocation().getY()));
    }

    private static void restartApplication() throws IOException {

        StringBuilder cmd = new StringBuilder();

        cmd.append("run.bat");

        Runtime.getRuntime().exec(cmd.toString());
        System.exit(0);

    }

   /* private static void testRods() throws IOException {
        log.info("Test rods..");

        EmulationService emulationService = new EmulationService(new AWTRobot());
        RodService rodService = new RodService(8);

        while (rodService.hasNext()) {

            DelayUtils.delay(2000);

            String next = rodService.getNext();
            log.info(next);
            emulationService.send(() -> next);

            printFact();

        }
    }*/

}