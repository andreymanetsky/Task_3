package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.RegisterPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class RegistrationTest extends BaseTest {
    private static final String INVALID_PASSWORD = "12345";

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверка успешной регистрации с валидными данными")
    public void testSuccessfulRegistration() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        boolean isLoginPageDisplayed = mainPage.clickLoginButton()
                .clickRegisterLink()
                .register(
                        "TestUser" + timestamp,
                        "testuser" + timestamp + "@yandex.ru",
                        "password123"
                )
                .isLoginPageDisplayed();

        assertTrue(isLoginPageDisplayed,
                "После успешной регистрации должна открыться страница входа");
    }

    @Test
    @DisplayName("Ошибка при вводе пароля меньше 6 символов")
    @Description("Проверка ошибки валидации для короткого пароля")
    public void testInvalidPasswordError() {
        RegisterPage registerPage = mainPage.clickLoginButton()
                .clickRegisterLink();

        registerPage.enterName("TestUser");
        registerPage.enterEmail("test@yandex.ru");
        registerPage.enterPassword(INVALID_PASSWORD);
        registerPage.clickRegisterButton();

        assertTrue(registerPage.isPasswordErrorDisplayed(),
                "Должно появиться сообщение о некорректном пароле");
    }
}