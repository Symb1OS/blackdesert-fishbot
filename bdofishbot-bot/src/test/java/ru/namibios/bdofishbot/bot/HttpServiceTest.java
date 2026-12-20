package ru.namibios.bdofishbot.bot;

import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import ru.namibios.bdofishbot.bot.service.HttpService;
import ru.namibios.bdofishbot.cli.config.Path;
import ru.namibios.bdofishbot.utils.ImageUtils;

import java.io.IOException;
import java.util.UUID;

@Ignore("requires the live fishingserver backend")
public class HttpServiceTest {

    private HttpService http;

    @BeforeClass
    public static void setProfile() {
        if (System.getProperty("profile") == null) {
            System.setProperty("profile", "prod");
        }
    }

    @Before
    public void setUp() throws Exception {
        http = new HttpService();
    }

    @Test
    public void parseByteCaptchaByName() throws IOException {

        Screen screen = new Screen(Path.TEST_RESOURCES + "parsing/captcha/0303244444.jpg");
        String key = http.parseByteCaptcha(UUID.randomUUID() + "_test", ImageUtils.imageToBytes(screen.getScreenShot()));
        Assert.assertEquals("wdwda", key);

    }

}