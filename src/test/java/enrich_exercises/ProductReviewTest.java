package enrich_exercises;

import enrich_exercises.page_objects.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductReviewTest extends BaseTest {

    @Test
    @DisplayName("Test Case 21: Add review on product")
    public void testReviewProduct() {
        logStep("1. Launch browser", () -> {
        });

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

        logStep("3. Click on 'Products' button", homePage::clickAllProductsLink);
        logStep("4. Verify user is navigated to ALL PRODUCTS page successfully", () -> {
            assertEquals(AllProductsPage.TITLE, driver.getTitle());
        });
        logStep("5. Click on 'View Product' button", allProductsPage::clickViewOnFirstProduct);
        logStep("6. Verify 'Write Your Review' is visible", () -> assertTrue(driver.getPageSource().contains("Write Your Review")));
        logStep("7. Enter name, email and review", () -> {
                    productDetailsPage.fillReviewForm("Sang Ng", "sang@gmail.com", "Review ne");
                    productDetailsPage.clickSubmitReviewForm();
                }
        );
        logStep("9. Verify success message 'Thank you for your review.'", () -> {
                    assertTrue(productDetailsPage.isReviewSuccessMessageDisplayed("Thank you for your review"));
                }
        );
    }
}
