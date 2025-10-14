package enrich_exercises;

import enrich_exercises.page_objects.AllProductsPage;
import enrich_exercises.page_objects.CartPage;
import enrich_exercises.page_objects.HomePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartPageTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger();

//    @Test
    @DisplayName("Test Case 11: Verify Subscription in Cart page")
    public void testSubscriptionInCartPage() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);


        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Click 'Cart' button");
        homePage.clickCartPageLink();

        logger.info("5. Scroll down to footer");
        cartPage.scrollToFooterEmailInput();

        logger.info("5. Verify text 'SUBSCRIPTION'");
        assertTrue(cartPage.isSubscriptionLabelDisplayed());

        logger.info("6. Enter email address in input and click arrow button");
        cartPage.typeOnFooterEmailInput("dfsaj@dfjs.com");
        cartPage.clickSubscribeButton();

        logger.info("7. Verify success message 'You have been successfully subscribed!' is visible");
        driver.getPageSource().contains("You have been successfully subscribed!");
    }

    @Test
    @DisplayName("Test Case 12: Add Products in Cart")
    public void testAddProductInCart() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        CartPage cartPage = new CartPage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Click 'Products' button");
        homePage.clickAllProductsLink();

        logger.info("5. Hover over first product and click 'Add to cart'");
        allProductsPage.addFirstProductToCart();

        logger.info("6. Click 'Continue Shopping' button");
        allProductsPage.clickContinueButtonAfterAddingToCart();

        logger.info("7. Hover over second product and click 'Add to cart'");
        allProductsPage.addSecondProductToCart();

        logger.info("8. Click 'View Cart' button");
        allProductsPage.clickViewCartLink();

        logger.info("9. Verify both products are added to Cart");
        assertEquals( 2, cartPage.getProductCount());
        assertTrue(cartPage.verifyProductDetails(0));
        assertTrue(cartPage.verifyProductDetails(1));
    }
}
