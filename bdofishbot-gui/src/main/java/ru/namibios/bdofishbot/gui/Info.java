package ru.namibios.bdofishbot.gui;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.service.HttpService;
import ru.namibios.bdofishbot.gui.view.RootView;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

@Slf4j
public class Info extends WindowAdapter {
    private RootView rootView;

    public Info(RootView rootView) {
        this.rootView = rootView;
    }

    private String getInfo(){

        try {

            HttpService httpService = new HttpService();
            return httpService.getInfo();

        } catch (IOException e) {
            log.error(ExceptionUtils.getString(e));
        }

        return null;
    }

    @Override
    public void windowOpened(WindowEvent e) {
        new InfoTask().start();
    }

    private final class InfoTask extends Thread {

        @Override
        public void run() {

            log.debug("Task info");

            String info = getInfo();
            if (info != null && !info.isEmpty()){
                JOptionPane.showMessageDialog(rootView, info, "Information", JOptionPane.INFORMATION_MESSAGE);
            }

        }
    }

}