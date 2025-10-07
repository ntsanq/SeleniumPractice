package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

    private final By loginButton = By.xpath("//a[contains(text(), 'Signup / Login')]");
    private final By logoutButton = By.xpath("//a[contains(text(), 'Logout')]");
    private final By loggedInUserTitle = By.xpath("//a[contains(text(), 'Logged in as')]");
    private final By deleteButton = By.xpath("//a[contains(text(), 'Delete')]");

    public HomePage (WebDriver driver) {
        super(driver);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public void clickDeleteButton() {
        click(deleteButton);
    }

    public void clickLogoutButton() {
        click(logoutButton);
    }

    public boolean isLoggedIn() {
        return isDisplayed(logoutButton) && isDisplayed(loggedInUserTitle);
    }

}
