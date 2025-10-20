package enrich_exercises;

import enrich_exercises.models.PaymentData;
import enrich_exercises.models.UserRegisterData;
import enrich_exercises.page_objects.*;
import enrich_exercises.utils.ApiHelper;
import enrich_exercises.utils.TestDataLoader;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PlaceOrderTest extends BaseTest {

    List<PaymentData> paymentsData = TestDataLoader.loadPaymentData("paymentData.json");
    PaymentData validPaymentInfo = paymentsData.getFirst();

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

        logStep("14. Verify Address Details and Review Your Order", () -> assertTrue(checkoutPage.isHeadingDisplayed("Review Your Order")));

        logStep("15. Enter description in comment text area and click 'Place Order'", () -> {
            assertTrue(checkoutPage.isHeadingDisplayed("Address Details"));
            assertTrue(checkoutPage.isHeadingDisplayed("Review Your Order"));
            checkoutPage.typeOnCommentTextArea("comment");
            checkoutPage.clickPlaceOrderLink();
        });
    }

    @Test
    @DisplayName("Test Case 15: Place Order: Register before Checkout")
    public void testRegisterBeforeCheckingOut() {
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
        PaymentPage paymentPage = new PaymentPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Failed to verify homepage title"));


        logStep("4. Click 'Register / Login' button", homePage::clickLoginButton);


        logStep("5. Fill all details in Signup and create account", () -> {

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


        logStep("6. Verify 'ACCOUNT CREATED!' and click 'Continue' button", () -> {
            assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed(), "Failed: Account not created.");
            accountCreatedPage.clickContinue();
        });

        logStep("7. Verify ' Logged in as username' at top", () -> assertTrue(homePage.isLoggedIn(), "Failed: User not logged in."));

        logStep("8. Add products to cart", () -> {
            allProductsPage.addFirstProductToCart();
            allProductsPage.clickContinueButtonAfterAddingToCart();
        });

        logStep("9. Click 'Cart' button", homePage::clickCartPageLink);

        logStep("10. Verify that cart page is displayed", () -> assertEquals(CartPage.TITLE, driver.getTitle()));

        logStep("11. Click Proceed To Checkout", cartPage::clickProceedToCheckoutLink);

        logStep("12. Verify Address Details and Review Your Order", () -> assertTrue(checkoutPage.isHeadingDisplayed("Review Your Order")));

        logStep("13. Enter description in comment text area and click 'Place Order'", () -> {
            assertTrue(checkoutPage.isHeadingDisplayed("Address Details"));
            assertTrue(checkoutPage.isHeadingDisplayed("Review Your Order"));
            checkoutPage.typeOnCommentTextArea("example comment");
            checkoutPage.clickPlaceOrderLink();
        });


        logStep("14. Enter payment details: Name on Card, Card Number, CVC, Expiration date", () -> paymentPage.fillPaymentInformation(validPaymentInfo));

        logStep("15. Click 'Pay and Confirm Order' button", paymentPage::submitPaymentInformation);

//        logStep("16. Verify success message 'Your order has been placed successfully!'", () -> // Todo: find a way to slow down the network or delay redirecting
//                assertEquals("Your order has been placed successfully!", paymentPage.getSuccessMessageText()));

        logStep("17. Click 'Delete Account' button", homePage::clickDeleteButton); // Todo: split nav bar inside HomePage to another file, like component structure

        logStep("18. Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted."));
    }


    @Test
    @DisplayName("Test Case 16: Place Order: Login before Checkout")
    public void testLoginBeforeCheckingOut() {

        var account = ApiHelper.generateTestUserAccount();

        // Todo: create an register util, can be overwrite the file, but not really necessary
        logStep("1. Launch browser", () -> { // Todo: these lines for first check the homepage need to create to be a util or something
        });

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        PaymentPage paymentPage = new PaymentPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        logStep("3. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Failed to verify homepage title"));

        logStep("4. Click 'Signup / Login' button", homePage::clickLoginButton);

        logStep("5. Fill email, password and click 'Login' button", () -> {
            loginPage.fillNameAndEmailOnLogin(account.get("email"), account.get("password"));
            loginPage.clickLoginSubmitButton();
        });

        logStep("6. Verify 'Logged in as username' at top", () -> {
            assertTrue(homePage.isLoggedIn());
        });

        logStep("7. Add products to cart", allProductsPage::addFirstProductToCart);
        logStep("8. Click 'Cart' button", homePage::clickCartPageLink);
        logStep("9. Verify that cart page is displayed", () -> assertEquals(CartPage.TITLE, driver.getTitle()));
        logStep("10. Click Proceed To Checkout", cartPage::clickProceedToCheckoutLink);
        logStep("11. Verify Address Details and Review Your Order", () -> {
            checkoutPage.isHeadingDisplayed("Address Details");
            checkoutPage.isHeadingDisplayed("Review Your Order");
        });
        logStep("12. Enter description in comment text area and click 'Place Order'", () -> {
            checkoutPage.typeOnCommentTextArea("example comment");
            checkoutPage.clickPlaceOrderLink();
        });
        logStep("13. Enter payment details: Name on Card, Card Number, CVC, Expiration date", () -> {
            paymentPage.fillPaymentInformation(validPaymentInfo);
        });

        logStep("14. Click 'Pay and Confirm Order' button", paymentPage::submitPaymentInformation);
        logStep("16. Click 'Delete Account' button", homePage::clickDeleteButton);
        logStep("17. Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted."));
    }
}
