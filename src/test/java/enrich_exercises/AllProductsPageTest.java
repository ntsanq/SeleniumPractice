package enrich_exercises;

import enrich_exercises.page_objects.AllProductsPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.page_objects.ProductDetailsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AllProductsPageTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(AllProductsPageTest.class);

    @Test
    @DisplayName("Test Case 8: Verify All Products and Product Detail Page")
    public void testAllProductsPage() {
        logger.info("1. Launch browser and navigate to homepage");
        logger.info("2. Launch browser and navigate to homepage");
        driver.get(HomePage.URL);

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle(), "Home page title does not match");

        logger.info("4. Click on 'Products' button");
        homePage.clickAllProductsLink();

        logger.info("5. Verify user is navigated to ALL PRODUCTS page successfully");
        assertTrue(allProductsPage.isAllProductsLabelDisplayed(), "Can not see AllProductsLabel be displayed");

        logger.info("6. Verify the products list is visible");
        assertTrue(allProductsPage.isThereAnyProduct(), "There is no product in the All products page");


        logger.info("7. Click on 'View Product' of first product");
        assertTrue(allProductsPage.isThereAnyViewProductLink(), "There is no product in the All products page");
        allProductsPage.clickViewOnFirstProduct();

        logger.info("8. Verify user is navigated to product detail page");
        assertEquals(ProductDetailsPage.TITLE, driver.getTitle());
    }

    @Test
    @DisplayName("Test Case 9: Search Product")
    public void testSearchProduct() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        String keyword = "stylish";

        logger.info("3. Verify that home page is visible successfully\n");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Click on 'Products' button");
        homePage.clickAllProductsLink();


        logger.info("5. Verify user is navigated to ALL PRODUCTS page successfully");
        assertEquals(AllProductsPage.TITLE, driver.getTitle(), "Page title is not as expected");

        logger.info("6. Enter product name in search input and click search button\n");
        allProductsPage.searchForProduct(keyword);

        logger.info("7. Verify 'SEARCHED PRODUCTS' is visible");
        assertTrue(allProductsPage.isSearchedProductLabelDisplayed(),
                "'SEARCHED PRODUCTS' label not visible!");

        logger.info("Step 4: Verify search results");
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("search=" + keyword));
        assertTrue(allProductsPage.areResultsMatching(keyword),
                "Some results did not match the keyword!");

        logger.info("8. Verify all the products related to search are visible");
    }
}
