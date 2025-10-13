package enrich_exercises.page_objects;

import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPage extends BasePage {
    public static final String TITLE = "Automation Exercise - Signup / Login";

    private static final org.apache.logging.log4j.Logger logger = LogManager.getLogger(LoginPage.class);

    private static final Logger log = LoggerFactory.getLogger(LoginPage.class);
    private final By loginFormLabel = By.xpath("//div[@class='login-form']//h2[contains(text(), 'Login to your account')]");
    private final By loginEmailInput = By.xpath("//div[@class='login-form']//input[@name='email']");
    private final By loginPasswordInput = By.xpath("//div[@class='login-form']//input[@name='password']");
    private final By loginSubmitButton = By.xpath("//div[@class='login-form']//button[@type='submit']");
    private final By loginError = By.xpath("//form[@action='/login']//p[contains(text(), 'Your email or password is incorrect')]");

    private final By registerFormLabel = By.xpath("//div[@class='signup-form']//h2[contains(text(), 'New User Signup!')]");
    private final By registerEmailInput = By.xpath("//div[@class='signup-form']//input[@name='email']");
    private final By registerNameInput = By.xpath("//div[@class='signup-form']//input[@name='name']");
    private final By registerSubmitButton = By.xpath("//div[@class='signup-form']//button[@type='submit']");
    private final By errorMessage = By.xpath("//form[@action='/signup']//p");
    public String df = "//div[@class='signup-form']//input[@name='%s']"; // Todo: String.format(df, "email") refactor xpath elelments

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void submitRegisterInfo(String name, String email) {
        type(registerNameInput, name);
        type(registerEmailInput, email);
        click(registerSubmitButton); // split out
    }

    public void inputEmail(String value) {
        type(By.xpath(String.format(df, "email")), value);
    }

    public void inputName(String value) {
        type(By.xpath(String.format(df, "name")), value);
    }

    public void inputFieldAndValue(String field, String value) {
        type(By.xpath(String.format(df, field)), value);
    }

    public void clickRegisterButton() {
        click(registerSubmitButton);
    }

    public void submitLoginInfo(String email, String password) {
        type(loginEmailInput, email);
        type(loginPasswordInput, password);
        click(loginSubmitButton);
    }

    public boolean isExistingEmailErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return waitUntilVisible(errorMessage).getText();
    }

    public boolean isLoginErrorDisplayed() {
        return isDisplayed(loginError);
    }

    public boolean hasLoginLabelDisplayed() {
        return isDisplayed(loginFormLabel);
    }

    public boolean hasRegisterLabelDisplayed() {
        return isDisplayed(registerFormLabel);
    }
}
