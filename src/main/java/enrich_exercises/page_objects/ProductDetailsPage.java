package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductDetailsPage extends BasePage {
    public static final String TITLE = "Automation Exercise - Product Details";

    private final By productName = By.xpath("//div[@class='product-information']/h2");
    private final By category = By.xpath("//div[@class='product-information']/p[contains(text(), 'Category')]");
    private final By price = By.xpath("//div[@class='product-information']/span/span");
    private final By quantityInput = By.id("quantity");
    private final By availability = By.xpath("//p[b[normalize-space(text())='Availability:']]");
    private final By condition   = By.xpath("//p[b[normalize-space(text())='Condition:']]");
    private final By brand = By.xpath("//p[b[normalize-space(text())='Brand:']]");
    private final By addToCartButton = By.xpath("//button[contains(., 'Add to cart')]");
    private final By hiddenProductId = By.id("product_id");

    // review form
    private final By reviewFormName = By.xpath("//form[@id='review-form']//input[@id='name']");
    private final By reviewFormEmail = By.xpath("//form[@id='review-form']//input[@id='email']");
    private final By reviewFormTextArea = By.xpath("//form[@id='review-form']//textarea[@id='review']");
    private final By reviewSubmitButton = By.id("button-review");
    private final By reviewFormMessage = By.xpath("//form[@id='review-form']//div[contains(@class,'alert')]");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return waitUntilVisible(productName).getText();
    }

    public String getCategory() {
        return waitUntilVisible(category).getText().replace("Category:", "");
    }

    public String getPrice() {
        return waitUntilVisible(price).getText();
    }

    public String getQuantity() {
        return waitUntilVisible(quantityInput).getAttribute("value");
    }

    public void setQuantity(String quantity) {
        type(quantityInput, "4");
    }

    public String getAvailability() {
        return waitUntilVisible(availability).getText().replace("Availability:", "");
    }

    public String getCondition() {
        return waitUntilVisible(condition).getText().replace("Condition:", "");
    }

    public String getBrand() {
        return waitUntilVisible(brand).getText().replace("Brand:", "");
    }


    public String getHiddenProductId() {
        return driver.findElement(hiddenProductId).getAttribute("value");
    }

    public void clickAddToCart() {
        click(addToCartButton);
    }

    public void fillReviewForm(String name, String email, String reviewDescription) {
        type(reviewFormName, name);
        type(reviewFormEmail, email);
        type(reviewFormTextArea, reviewDescription);
    }

    public void clickSubmitReviewForm() {
        click(reviewSubmitButton);
    }

    public boolean isReviewSuccessMessageDisplayed(String expect) {
        try {
            WebElement message = waitUntilVisible(reviewFormMessage);
            String text = message.getText().trim();
            return text.contains(expect);
        } catch (TimeoutException e) {
            return false;
        }
    }

}
