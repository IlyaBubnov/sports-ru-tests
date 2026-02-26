package org.ilich;

import com.microsoft.playwright.*;

public class BrowserManager {

    private static Playwright playwright;
    private static Browser browser;

    public static BrowserContext createBrowserContext() {
        try {
            if (playwright == null) {
                playwright = Playwright.create();
            }
            if (browser == null) {
                String browserType = System.getProperty("BROWSER", "chromium").toLowerCase();
                BrowserType type = switch (browserType) {
                    case "webkit" -> playwright.webkit();
                    case "firefox" -> playwright.firefox();
                    default -> playwright.chromium();
                };
                browser = type.launch(new BrowserType.LaunchOptions().setHeadless(false));
            }
            return browser.newContext();
        } catch (PlaywrightException e) {
            System.err.println("Не удалось создать контекст: " + e.getMessage());
            return null;
        }
    }

    public static void close() {
        try {
            if (browser != null) {
                browser.close();
                browser = null;       // <- обнуляем, чтобы при следующем запуске создался новый
            }
            if (playwright != null) {
                playwright.close();
                playwright = null;     // <- тоже обнуляем
            }
        } catch (PlaywrightException e) {
            System.err.println("Ошибка при закрытии браузера: " + e.getMessage());
        }
    }
}