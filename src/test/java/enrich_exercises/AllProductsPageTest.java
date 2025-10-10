package enrich_exercises;

import enrich_exercises.page_objects.AllProductsPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.page_objects.ProductDetailsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AllProductsPageTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(AllProductsPageTest.class);

    @Test
    public void testAllProductsPage() {
        driver.get("https://automationexercise.com/");

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

        homePage.clickAllProductsLink();
        assertTrue(allProductsPage.isAllProductsLabelDisplayed(), "Can not see AllProductsLabel be displayed");
        assertTrue(allProductsPage.isThereAnyProduct(), "There is no product in the All products page");
        assertTrue(allProductsPage.isThereAnyViewProductLink(), "There is no product in the All products page");
        allProductsPage.clickViewOnFirstProduct();
        assertEquals("Automation Exercise - Product Details", driver.getTitle());
        logger.info("Product details:");
        logger.info("Name: {}", productDetailsPage.getProductName());
        logger.info("Category: {}", productDetailsPage.getCategory());
        logger.info("Price: {}", productDetailsPage.getPrice());
        logger.info("Availability: {}", productDetailsPage.getAvailability());
        logger.info("Condition: {}", productDetailsPage.getCondition());
        logger.info("Brand: {}", productDetailsPage.getBrand());
        logger.info("Successfully test all products page");
    }

    @Test
    public void testOnSearchingProduct() {
        driver.get("https://automationexercise.com/");
        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        String search = "stylish";

        assertEquals("Automation Exercise", driver.getTitle());
        homePage.clickAllProductsLink();
        assertEquals("Automation Exercise - All Products", driver.getTitle());
        allProductsPage.typeOnSearchInput(search);
        allProductsPage.clickSearchSubmitButton();
        allProductsPage.isProductNameMatch(search);

        var currentUrl = driver.getCurrentUrl();
        Assertions.assertNotNull(currentUrl);
        assertTrue(currentUrl.contains("search=" + search),
                "URL does not contain expected search parameter! Actual: " + currentUrl);
    }
}
