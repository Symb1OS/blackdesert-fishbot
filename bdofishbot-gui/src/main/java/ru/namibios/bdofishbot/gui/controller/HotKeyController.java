package ru.namibios.bdofishbot.gui.controller;

import lombok.extern.slf4j.Slf4j;
import org.jnativehook.keyboard.NativeKeyAdapter;
import org.jnativehook.keyboard.NativeKeyEvent;
import ru.namibios.bdofishbot.cli.Application;

import javax.swing.*;

@Slf4j
public class HotKeyController extends NativeKeyAdapter {
    private JButton buttonStart;
    private JButton buttonStop;

    public HotKeyController(JButton buttonStart, JButton buttonStop) {

        this.buttonStart = buttonStart;
        this.buttonStop = buttonStop;
    }

    @Override
    public void nativeKeyPressed(NativeKeyEvent nativeKeyEvent) {

        int keyCode = nativeKeyEvent.getKeyCode();

        if (keyCode == Application.getInstance().HOT_KEY_START()) {
            log.debug("Click start");
            buttonStart.doClick();
        }

        if (keyCode == Application.getInstance().HOT_KEY_STOP()) {
            log.debug("Click Stop");
            buttonStop.doClick();
        }

    }
}