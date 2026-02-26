package tests;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchPositiveTest extends BaseTest {

    //проверка работы поиска на сайте(иконка лупы)
    @Test
    public void searchViaMagnifier() {
        page.navigate("https://www.sports.ru/");
        var searchButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Поиск"));
        assertTrue(searchButton.isVisible(), "Кнопка поиска (лупа) не найдена");
        searchButton.click();
        var searchInput = page.locator(".navigation-search-popup__input");
        assertTrue(searchInput.isVisible(), "Поле поиска не появилось после клика");
        searchInput.fill("Real Madrid");
        page.keyboard().press("Enter");
        page.waitForURL("**search**");
        assertTrue(page.url().contains("search"), "Поиск не сработал");
    }
}
