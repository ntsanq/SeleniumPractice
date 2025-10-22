package enrich_exercises;

import enrich_exercises.page_objects.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ScrollTest extends BaseTest {
    @Test
    @DisplayName("Test Case 25: Verify Scroll Up using 'Arrow' button and Scroll Down functionality")
    public void testScrollUpWithArrowButton() {
        logStep("1. Launch browser", () -> {});

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("4. Scroll down page to bottom", homePage::scrollToBottom);

        logStep("5. Verify 'SUBSCRIPTION' is visible", () ->
                assertTrue(homePage.isSubscriptionVisible(), "'SUBSCRIPTION' section not visible!")
        );

        logStep("6. Click on arrow at bottom right side to move upward", homePage::clickScrollUpArrow);

        logStep("7. Verify that page is scrolled up and main banner text is visible", () ->
                assertTrue(homePage.isTopBannerVisible(), "'Full-Fledged practice website for Automation Engineers' text not visible!")
        );
    }

    @Test
    @DisplayName("Test Case 26: Verify Scroll Up without 'Arrow' button and Scroll Down functionality")
    public void testScrollUpWithoutArrowButton() {
        logStep("1. Launch browser", () -> {});

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);

        logStep("3. Verify that home page is visible successfully",  () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("4. Scroll down page to bottom", homePage::scrollToBottom);

        logStep("5. Verify 'SUBSCRIPTION' is visible", () ->
                assertTrue(homePage.isSubscriptionLabelDisplayed(), "'SUBSCRIPTION' section not visible!")
        );

        logStep("6. Scroll up page to top", homePage::scrollToTop);

        logStep("7. Verify that page is scrolled up and main banner text is visible", () ->
                assertTrue(homePage.isTopBannerVisible(), "'Full-Fledged practice website for Automation Engineers' text not visible!")
        );
    }
}
