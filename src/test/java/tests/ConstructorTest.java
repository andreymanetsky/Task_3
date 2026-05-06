package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Description("Проверка перехода к разделу Булки в конструкторе")
    public void testBunsSectionTransition() {
        mainPage.clickBunsTab();

        assertTrue(mainPage.isBunsTabActive(),
                "Раздел 'Булки' должен стать активным");
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверка перехода к разделу Соусы в конструкторе")
    public void testSaucesSectionTransition() {
        mainPage.clickSaucesTab();

        assertTrue(mainPage.isSaucesTabActive(),
                "Раздел 'Соусы' должен стать активным");
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверка перехода к разделу Начинки в конструкторе")
    public void testFillingsSectionTransition() {
        mainPage.clickFillingsTab();

        assertTrue(mainPage.isFillingsTabActive(),
                "Раздел 'Начинки' должен стать активным");
    }
}