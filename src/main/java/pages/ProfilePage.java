package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProfilePage extends BasePage {
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By constructorButton = By.xpath("//a[contains(@class, 'AppHeader_header__link')]//p[contains(text(),'Конструктор')]");
    private final By logoLink = By.xpath("//header//a[@href='/']");
    private final By profileTitle = By.xpath("//p[contains(@class, 'Account_text')]");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать кнопку 'Выход'")
    public LoginPage clickLogoutButton() {
        WebElement element = findElement(logoutButton);
        scrollToElement(element);
        element.click();
        return new LoginPage(driver);
    }

    @Step("Нажать кнопку 'Конструктор' и перейти на главную")
    public MainPage clickConstructorButton() {
        click(constructorButton);
        return new MainPage(driver);
    }

    @Step("Нажать на логотип Stellar Burgers и перейти на главную")
    public MainPage clickLogo() {
        click(logoLink);
        return new MainPage(driver);
    }

    @Step("Проверить, что профиль отображается")
    public boolean isProfileDisplayed() {
        return isDisplayed(profileTitle);
    }
}