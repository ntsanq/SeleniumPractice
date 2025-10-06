package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountCreatedPage extends BasePage {

    private final By createdAnnouncementHeader = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSuccessfullyCreated() {
        return isDisplayed(createdAnnouncementHeader);
    }

    public void clickContinue() {
        click(continueButton);
    }

}
