package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    public static final String TITLE = "Automation Exercise";
    public static final String URL = "https://automationexercise.com/";

    // Navigation items
    private final By loginButton = By.xpath("//ul[contains(@class,'nav')]//li//a[contains(text(), 'Signup / Login')]");
    private final By logoutButton = By.xpath("//ul[contains(@class,'nav')]//li//a[contains(text(), 'Logout')]");
    private final By loggedInUserTitle = By.xpath("//ul[contains(@class,'nav')]//li//a[contains(text(), 'Logged in as')]");
    private final By deleteButton = By.xpath("//ul[contains(@class,'nav')]//li//a[contains(text(), 'Delete Account')]");
    private final By contactUsLink = By.xpath("//ul[contains(@class,'nav')]//li//a[contains(text(), 'Contact us')]");
    private final By testCasesLink = By.xpath("//ul[contains(@class,'nav')]//li//a[contains(text(), 'Test Cases')]");
    private final By allProductsLink = By.xpath("//ul[contains(@class,'nav')]//li//a[contains(text(), 'Products')]");
    private final By cartPageLink = By.xpath("//ul[contains(@class,'nav')]//li//a[contains(text(), 'Cart')]");

    // Products list
    private final By viewProductLink = By.xpath("//div[@class='choose']//a[contains(text(), 'View Product')]");

    // Footer
    private final By subscriptionLabel = By.xpath("//h2[contains(text(), 'Subscription')]");
    private final By footerEmailInput = By.id("susbscribe_email");
    private final By subscribeButton = By.id("subscribe");

    private final LeftSideBar sidebar;

    public HomePage (WebDriver driver) {
        super(driver);
        this.sidebar = new LeftSideBar(driver);
    }

    public LeftSideBar getSidebar() {
        return sidebar;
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

    public void clickContactUsLink() {
        click(contactUsLink);
    }

    public void clickTestCasesLink() {
        click(testCasesLink);
    }

    public void clickAllProductsLink() {
        click(allProductsLink);
    }

    public boolean isLoggedIn() {
        return isDisplayed(logoutButton) && isDisplayed(loggedInUserTitle);
    }

    public void scrollToFooterEmailInput() {
        scrollIntoView(waitUntilVisible(footerEmailInput));
    }

    public void typeOnFooterEmailInput(String email) {
        type(footerEmailInput, email);
    }

    public boolean isSubscriptionLabelDisplayed() {
        return isDisplayed(subscriptionLabel);
    }

    public void clickSubscribeButton() {
        click(subscribeButton);
    }

    public void clickCartPageLink() {
        click(cartPageLink);
    }

    public void clickOnAnyViewProductLink() {
        click(viewProductLink);
    }
}
