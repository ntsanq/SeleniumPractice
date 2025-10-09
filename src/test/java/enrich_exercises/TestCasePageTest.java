package enrich_exercises;

import enrich_exercises.page_objects.HomePage;
import enrich_exercises.page_objects.TestCasesPage;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCasePageTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(TestCasePageTest.class);

    @Test
    public void testAccessingThePage() {
        driver.get("https://automationexercise.com/");

        HomePage homePage = new HomePage(driver);
        TestCasesPage testCasesPage = new TestCasesPage(driver);

        homePage.clickTestCasesLink();
        assertTrue(testCasesPage.isPageLabelDisplayed(), "Can not find Test cases label");
        assertEquals("Automation Practice Website for UI Testing - Test Cases", driver.getTitle(), "Page title is not match");
        logger.info("Successfully test Test Cases page");
    }
}
