package ru.namibios.bdofishbot.cli.config;

import org.apache.logging.log4j.core.Filter;
import org.apache.logging.log4j.core.Layout;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.appender.AbstractAppender;
import org.apache.logging.log4j.core.config.Property;
import org.apache.logging.log4j.core.layout.PatternLayout;

import javax.swing.*;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;

public class TextAreaAppender extends AbstractAppender {

    private static final String PATTERN = "[%d{dd.MM.yyyy HH:mm:ss}] - %m%n";

    private final JTextArea jTextArea;

    private TextAreaAppender(String name, Filter filter, Layout<? extends Serializable> layout, JTextArea jTextArea) {
        super(name, filter, layout, true, Property.EMPTY_ARRAY);
        this.jTextArea = jTextArea;
    }

    @Override
    public void append(LogEvent event) {
        if (event.getLevel() != org.apache.logging.log4j.Level.INFO
                && event.getLevel() != org.apache.logging.log4j.Level.ERROR) {
            return;
        }
        String message = new String(getLayout().toByteArray(event), StandardCharsets.UTF_8);
        SwingUtilities.invokeLater(() -> {
            jTextArea.append(message);
            jTextArea.setCaretPosition(jTextArea.getDocument().getLength());
        });
    }

    public static TextAreaAppender create(JTextArea jTextArea) {
        Layout<? extends Serializable> layout = PatternLayout.newBuilder()
                .withPattern(PATTERN)
                .withCharset(StandardCharsets.UTF_8)
                .build();
        return new TextAreaAppender("TextAreaAppender", null, layout, jTextArea);
    }
}
