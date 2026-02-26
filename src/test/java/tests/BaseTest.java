package tests;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import org.ilich.BrowserManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Assumptions;

public class BaseTest {
    protected BrowserContext context;
    protected Page page;

    @BeforeEach
    public void setUp() {
        try {
            context = BrowserManager.createBrowserContext();
            // Пропускаем тест, если контекст не создан
            Assumptions.assumeTrue(context != null, "Пропуск теста: не удалось создать браузерный контекст");

            page = context.newPage();
            // sports.ru грузится долго (часто больше 30 сек)
            page.setDefaultTimeout(60000);
            page.setDefaultNavigationTimeout(60000);

        } catch (PlaywrightException e) {
            System.err.println("Не удалось создать контекст Playwright: " + e.getMessage());
            // Тест будет пропущен
            Assumptions.assumeTrue(false, "Пропуск теста из-за ошибки Playwright");
        }
    }

    @AfterEach
    public void tearDown() {
        if (context != null) {
            try {
                context.close();
            } catch (PlaywrightException e) {
                System.err.println("Ошибка при закрытии контекста: " + e.getMessage());
            }
        }
    }

    @AfterAll
    public static void tearDownAll() {
        try {
            BrowserManager.close();
        } catch (PlaywrightException e) {
            System.err.println("Ошибка при закрытии браузера: " + e.getMessage());
        }
    }
}