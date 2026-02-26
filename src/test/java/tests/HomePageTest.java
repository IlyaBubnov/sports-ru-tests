package tests;

import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePageTest extends BaseTest {

    //проверить загрузку главной страницы
    @Test
    public void mainNewsLinkWorks() {
        page.navigate("https://www.sports.ru/");
        Locator newsLink = page.locator("a.super-top__link").first();
        newsLink.waitFor();
        assertTrue(newsLink.isVisible(),"Главная страница не загрузилась");
    }
}

