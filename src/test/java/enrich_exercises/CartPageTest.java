package enrich_exercises;

import enrich_exercises.page_objects.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class CartPageTest extends BaseTest {

    @Test
    @DisplayName("Test Case 11: Verify Subscription in Cart page")
    public void testSubscriptionInCartPage() {
        logStep("1. Launch browser", () -> {
        });

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("4. Click 'Cart' button", homePage::clickCartPageLink);

        logStep("5. Scroll down to footer", cartPage::scrollToFooterEmailInput);

        logStep("6. Verify text 'SUBSCRIPTION'", () -> assertTrue(cartPage.isSubscriptionLabelDisplayed()));

        logStep("7. Enter email address in input and click arrow button", () -> {
            cartPage.typeOnFooterEmailInput("dfsaj@dfjs.com");
            cartPage.clickSubscribeButton();
        });

        logStep("8. Verify success message 'You have been successfully subscribed!' is visible", () -> assertTrue(driver.getPageSource().contains("You have been successfully subscribed!")));
    }


    @Test
    @DisplayName("Test Case 12: Add Products in Cart")
    public void testAddProductInCart() {
        logStep("1. Launch browser", () -> {
        });

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        CartPage cartPage = new CartPage(driver);

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("4. Click 'Products' button", homePage::clickAllProductsLink);

        logStep("5. Hover over first product and click 'Add to cart'", allProductsPage::addFirstProductToCart);

        logStep("6. Click 'Continue Shopping' button", allProductsPage::clickContinueButtonAfterAddingToCart);

        logStep("7. Hover over second product and click 'Add to cart'", allProductsPage::addSecondProductToCart);

        logStep("8. Click 'View Cart' button", allProductsPage::clickViewCartLink);

        logStep("9. Verify both products are added to Cart", () -> {
            assertEquals(2, cartPage.getProductCount());
            assertTrue(cartPage.verifyProductDetails(0));
            assertTrue(cartPage.verifyProductDetails(1));
        });
    }

    @Test
    @DisplayName("Test Case 13: Verify Product quantity in Cart")
    public void testProductQuantityInCart() {
        logStep("1. Launch browser", () -> {
        });

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CartPage cartPage = new CartPage(driver);

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("4. Click 'View Product' for any product on home page", homePage::clickOnAnyViewProductLink);

        logStep("5. Verify product detail is opened", () -> assertEquals(ProductDetailsPage.TITLE, driver.getTitle()));


        final String productId = productDetailsPage.getHiddenProductId();
        final String expectedQuantity = "4";
        logStep("6. Increase quantity to 4", () -> {
            productDetailsPage.setQuantity("4");
            productDetailsPage.getHiddenProductId();
        });

        logStep("7. Click 'Add to cart' button", productDetailsPage::clickAddToCart);

        logStep("8. Click 'View Cart' button", allProductsPage::clickViewCartLink);

        logStep("9. Verify that product is displayed in cart page with exact quantity", () -> {
            assertTrue(cartPage.isProductDisplayed(productId),
                    "Expected product ID not found in cart: " + productId);
            assertEquals(expectedQuantity, cartPage.getProductQuantity(productId),
                    "Incorrect quantity in cart for product ID: " + productId);
        });
    }

    @Test
    @DisplayName("Test Case 17: Remove Products From Cart")
    public void testRemoveProductsFromCart() {
        logStep("1. Launch browser", () -> {
        });

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("4. Add products to cart", allProductsPage::addFirstProductToCart);

        logStep("5. Click 'Cart' button", homePage::clickCartPageLink);

        logStep("6. Verify that cart page is displayed", () -> assertEquals(CartPage.TITLE, driver.getTitle()));

        logStep("7. Click 'X' button corresponding to particular product", () -> {
            cartPage.clickRemovingTheProductById("product-1");
        });

        logStep("8. Verify that product is removed from the cart", () -> {
            try {
                Thread.sleep(500);
                assertTrue(driver.findElements(By.id("product-1")).isEmpty());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
