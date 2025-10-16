package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private static final String HEADING_XPATH = "//h2[contains(text(), '%s')]";
    private static final By commentTextArea = By.name("message");
    private static final By placeOrderLink = By.xpath("//a[contains(text(), 'Place Order')]");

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

}
