package ru.namibios.bdofishbot.bot.command;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.ImageParser;
import ru.namibios.bdofishbot.bot.PaletteParser;
import ru.namibios.bdofishbot.bot.Screen;
import ru.namibios.bdofishbot.bot.template.CalendarTemplate;
import ru.namibios.bdofishbot.bot.template.ChallengeTemplate;
import ru.namibios.bdofishbot.bot.template.MatrixTemplate;
import ru.namibios.bdofishbot.cli.Application;
import ru.namibios.bdofishbot.cli.config.Message;
import ru.namibios.bdofishbot.cli.config.Path;
import ru.namibios.bdofishbot.utils.ExceptionUtils;

import java.awt.*;

@Slf4j
public class Calendar implements Command {


    @Override
    public String getKey() {

        try {

            for (Rectangle rectangle : Application.getInstance().CALENDAR()) {
                Screen screen = new Screen(rectangle, true);

                PaletteParser parser = new PaletteParser(screen, CalendarTemplate.values());
                parser.parse(PaletteParser.CALENDAR_PALETTE);
                MatrixTemplate window = parser.getValue();
                if (window != null) {
                    log.info("Detected " + window);
                    return "Skip_calendar";
                }
            }


            for (Rectangle rectangle : Application.getInstance().CHALLENGE()) {
                Screen screen = new Screen(rectangle, true);

                if (Application.getInstance().DEBUG_SCREEN() || Application.getInstance().DEBUG_CHALLENGE()) {
                    screen.saveImage(Path.DEBUG_CHALLENGE);
                }

                ImageParser parser = new ImageParser(screen, ChallengeTemplate.values());
                parser.parse(Screen.WHITE);
                MatrixTemplate nameTemplate = parser.getNameTemplate();
                if (nameTemplate != null) {
                    log.info("Detected " + nameTemplate);
                    return "Skip_calendar";
                }
            }

        } catch (Exception e) {
            log.info(String.format(Message.LOG_FORMAT_ERROR, e));
            log.error(ExceptionUtils.getString(e));
        }

        return "";
    }
}
