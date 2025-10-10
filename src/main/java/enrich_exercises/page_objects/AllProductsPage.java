package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AllProductsPage extends BasePage {

    private final By allProductLabel = By.xpath("//h2[contains(text(), 'All Products')]");
    private final By singleProductCard = By.xpath("//div[@class='single-products']");
    private final By viewProductLink = By.xpath("//a[contains(text(), 'View Product')]");

    public AllProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAllProductsLabelDisplayed() {
        return isDisplayed(allProductLabel);
    }

    public List<WebElement> getProducts() {
        return driver.findElements(singleProductCard);
    }

    public boolean isThereAnyProduct() {
        return !getProducts().isEmpty();
    }

    public boolean isThereAnyViewProductLink() {
        return isDisplayed(viewProductLink);
    }

    public void clickViewOnFirstProduct() {
        click(viewProductLink);
    }

}
