package enrich_exercises;

import enrich_exercises.page_objects.AllProductsPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.page_objects.ProductDetailsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AllProductsPageTest extends BaseTest {

    @Test
    @DisplayName("Test Case 8: Verify All Products and Product Detail Page")
    public void testAllProductsPage() {
        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

        logStep("1. Launch browser and navigate to homepage", () -> driver.get(HomePage.URL));

        logStep("2. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Home page title does not match"));

        logStep("3. Click on 'Products' button", homePage::clickAllProductsLink);

        logStep("4. Verify user is navigated to ALL PRODUCTS page successfully", () -> assertTrue(allProductsPage.isAllProductsLabelDisplayed(), "Can not see AllProductsLabel be displayed"));

        logStep("5. Verify the products list is visible", () -> assertTrue(allProductsPage.isThereAnyProduct(), "There is no product in the All products page"));

        logStep("6. Click on 'View Product' of first product", () -> {
            assertTrue(allProductsPage.isThereAnyViewProductLink(), "There is no product in the All products page");
            allProductsPage.clickViewOnFirstProduct();
        });

        logStep("7. Verify user is navigated to product detail page", () -> assertEquals(ProductDetailsPage.TITLE, driver.getTitle(), "User not navigated to Product Details page"));
    }

    @Test
    @DisplayName("Test Case 9: Search Product")
    public void testSearchProduct() {
        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        String keyword = "stylish";

        logStep("1. Launch browser", () -> {
        });
        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Home page title mismatch"));

        logStep("4. Click on 'Products' button", homePage::clickAllProductsLink);

        logStep("5. Verify user is navigated to ALL PRODUCTS page successfully", () -> assertEquals(AllProductsPage.TITLE, driver.getTitle(), "Page title is not as expected"));

        logStep("6. Enter product name in search input and click search button", () -> allProductsPage.searchForProduct(keyword));

        logStep("7. Verify 'SEARCHED PRODUCTS' is visible", () -> assertTrue(allProductsPage.isSearchedProductLabelDisplayed(), "'SEARCHED PRODUCTS' label not visible!"));

        logStep("8. Verify all the products related to search are visible", () -> {
            assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("search=" + keyword), "Search URL parameter not found!");
            assertTrue(allProductsPage.areResultsMatching(keyword), "Some results did not match the keyword!");
        });
    }
}
