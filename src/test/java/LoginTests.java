import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

public class LoginTests {
    @Test
    void successfulLoginTest() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());

        open("https://niffler.qa.guru");
    }
}
