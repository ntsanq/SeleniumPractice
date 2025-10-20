package enrich_exercises.page_objects;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public static final String TITLE = "Automation Exercise - Signup / Login";

    private static final Logger logger = LogManager.getLogger();

    // Common XPath Templates
    private static final String FORM_LABEL_XPATH = "//div[@class='%s']//h2[contains(text(), '%s')]";
    private static final String FORM_INPUT_XPATH = "//div[@class='%s']//input[@name='%s']";
    private static final String FORM_BUTTON_XPATH = "//div[@class='%s']//button[@type='%s']";
    private static final String FORM_ERROR_XPATH = "//form[@action='/%s']//p";

    // Specific identifiers
    private static final String LOGIN_FORM = "login-form";
    private static final String REGISTER_FORM = "signup-form";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Dynamic Locator Helpers
    private By getFormLabel(String formClass, String labelText) {
        return By.xpath(String.format(FORM_LABEL_XPATH, formClass, labelText));
    }
    private By getFormInput(String formClass, String inputName) {
        return By.xpath(String.format(FORM_INPUT_XPATH, formClass, inputName));
    }
    private By getFormButton(String formClass) {
        return By.xpath(String.format(FORM_BUTTON_XPATH, formClass, "submit"));
    }
    private By getFormError(String actionName) {
        return By.xpath(String.format(FORM_ERROR_XPATH, actionName));
    }

    // Verification Methods
    public boolean isLoginLabelDisplayed() {
        return isDisplayed(getFormLabel(LOGIN_FORM, "Login to your account"));
    }
    public boolean isRegisterLabelDisplayed() {
        return isDisplayed(getFormLabel(REGISTER_FORM, "New User Signup!"));
    }
    public boolean isLoginErrorDisplayed() {
        return isDisplayed(getFormError("login"));
    }
    public boolean isExistingEmailErrorDisplayed() {
        return isDisplayed(getFormError("signup"));
    }
    public String getRegisterErrorMessage() {
        return waitUntilVisible(getFormError("signup")).getText();
    }


    public void fillNameAndEmailOnLogin(String email, String password) {
        type(getFormInput(LOGIN_FORM, "email"), email);
        type(getFormInput(LOGIN_FORM, "password"), password);
    }
    public void clickLoginSubmitButton() {
        click(getFormButton(LOGIN_FORM));
    }

    public void fillNameAndEmailOnRegistration(String name, String email) {
        type(getFormInput(REGISTER_FORM, "name"), name);
        type(getFormInput(REGISTER_FORM, "email"), email);
    }
    public void clickRegistrationSubmitButton() {
        click(getFormButton(REGISTER_FORM));
    }
}
