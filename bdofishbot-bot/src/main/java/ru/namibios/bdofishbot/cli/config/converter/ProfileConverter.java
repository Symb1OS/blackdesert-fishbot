package ru.namibios.bdofishbot.cli.config.converter;

import org.aeonbits.owner.Converter;
import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.cli.Application;

import java.lang.reflect.Method;

@Slf4j
public class ProfileConverter implements Converter<String> {
    public static final String PROD_PORT = "9443";
    public static final String DEV_PORT  = "9943";

    @Override
    public String convert(Method method, String s) {
        String profile = System.getProperty("profile");
        if (profile == null || profile.isEmpty()) {
                log.error("Profile is not set");
                System.exit(Application.CODE_UNDEFINED_PROFILE);
        }

        switch (profile.toUpperCase()) {
            case "PROD":
                log.debug("Set port for https: " + PROD_PORT);
                return s.concat(":").concat(PROD_PORT);
            case "DEV":
                log.debug("Set port for https: " + DEV_PORT);
                return s.concat(":").concat(DEV_PORT);
            default:
                log.error("Undefined port");
                System.exit(Application.CODE_UNDEFINED_PROFILE);
                return null;
        }

    }

}