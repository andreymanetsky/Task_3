package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.LoginPage;
import pages.MainPage;
import pages.ProfilePage;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AllureJunit5.class)
public class ProfileTest extends BaseTest {

    @Test
    @DisplayName("Переход в личный кабинет по клику на 'Личный кабинет'")
    @Description("Проверка перехода в личный кабинет")
    public void testTransitionToProfile() {
        loginUser();

        mainPage.clickPersonalAccountButton();
        ProfilePage profilePage = new ProfilePage(driver);

        assertTrue(profilePage.isProfileDisplayed(),
                "Должен открыться личный кабинет");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по кнопке 'Конструктор'")
    @Description("Проверка перехода в конструктор через кнопку")
    public void testTransitionToConstructorViaButton() {
        loginUser();

        mainPage.clickPersonalAccountButton();
        MainPage mainPageAfterTransition = new ProfilePage(driver).clickConstructorButton();

        assertNotNull(mainPageAfterTransition, "Должна быть возвращена главная страница");
        String currentUrl = driver.getCurrentUrl();
        assertEquals("https://qa-stellarburgers.education-services.ru/", currentUrl,
                "URL должен быть главной страницей");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по логотипу")
    @Description("Проверка перехода в конструктор через логотип")
    public void testTransitionToConstructorViaLogo() {
        loginUser();

        mainPage.clickPersonalAccountButton();
        MainPage mainPageAfterTransition = new ProfilePage(driver).clickLogo();

        assertNotNull(mainPageAfterTransition, "Должна быть возвращена главная страница");
        String currentUrl = driver.getCurrentUrl();
        assertEquals("https://qa-stellarburgers.education-services.ru/", currentUrl,
                "URL должен быть главной страницей");
    }

    @Test
    @DisplayName("Выход из аккаунта по кнопке 'Выйти'")
    @Description("Проверка выхода из личного кабинета")
    public void testLogout() {
        loginUser();

        mainPage.clickPersonalAccountButton();
        LoginPage loginPage = new ProfilePage(driver).clickLogoutButton();

        assertTrue(loginPage.isLoginPageDisplayed(),
                "После выхода должна открыться страница входа");
    }
}