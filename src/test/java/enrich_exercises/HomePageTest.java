package enrich_exercises;

import enrich_exercises.page_objects.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePageTest extends BaseTest {

    @Test
    @DisplayName("Test Case 10: Verify Subscription in home page")
    public void testFooterFormSubmit() {
        HomePage homePage = new HomePage(driver);

        logStep("1. Launch browser and navigate to URL", () -> driver.get(HomePage.URL));

        logStep("2. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Home page title mismatch"));

        logStep("3. Scroll down to footer", homePage::scrollToFooterEmailInput);

        logStep("4. Verify text 'SUBSCRIPTION' is visible", () -> assertTrue(homePage.isSubscriptionLabelDisplayed(), "'SUBSCRIPTION' label not visible in footer"));

        logStep("5. Enter email address in input and click arrow button", () -> {
            homePage.typeOnFooterEmailInput("email@dsf.comdf");
            homePage.clickSubscribeButton();
        });

        logStep("6. Verify success message 'You have been successfully subscribed!' is visible", () -> assertTrue(driver.getPageSource().contains("You have been successfully subscribed!"), "Success message not found on page"));
    }

}
