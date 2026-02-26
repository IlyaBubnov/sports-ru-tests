package tests;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SqlInjectionInSearchNegativeTest extends BaseTest {

    //Проверить, что в результате страница выдала обычные новости, турниры, команды и т.п.
    // — то есть контент сайта, не сообщение об ошибке или структуру БД.
    @Test
    void sqlInjectionInSearchNegativeTest() {
        page.navigate("https://www.sports.ru/");

        // открыть поиск
        var searchButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("открыть поиск")
        );
        searchButton.click();

        // поле поиска
        var searchInput = page.locator(".navigation-search-popup__input");
        searchInput.waitFor();

        // SQL-пейлоад
        String payload = "' OR 1=1 --";
        searchInput.fill(payload);
        searchInput.press("Enter");

        // ждём результатов
        page.waitForURL("**search**");

        // проверка, что поиск обработан корректно
        assertTrue(page.url().contains("search"), "Поиск не сработал");
        assertFalse(page.content().toLowerCase().contains("sql"), "На странице есть SQL ошибки");
    }
}