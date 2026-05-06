package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class BrowserFactory {
    private static final String BROWSER = System.getProperty("browser", "chrome");
    private static final int IMPLICIT_WAIT_SECONDS = 15;
    private static final int PAGE_LOAD_TIMEOUT_SECONDS = 30;

    public static WebDriver createDriver() {
        WebDriver driver;

        switch (BROWSER.toLowerCase()) {
            case "chrome":
                driver = createChromeDriver();
                break;
            case "yandex":
                driver = createYandexDriver();
                break;
            default:
                throw new IllegalArgumentException("Браузер не поддерживается: " + BROWSER);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_SECONDS));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT_SECONDS));

        return driver;
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {
        System.setProperty("webdriver.chrome.driver", "/usr/local/bin/yandexdriver");
        ChromeOptions options = new ChromeOptions();
        options.setBinary("/usr/bin/yandex-browser");
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        return new ChromeDriver(options);
    }
}