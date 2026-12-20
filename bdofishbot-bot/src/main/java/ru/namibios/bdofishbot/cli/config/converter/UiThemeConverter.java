package ru.namibios.bdofishbot.cli.config.converter;

import com.jtattoo.plaf.hifi.HiFiLookAndFeel;
import org.aeonbits.owner.Converter;
import lombok.extern.slf4j.Slf4j;

import javax.swing.*;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public class UiThemeConverter implements Converter {
    public static final Map<String, String> THEMES = new HashMap<>();

    static {
        THEMES.put("DARK", HiFiLookAndFeel.class.getName());
        THEMES.put("NIMBUS", NimbusLookAndFeel.class.getName());
    }

    @Override
    public String convert(Method method, String input) {

        log.debug("Theme: " + input);

        String theme = THEMES.get(input);
        if (theme == null) {
            theme = UIManager.getSystemLookAndFeelClassName();
        }

        log.debug("Use " + theme);

        return  theme;

    }

    public static String unconvert(String value){
        for (Map.Entry<String, String> entry : THEMES.entrySet()) {
            if (entry.getValue().equals(value)) {
                return entry.getKey();
            }
        }

        return "";
    }

}
