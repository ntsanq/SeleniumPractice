package enrich_exercises;

import enrich_exercises.page_objects.ContactUsPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.utils.TestDataLoader;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactUsTest extends BaseTest {
    @Test
    public void testAccessContactUsPage() {
        driver.get("https://automationexercise.com/");
        List<Map<String, String>> contactDatas = TestDataLoader.loadContactFormData("contactUsData.json");
        Map<String, String> contactData = contactDatas.getFirst();

        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = new ContactUsPage(driver);
        homePage.clickContactUsButton();
        assertTrue(contactUsPage.isFormLabelDisplayed());
        contactUsPage.submitForm(
            contactData.get("name"),
            contactData.get("email"),
            contactData.get("subject"),
            contactData.get("message"),
            System.getProperty("user.dir") + "/" + contactData.get("filePath")
        );

        assertTrue(contactUsPage.isAlertPresent());
        assertEquals("Press OK to proceed!", contactUsPage.getAlertText());
        contactUsPage.confirmSubmittingAlert();
        assertEquals("Automation Exercise - Contact Us", driver.getTitle());
        contactUsPage.clickBackHome();
        assertEquals("Automation Exercise", driver.getTitle());
    }
}
