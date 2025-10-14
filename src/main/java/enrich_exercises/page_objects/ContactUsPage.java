package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class ContactUsPage extends BasePage {
    public static final String TITLE = "Automation Exercise - Contact Us";

    private final By formLabel = By.xpath("//h2[contains(., 'Get In Touch')]");
    private final By nameInput = By.name("name");
    private final By emailInput = By.name("email");
    private final By subjectInput = By.name("subject");
    private final By messageInput = By.id("message");
    private final By fileUploadInput = By.name("upload_file");
    private final By submitButton = By.name("submit");
    private final By successMessage = By.xpath("//div[contains(text(), 'Success! Your details have been submitted successfully')]");
    private final By backHomeButton = By.xpath("//a/span[contains(text(), 'Home')]");

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isFormLabelDisplayed() {
        return isDisplayed(formLabel);
    }

    public void confirmSubmittingAlert() {
        if (isAlertPresent() && Objects.equals(getAlertText(), "Press OK to proceed!")) {
            acceptAlert();
        }
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    public void clickBackHome() {
        click(backHomeButton);
    }

    public void submitForm(String name, String email, String subject, String message, String filePath) {
        type(nameInput, name);
        type(emailInput, email);
        type(subjectInput, subject);
        type(messageInput, message);
        type(fileUploadInput, filePath);
        click(submitButton);
    }

    public boolean isSubmissionAlertDisplayed() {
        return isAlertPresent();
    }

    public String getSubmissionAlertText() {
        return getAlertText();
    }

    public void confirmSubmissionAlert() {
        acceptAlert();
    }
}
