import com.codeborne.selenide.Configuration;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Objects;

public class DriverSetup {

    public static void getDriver(String browserName) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        if (Objects.equals(browserName, "chrome")) {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\nasty\\Diplom\\Diplom_3\\src\\main\\resources\\chromedriver.exe");
        } else if (Objects.equals(browserName, "yandex")) {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\nasty\\Diplom\\Diplom_3\\src\\main\\resources\\yandexdriver.exe");
            options.setBinary("C:\\Users\\nasty\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
        }

        Configuration.browserCapabilities = options;
    }
}