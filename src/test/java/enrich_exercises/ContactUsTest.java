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
        List<ContactUsData> contactsData = TestDataLoader.loadContactUsData("contactUsData.json");
        ContactUsData contactData = contactsData.getFirst();

        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = new ContactUsPage(driver);

        logStep("1. Launch browser and navigate to URL", () -> driver.get(HomePage.URL));

        logStep("2. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Home page title mismatch"));

        logStep("3. Click on 'Contact Us' button", homePage::clickContactUsLink);

        logStep("4. Verify 'GET IN TOUCH' is visible", () -> assertTrue(contactUsPage.isFormLabelDisplayed(), "'GET IN TOUCH' label is not visible"));

        logStep("5. Enter name, email, subject and message, upload file, and click 'Submit' button", () -> contactUsPage.submitForm(contactData.name, contactData.email, contactData.subject, contactData.message, System.getProperty("user.dir") + "/" + contactData.filePath));

        logStep("6. Verify submission alert is displayed and confirm it", () -> {
            assertTrue(contactUsPage.isSubmissionAlertDisplayed(), "Submission alert not displayed");
            assertEquals("Press OK to proceed!", contactUsPage.getSubmissionAlertText(), "Unexpected alert message");
            contactUsPage.confirmSubmittingAlert();
        });

        logStep("7. Verify success message 'Success! Your details have been submitted successfully.' is visible", () -> assertTrue(contactUsPage.isSuccessMessageDisplayed(), "Success message not displayed"));

        logStep("8. Click 'Home' button and verify that landed to home page successfully", () -> {
            contactUsPage.clickBackHome();
            assertEquals(HomePage.TITLE, driver.getTitle(), "User did not navigate back to home page");
        });
    }

}
