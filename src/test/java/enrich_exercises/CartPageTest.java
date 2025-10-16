package enrich_exercises;

import enrich_exercises.models.UserRegisterData;
import enrich_exercises.page_objects.*;
import enrich_exercises.utils.TestDataLoader;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartPageTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(CartPageTest.class);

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
    @DisplayName("Test Case 14: Place Order: Register while Checkout")
    public void testRegisterWhileCheckingOut() {
        logStep("1. Launch browser", () -> {
        });

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        List<UserRegisterData> users = TestDataLoader.loadUserRegistrationData("userRegisterData.json");
        UserRegisterData user = users.get(1);
        String userFullName = user.firstName + " " + user.lastName;

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CartPage cartPage = new CartPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Failed to verify homepage title"));

        logStep("4. Add products to cart", () -> {
            allProductsPage.addFirstProductToCart();
            allProductsPage.clickContinueButtonAfterAddingToCart();
        });

        logStep("5. Click 'Cart' button", homePage::clickCartPageLink);

        logStep("6. Verify that cart page is displayed", () -> assertEquals(CartPage.TITLE, driver.getTitle()));

        logStep("7. Click Proceed To Checkout", cartPage::clickProceedToCheckoutLink);

        logStep("8. Click 'Register / Login' button", homePage::clickLoginButton);

        logStep("9. Fill all details in Signup and create account", () -> {

            // fill registration form
            loginPage.fillNameAndEmailOnRegistration(userFullName, user.email);
            loginPage.clickRegistrationSubmitButton();
            if (loginPage.isExistingEmailErrorDisplayed()) {
                UserRegisterTest.handleExistingEmail(loginPage, userFullName);
            }

            signUpPage.submitAllAccountInfo(
                    user.title,
                    user.password,
                    user.firstName,
                    user.lastName,
                    user.company,
                    user.address1,
                    user.address2,
                    user.country,
                    user.state,
                    user.city,
                    user.zipCode,
                    user.phoneNumber,
                    user.day,
                    user.month,
                    user.year,
                    user.subscribeNewsletter,
                    user.receiveOffers
            );
        });
        logStep("10. Verify 'ACCOUNT CREATED!' and click 'Continue' button", () -> {
            assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed(), "Failed: Account not created.");
            accountCreatedPage.clickContinue();
        });

        logStep("11. Verify ' Logged in as username' at top", () -> assertTrue(homePage.isLoggedIn(), "Failed: User not logged in."));

        logStep("12.Click 'Cart' button", homePage::clickCartPageLink);

        logStep("13. Click 'Proceed To Checkout' button", cartPage::clickProceedToCheckoutLink);

        logStep("14. Verify Address Details and Review Your Order", () -> assertTrue(checkoutPage.isHeadingDisplay("Review Your Order")));

        logStep("15. Enter description in comment text area and click 'Place Order'", () -> {
            assertTrue(checkoutPage.isHeadingDisplay("Address Details"));
            assertTrue(checkoutPage.isHeadingDisplay("Review Your Order"));
            checkoutPage.typeOnCommentTextArea("comment");
            checkoutPage.clickPlaceOrderLink();
        });
    }
}
