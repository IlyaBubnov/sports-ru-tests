package tests;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatchCenterTest extends BaseTest {

    //проверить наличие и работу ссылки "Матч-центр" (важный и актуальный раздел)
    @Test
    public void matchCenterLinkWorks() {
        page.navigate("https://www.sports.ru/");

        var matchCenterLink = page.getByRole(
                AriaRole.LINK, new Page.GetByRoleOptions().
                        setName(Pattern.compile("Матч-центр", Pattern.CASE_INSENSITIVE)));

        assertTrue(matchCenterLink.isVisible(), "ссылка 'Матч-центр' не найдена");

        matchCenterLink.click();

        assertTrue(page.url().contains("football/match"), "переход в раздел 'Матч-центр' не состоялся...");
    }
}
