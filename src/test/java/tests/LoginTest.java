package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной странице")
    @Description("Проверка входа через кнопку на главной странице")
    public void testLoginViaMainPageButton() {
        mainPage.clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isMainPageLoaded(),
                "После входа должна загрузиться главная страница");
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Description("Проверка входа через кнопку личного кабинета")
    public void testLoginViaPersonalAccountButton() {
        mainPage.clickPersonalAccountButton();
        new pages.LoginPage(driver)
                .login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isMainPageLoaded(),
                "После входа должна загрузиться главная страница");
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа со страницы регистрации")
    public void testLoginViaRegistrationForm() {
        mainPage.clickLoginButton()
                .clickRegisterLink()
                .clickLoginLink()
                .login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isMainPageLoaded(),
                "После входа должна загрузиться главная страница");
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа со страницы восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        mainPage.clickLoginButton()
                .clickForgotPasswordLink()
                .clickLoginLink()
                .login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isMainPageLoaded(),
                "После входа должна загрузиться главная страница");
    }
}