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
        HomePage homePage = new HomePage(driver);
        TestCasesPage testCasesPage = new TestCasesPage(driver);

        logStep("1. Launch browser and navigate to URL", () -> driver.get(HomePage.URL));

        logStep("2. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Home page title mismatch"));

        logStep("3. Click on 'Test Cases' button", homePage::clickTestCasesLink);

        logStep("4. Verify user is navigated to Test Cases page successfully", () -> {
            assertTrue(testCasesPage.isPageLabelDisplayed(), "Test Cases label not visible on page");
            assertEquals("Automation Practice Website for UI Testing - Test Cases", driver.getTitle(), "Page title does not match expected value");
        });
    }

}
