package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    private final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.cssSelector("input[name='Пароль']");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By passwordError = By.xpath("//p[contains(@class, 'input__error') and contains(text(),'Некорректный пароль')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести имя: {name}")
    public RegisterPage enterName(String name) {
        typeText(nameInput, name);
        return this;
    }

    @Step("Ввести email: {email}")
    public RegisterPage enterEmail(String email) {
        typeText(emailInput, email);
        return this;
    }

    @Step("Ввести пароль")
    public RegisterPage enterPassword(String password) {
        typeText(passwordInput, password);
        return this;
    }

    @Step("Зарегистрироваться с данными: {name}, {email}")
    public LoginPage register(String name, String email, String password) {
        enterName(name);
        enterEmail(email);
        enterPassword(password);
        click(registerButton);
        return new LoginPage(driver);
    }

    @Step("Нажать кнопку 'Зарегистрироваться'")
    public RegisterPage clickRegisterButton() {
        click(registerButton);
        return this;
    }

    @Step("Нажать ссылку 'Войти'")
    public LoginPage clickLoginLink() {
        click(loginLink);
        return new LoginPage(driver);
    }

    @Step("Получить сообщение об ошибке пароля")
    public String getPasswordError() {
        return getText(passwordError);
    }

    @Step("Проверить, что ошибка пароля отображается")
    public boolean isPasswordErrorDisplayed() {
        return isDisplayed(passwordError);
    }
}