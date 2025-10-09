package enrich_exercises;

import enrich_exercises.models.ContactUsData;
import enrich_exercises.page_objects.ContactUsPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.utils.TestDataLoader;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactUsTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(ContactUsTest.class);

    @Test
    public void testAccessContactUsPage() {
        driver.get("https://automationexercise.com/");
        List<ContactUsData> contactDatas = TestDataLoader.loadContactUsData("contactUsData.json");
        ContactUsData contactData = contactDatas.getFirst();

        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = new ContactUsPage(driver);
        homePage.clickContactUsLink();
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
        logger.info("Succesfully test Contact Us page");
    }
}
