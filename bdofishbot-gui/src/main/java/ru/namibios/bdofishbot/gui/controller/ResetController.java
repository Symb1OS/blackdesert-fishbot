package ru.namibios.bdofishbot.gui.controller;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Slf4j
public class ResetController implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            log.info("delete application.properties..");
            Files.delete(Paths.get("resources/application.properties"));

        } catch (IOException ioe) {
            log.info("application.properties not found.");
        }

        try {

            Application.restart();

        } catch (IOException ioe) {
            log.error(ExceptionUtils.getString(ioe));
        }

    }
}
