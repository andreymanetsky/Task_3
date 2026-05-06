package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {
    private final By loginButton = By.xpath("//button[contains(text(),'Войти в аккаунт')]");
    private final By personalAccountButton = By.xpath("//a[contains(@class, 'AppHeader_header__link')]//p[contains(text(),'Личный Кабинет')]");
    private final By constructorButton = By.xpath("//a[contains(@class, 'AppHeader_header__link')]//p[contains(text(),'Конструктор')]");
    private final By logoLink = By.cssSelector(".AppHeader_header__logo__2D0X2");
    private final By orderButton = By.xpath("//button[contains(text(),'Оформить заказ')]");

    private final By bunsTab = By.xpath("//span[text()='Булки']/..");
    private final By saucesTab = By.xpath("//span[text()='Соусы']/..");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/..");
    private final By activeTab = By.xpath("//div[contains(@class,'tab_tab_type_current')]");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать на кнопку 'Войти в аккаунт'")
    public LoginPage clickLoginButton() {
        click(loginButton);
        return new LoginPage(driver);
    }

    @Step("Нажать на кнопку 'Личный кабинет'")
    public void clickPersonalAccountButton() {
        click(personalAccountButton);
    }

    @Step("Нажать на кнопку 'Конструктор'")
    public MainPage clickConstructorButton() {
        click(constructorButton);
        return this;
    }

    @Step("Нажать на логотип Stellar Burgers")
    public MainPage clickLogo() {
        click(logoLink);
        return this;
    }

    @Step("Нажать на вкладку 'Булки'")
    public MainPage clickBunsTab() {
        clickWithJavaScript(bunsTab);
        return this;
    }

    @Step("Нажать на вкладку 'Соусы'")
    public MainPage clickSaucesTab() {
        clickWithJavaScript(saucesTab);
        return this;
    }

    @Step("Нажать на вкладку 'Начинки'")
    public MainPage clickFillingsTab() {
        clickWithJavaScript(fillingsTab);
        return this;
    }

    @Step("Проверить, что вкладка 'Булки' активна")
    public boolean isBunsTabActive() {
        return getText(activeTab).contains("Булки");
    }

    @Step("Проверить, что вкладка 'Соусы' активна")
    public boolean isSaucesTabActive() {
        return getText(activeTab).contains("Соусы");
    }

    @Step("Проверить, что вкладка 'Начинки' активна")
    public boolean isFillingsTabActive() {
        return getText(activeTab).contains("Начинки");
    }

    @Step("Проверить, что главная страница загружена")
    public boolean isMainPageLoaded() {
        return isDisplayed(orderButton);
    }
}