package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {
    public static final String TITLE = "Automation Exercise - Checkout";
    private static final String REMOVE_BUTTON_XPATH ="//tr[@id='%s']//a[@class='cart_quantity_delete']";

    private final By cartRows = By.xpath("//tr[contains(@id,'product')]");
    private final By productName = By.xpath(".//a[contains(@href, '/product_details/')]");
    private final By price = By.xpath(".//td[@class='cart_price']/p");
    private final By quantity = By.xpath(".//td[@class='cart_quantity']/button");
    private final By total = By.xpath(".//td[@class='cart_total']/p");

    // Footer
    private final By subscriptionLabel = By.xpath("//h2[contains(text(), 'Subscription')]");
    private final By footerEmailInput = By.id("susbscribe_email");
    private final By subscribeButton = By.id("subscribe");

    private final By proceedCheckoutLink = By.xpath("//a[contains(@class, 'check_out')]");
    private final By cartProductRows = By.cssSelector(".cart_info .cart_product");

    public CartPage(WebDriver driver) {
        super(driver);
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

    public int getProductsCount() {
        return waitUntilAllVisible(cartRows).size();
    }

    public boolean verifyProductDetails(int index) {
        WebElement row = waitUntilAllVisible(cartRows).get(index);
        return row.findElement(productName).isDisplayed()
                && row.findElement(price).isDisplayed()
                && row.findElement(quantity).isDisplayed()
                && row.findElement(total).isDisplayed();
    }

    public boolean isProductDisplayed(String productId) {
        return !driver.findElements(By.xpath("//tr[@id='product-" + productId + "']")).isEmpty();
    }

    public String getProductQuantity(String productId) {
        WebElement quantityElement = waitUntilVisible(
                By.xpath("//tr[@id='product-" + productId + "']//button[@class='disabled']")
        );
        return quantityElement.getText().trim();
    }

    public void clickProceedToCheckoutLink() {
        click(proceedCheckoutLink);
    }

    public void clickRemovingTheProductById(String id) {
        WebElement removeButton = waitUntilClickable(By.xpath(String.format(REMOVE_BUTTON_XPATH, id)));
        click(removeButton);
    }

    public boolean isProductRemoved(String id) {
        return waitToCheckIfElementRemoved(By.id(id));
    }

    public boolean isAnyProductDisplayed() {
        return !driver.findElements(cartProductRows).isEmpty();
    }

}
