package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private final By registerNameInput = By.xpath("//div[@class='signup-form']//input[@name='name']");
    private final By registerEmailInput = By.xpath("//div[@class='signup-form']//input[@name='email']");
    private final By submitButton = By.xpath("//div[@class='signup-form']//button[@type='submit']");
    private final By emailError = By.xpath("//p[contains(text(), 'Email Address already exist')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void fillBasicRegisterInfo(String name, String email) {
        type(registerNameInput, name);
        type(registerEmailInput, email);
        click(submitButton);
    }

    public boolean isEmailError() {
        return isDisplayed(emailError);
    }
}
