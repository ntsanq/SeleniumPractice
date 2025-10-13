package enrich_exercises;

import enrich_exercises.page_objects.HomePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePageTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(HomePageTest.class);

    @Test
    @DisplayName("Test Case 10: Verify Subscription in home page")
    public void testFooterFormSubmit() throws InterruptedException {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);

        HomePage homePage = new HomePage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Scroll down to footer");
        homePage.scrollToFooterEmailInput();

        logger.info("5. Verify text 'SUBSCRIPTION'");
        assertTrue(homePage.isSubscriptionLabelDisplayed());

        logger.info("6. Enter email address in input and click arrow button");
        homePage.typeOnFooterEmailInput("email@dsf.comdf");
        homePage.clickSubscribeButton();

        logger.info("7. Verify success message 'You have been successfully subscribed!' is visible");
        driver.getPageSource().contains("You have been successfully subscribed!");
    }
}
