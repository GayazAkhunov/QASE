package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import utils.RandomStringGenerator;

public class BaseTest {


    protected final String USERNAME = "[Your Test Email]";
    protected final String PASSWORD = "[Your Test Password]";
    protected String projectName = "Auto-Project";
    protected String projectCode = RandomStringGenerator.generateFourUppercaseLetters();;

    @BeforeMethod
    @Description("Настройка браузера")
    public void setup(){
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
        Configuration.baseUrl = "https://www.qase.io";
        Configuration.clickViaJs = true;
        Configuration.headless = false;
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        Configuration.browserCapabilities = options;

    }
    static void setupAllureReports(){
        SelenideLogger.addListener("AllureSelenide",new AllureSelenide());
    }
}