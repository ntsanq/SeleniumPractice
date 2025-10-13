package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasesPage extends BasePage {
    public static final String TITLE = "Automation Practice Website for UI Testing - Test Cases";

    private final By pageLabel = By.xpath("//h2/b[contains(text(), 'Test Cases')]");

    public TestCasesPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLabelDisplayed() {
        return isDisplayed(pageLabel);
    }

}
