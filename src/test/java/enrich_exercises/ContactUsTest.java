package enrich_exercises;

import enrich_exercises.models.ContactUsData;
import enrich_exercises.page_objects.ContactUsPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.utils.TestDataLoader;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactUsTest extends BaseTest {
    @Test
    public void testAccessContactUsPage() {
        driver.get("https://automationexercise.com/");
        List<ContactUsData> contactDatas = TestDataLoader.loadContactUsData("contactUsData.json");
        ContactUsData contactData = contactDatas.getFirst();

        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = new ContactUsPage(driver);
        homePage.clickContactUsButton();
        assertTrue(contactUsPage.isFormLabelDisplayed());
        contactUsPage.submitForm(
            contactData.name,
            contactData.email,
            contactData.subject,
            contactData.message,
            System.getProperty("user.dir") + "/" + contactData.filePath
        );

        assertTrue(contactUsPage.isAlertPresent());
        assertEquals("Press OK to proceed!", contactUsPage.getAlertText());
        contactUsPage.confirmSubmittingAlert();
        assertEquals("Automation Exercise - Contact Us", driver.getTitle());
        assertTrue(contactUsPage.isSuccessMessageDisplayed());
        contactUsPage.clickBackHome();
        assertEquals("Automation Exercise", driver.getTitle());
    }
}
