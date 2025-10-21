package enrich_exercises.page_objects;

import enrich_exercises.models.UserRegisterData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class CheckoutPage extends BasePage {

    private static final String HEADING_XPATH = "//h2[contains(text(), '%s')]";
    private static final By commentTextArea = By.name("message");
    private static final By placeOrderLink = By.xpath("//a[contains(text(), 'Place Order')]");

    private final By deliveryAddressSection = By.id("address_delivery");
    private final By billingAddressSection = By.id("address_invoice");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeadingDisplayed(String text) {
        By locator = By.xpath(String.format(HEADING_XPATH, text));
        return isDisplayed(locator);
    }

    public void typeOnCommentTextArea(String comment) {
        type(commentTextArea, comment);
    }

    public void clickPlaceOrderLink() {
        click(placeOrderLink);
    }

    private List<String> getAddressLines(By locator) {
        return driver.findElement(locator).getText().lines().map(String::trim).toList();
    }

    public boolean isDeliveryAddressMatching(UserRegisterData user) {
        List<String> deliveryLines = getAddressLines(deliveryAddressSection);
        return deliveryLines.stream().anyMatch(line -> line.contains(user.address1))
                && deliveryLines.stream().anyMatch(line -> line.contains(user.city))
                && deliveryLines.stream().anyMatch(line -> line.contains(user.country));
    }

    public boolean isBillingAddressMatching(UserRegisterData user) {
        List<String> billingLines = getAddressLines(billingAddressSection);
        return billingLines.stream().anyMatch(line -> line.contains(user.address1))
                && billingLines.stream().anyMatch(line -> line.contains(user.city))
                && billingLines.stream().anyMatch(line -> line.contains(user.country));
    }

}
