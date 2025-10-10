package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AllProductsPage extends BasePage {

    private final By allProductLabel = By.xpath("//h2[contains(text(), 'All Products')]");
    private final By singleProductCard = By.xpath("//div[@class='single-products']");
    private final By firstViewProductLink = By.xpath("//a[contains(text(), 'View Product')]");
    private final By firstProductCard = By.xpath("//div[@class='single-products']");
    private final By searchInput = By.id("search_product");
    private final By submitSearchButton = By.id("submit_search");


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
        return isDisplayed(firstViewProductLink);
    }

    public void clickViewOnFirstProduct() {
        click(firstViewProductLink);
    }

    public boolean isProductNameMatch(String name) {
        if (isDisplayed(firstProductCard)) {
            return waitUntilVisible(firstProductCard).findElement(By.xpath("./div/p")).getText().equalsIgnoreCase(name);
        }
        return false;
    }

    public void typeOnSearchInput(String text) {
        type(searchInput, text);
    }

    public void clickSearchSubmitButton() {
        click(submitSearchButton);
    }

}
