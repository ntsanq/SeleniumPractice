package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeleteAccountPage extends BasePage {

    private final By successMessage = By.cssSelector("h2[data-qa='account-deleted']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public DeleteAccountPage (WebDriver driver) {
        super(driver);
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    public void clickContinueButton() {
        click(continueButton);
    }

}
