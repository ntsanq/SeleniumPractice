package enrich_exercises;

import enrich_exercises.page_objects.HomePage;
import enrich_exercises.page_objects.TestCasesPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCasePageTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger();

    @Test
    @DisplayName("Test Case 7: Verify Test Cases Page")
    public void testAccessingThePage() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);

        HomePage homePage = new HomePage(driver);
        TestCasesPage testCasesPage = new TestCasesPage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Click on 'Test Cases' button");
        homePage.clickTestCasesLink();

        logger.info("5. Verify user is navigated to test cases page successfully");
        assertTrue(testCasesPage.isPageLabelDisplayed(), "Can not find Test cases label");
        assertEquals("Automation Practice Website for UI Testing - Test Cases", driver.getTitle(), "Page title is not match");
    }
}
