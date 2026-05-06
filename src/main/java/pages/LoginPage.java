package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.cssSelector("input[name='Пароль']");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath("//a[text()='Восстановить пароль']");
    private final By loginTitle = By.xpath("//h2[text()='Вход']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести email: {email}")
    public LoginPage enterEmail(String email) {
        typeText(emailInput, email);
        return this;
    }

    @Step("Ввести пароль")
    public LoginPage enterPassword(String password) {
        typeText(passwordInput, password);
        return this;
    }

    @Step("Нажать кнопку 'Войти'")
    public MainPage clickLoginButton() {
        clickWithJavaScript(loginButton);
        return new MainPage(driver);
    }

    @Step("Авторизоваться с email: {email}")
    public MainPage login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        return clickLoginButton();
    }

    @Step("Нажать ссылку 'Зарегистрироваться'")
    public RegisterPage clickRegisterLink() {
        clickWithJavaScript(registerLink);
        return new RegisterPage(driver);
    }

    @Step("Нажать ссылку 'Восстановить пароль'")
    public ForgotPasswordPage clickForgotPasswordLink() {
        clickWithJavaScript(forgotPasswordLink);
        return new ForgotPasswordPage(driver);
    }

    @Step("Проверить, что страница входа отображается")
    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginTitle);
    }
}