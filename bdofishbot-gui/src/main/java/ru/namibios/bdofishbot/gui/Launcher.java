package ru.namibios.bdofishbot.gui;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.gui.view.RootView;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

import javax.swing.*;
import java.io.IOException;
import java.util.Locale;

@Slf4j
public class Launcher {
    public static void main(String[] args) throws ClassNotFoundException, UnsupportedLookAndFeelException, InstantiationException, IllegalAccessException, IOException {

        log.info("Start program..");

        Application.check();

        Locale.setDefault(Application.getLocale());

        try {

            UIManager.setLookAndFeel(Application.getInstance().THEME());

        } catch (Exception e) {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            log.error(ExceptionUtils.getString(e));
        }

        UIManager.getDefaults().addResourceBundle("locale");

        try {

            SwingUtilities.invokeLater(RootView::new);

        }catch (Exception e) {
            log.info(String.format(Message.LOG_FORMAT_ERROR, e));
            log.error(ExceptionUtils.getString(e));
        }
    }

}
