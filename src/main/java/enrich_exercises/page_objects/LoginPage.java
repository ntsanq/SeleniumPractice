package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By loginFormLabel = By.xpath("//div[@class='login-form']//h2[contains(text(), 'Login to your account')]");
    private final By loginEmailInput = By.xpath("//div[@class='login-form']//input[@name='email']");
    private final By loginPasswordInput = By.xpath("//div[@class='login-form']//input[@name='password']");
    private final By loginSubmitButton = By.xpath("//div[@class='login-form']//button[@type='submit']");
    private final By loginError = By.xpath("//form[@action='/login']//p[contains(text(), 'Your email or password is incorrect')]");

    private final By registerFormLabel = By.xpath("//div[@class='signup-form']//h2[contains(text(), 'New User Signup!')]");
    private final By registerEmailInput = By.xpath("//div[@class='signup-form']//input[@name='email']");
    private final By registerNameInput = By.xpath("//div[@class='signup-form']//input[@name='name']");
    private final By registerSubmitButton = By.xpath("//div[@class='signup-form']//button[@type='submit']");
    private final By existingEmailError = By.xpath("//form[@action='/signup']//p[contains(text(), 'Email Address already exist')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void submitRegisterInfo(String name, String email) {
        type(registerNameInput, name);
        type(registerEmailInput, email);
        click(registerSubmitButton);
    }

    public void submitLoginInfo(String email, String password) {
        type(loginEmailInput, email);
        type(loginPasswordInput, password);
        click(loginSubmitButton);
    }

    public boolean isExistingEmailErrorDisplayed() {
        return isDisplayed(existingEmailError);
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
