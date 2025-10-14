package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AllProductsPage extends BasePage {
    public static final String TITLE = "Automation Exercise - All Products";

    private final By allProductLabel = By.xpath("//h2[contains(text(), 'All Products')]");
    private final By singleProductCard = By.xpath("//div[@class='single-products']");
    private final By viewProductLinks = By.xpath("//a[contains(text(), 'View Product')]");
    private final By productCards = By.xpath("//div[@class='single-products']");
    private final By searchInput = By.id("search_product");
    private final By submitSearchButton = By.id("submit_search");
    private final By searchedProductsLabel = By.xpath("//h2[contains(text(), 'Searched Products')]");

    private final By childAddToCartButton = By.xpath(".//div/a[contains(text(), 'Add to cart')]");

    private final By modal = By.id("cartModal");
    private final By childContinueShoppingButton = By.xpath(".//button[contains(text(), 'Continue Shopping')]");
    private final By childViewCartLink = By.xpath("//a[contains(., 'View Cart')]");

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
        return isDisplayed(viewProductLinks);
    }

    public void clickViewOnFirstProduct() {
        click(viewProductLinks);
    }

    public boolean areResultsMatching(String keyword) {
        List<WebElement> productCardsList = waitUntilAllVisible(productCards);

        if (productCardsList.isEmpty()) {
            return false;
        }
        String searchName = keyword.toLowerCase();
        boolean allMatch = true;


        for (WebElement card : productCardsList) {
            WebElement nameElement = card.findElement(By.xpath("./div/p"));
            String actualName = nameElement.getText().toLowerCase();
            if (!actualName.contains(searchName)) {
                allMatch = false;
            }
        }

        return allMatch;
    }

    public void searchForProduct(String productName) {
        type(searchInput, productName);
        click(submitSearchButton);
    }

    public boolean isSearchedProductLabelDisplayed() {
        return isDisplayed(searchedProductsLabel);
    }

    public void addFirstProductToCart() {
        WebElement firstCard = waitUntilAllVisible(productCards).getFirst();
        hover(firstCard);
        WebElement addButton = firstCard.findElement(childAddToCartButton);
        click(addButton);
    }

    public void addSecondProductToCart() {
        WebElement secondCard = waitUntilAllVisible(productCards).get(1);
        hover(secondCard);
        WebElement addButton = secondCard.findElement(childAddToCartButton);
        click(addButton);
    }

    public void clickContinueButtonAfterAddingToCart() {
        WebElement continueButton = waitUntilVisible(modal).findElement(childContinueShoppingButton);
        continueButton.click();
    }

    public void clickViewCartLink() {
        WebElement continueModal = waitUntilVisible(modal);
        click(continueModal.findElement(childViewCartLink));
    }
}
