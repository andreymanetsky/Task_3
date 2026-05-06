package base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import utils.BrowserFactory;
import utils.UserGenerator;
import utils.UserGenerator.TestUser;

public class BaseTest {
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";
    protected WebDriver driver;
    protected MainPage mainPage;
    protected TestUser testUser;

    @BeforeEach
    public void setUp() {
        driver = BrowserFactory.createDriver();
        driver.get(BASE_URL);
        mainPage = new MainPage(driver);
        testUser = UserGenerator.createTestUser();
    }

    protected void loginUser() {
        mainPage.clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());
    }

    @AfterEach
    public void tearDown() {
        if (testUser != null) {
            UserGenerator.deleteUser(testUser);
        }
        if (driver != null) {
            driver.quit();
        }
    }
}