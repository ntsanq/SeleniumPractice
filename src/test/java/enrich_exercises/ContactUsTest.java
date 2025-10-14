package enrich_exercises;

import enrich_exercises.models.ContactUsData;
import enrich_exercises.page_objects.ContactUsPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactUsTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger();

    @Test
    @DisplayName("Test Case 6: Contact Us Form")
    public void testAccessContactUsPage() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);

        List<ContactUsData> contactsData = TestDataLoader.loadContactUsData("contactUsData.json");
        ContactUsData contactData = contactsData.getFirst();

        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = new ContactUsPage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Click on 'Contact Us' button");
        homePage.clickContactUsLink();

        logger.info("5. Verify 'GET IN TOUCH' is visible");
        assertTrue(contactUsPage.isFormLabelDisplayed());

        logger.info("6. Enter name, email, subject and message");
        logger.info("7. Upload file");
        logger.info("8. Click 'Submit' button");
        contactUsPage.submitForm(
            contactData.name,
            contactData.email,
            contactData.subject,
            contactData.message,
            System.getProperty("user.dir") + "/" + contactData.filePath
        );
        logger.info("9. Click OK button");
        assertTrue(contactUsPage.isSubmissionAlertDisplayed());
        assertEquals("Press OK to proceed!", contactUsPage.getSubmissionAlertText());
        contactUsPage.confirmSubmittingAlert();

        logger.info("10. Verify success message 'Success! Your details have been submitted successfully.' is visible");
        assertTrue(contactUsPage.isSuccessMessageDisplayed());

        logger.info("11. Click 'Home' button and verify that landed to home page successfully");
        contactUsPage.clickBackHome();
        assertEquals(HomePage.TITLE, driver.getTitle());
    }
}
