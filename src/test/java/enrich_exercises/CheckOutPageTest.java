package enrich_exercises;

import enrich_exercises.models.PaymentData;
import enrich_exercises.models.UserRegisterData;
import enrich_exercises.page_objects.*;
import enrich_exercises.utils.TestDataLoader;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckOutPageTest extends BaseTest {
    @Test
    @DisplayName("Test Case 23: Verify address details in checkout page")
    public void testVerifyAddressDetailsInCheckoutPage() {

        logStep("1. Launch browser", () -> {
        });

        logStep("2. Navigate to url",
                () -> driver.get(HomePage.URL));

        // Load user data
        List<UserRegisterData> users = TestDataLoader.loadUserRegistrationData("userRegisterData.json");
        UserRegisterData user = users.getFirst(); // pick first user
        String userFullName = user.firstName + " " + user.lastName;

        // Page objects
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        logStep("3. Verify that home page is visible successfully",
                () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("4. Click 'Signup / Login' button", homePage::clickLoginButton);

        logStep("5. Fill all details in Signup and create account", () -> {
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
            assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed());
            accountCreatedPage.clickContinue();
        });

        logStep("7. Verify 'Logged in as username' at top",
                () -> assertTrue(homePage.isLoggedIn(), "User not logged in!"));

        logStep("8. Add products to cart", () -> {
            homePage.clickAllProductsLink();
            allProductsPage.addFirstProductToCart();
            allProductsPage.clickContinueButtonAfterAddingToCart();
        });

        logStep("9. Click 'Cart' button", homePage::clickCartPageLink);

        logStep("10. Verify that cart page is displayed",
                () -> assertEquals(CartPage.TITLE, driver.getTitle()));

        logStep("11. Click 'Proceed To Checkout'",
                cartPage::clickProceedToCheckoutLink);

        logStep("12. Verify that the delivery address is same address filled at the time registration of account",
                () -> assertTrue(checkoutPage.isDeliveryAddressMatching(user),
                        "Delivery address mismatch!"));

        logStep("13. Verify that the billing address is same address filled at the time registration of account",
                () -> assertTrue(checkoutPage.isBillingAddressMatching(user),
                        "Billing address mismatch!"));

        logStep("14. Click 'Delete Account' button", homePage::clickDeleteButton);

        logStep("15. Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> {
            assertTrue(deleteAccountPage.isSuccessMessageDisplayed());
            deleteAccountPage.clickContinueButton();
        });
    }

    @Test
    @DisplayName("Test Case 24: Download Invoice after purchase order")
    public void testDownloadInvoiceAfterPurchaseOrder() throws Exception {
        // --- Setup test data ---
        List<UserRegisterData> users = TestDataLoader.loadUserRegistrationData("userRegisterData.json");
        UserRegisterData user = users.getFirst();
        String userFullName = user.firstName + " " + user.lastName;

        // --- Instantiate page objects ---
        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        PaymentPage paymentPage = new PaymentPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        // --- Steps ---
        logStep("1. Launch browser", () -> {
        });

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        logStep("3. Verify that home page is visible successfully",
                () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("4. Add products to cart", allProductsPage::addFirstProductToCart);

        logStep("5. Click 'Cart' button", homePage::clickViewCartLinkFromPopup);

        logStep("6. Verify that cart page is displayed",
                () -> {
                    assertEquals(CartPage.TITLE, driver.getTitle());
                    assertTrue(cartPage.getProductsCount() > 0, "No product in the cart page");
                });

        logStep("7. Click 'Proceed To Checkout'", cartPage::clickProceedToCheckoutLink);

        logStep("8. Click 'Register / Login' button", homePage::clickLoginButton);

        logStep("9. Fill all details in Signup and create account", () -> {
            loginPage.fillNameAndEmailOnRegistration(userFullName, user.email);
            loginPage.clickRegistrationSubmitButton();

            if (loginPage.isExistingEmailErrorDisplayed()) {
                UserRegisterTest.handleExistingEmail(loginPage, userFullName);
            }

            signUpPage.submitAllAccountInfo(
                    user.title, user.password, user.firstName, user.lastName, user.company,
                    user.address1, user.address2, user.country, user.state,
                    user.city, user.zipCode, user.phoneNumber, user.day, user.month,
                    user.year, user.subscribeNewsletter, user.receiveOffers
            );
        });

        logStep("10. Verify 'ACCOUNT CREATED!' and click 'Continue' button", () -> {
            assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed(),
                    "Failed: Account not created.");
            accountCreatedPage.clickContinue();
        });

        logStep("11. Verify 'Logged in as username' at top", () ->
                assertTrue(homePage.isLoggedIn(), "Failed: User not logged in."));

        logStep("12. Click 'Cart' button", homePage::clickCartPageLink);

        logStep("13. Click 'Proceed To Checkout' button", cartPage::clickProceedToCheckoutLink);

        logStep("14. Verify Address Details and Review Your Order", () -> {
            assertTrue(checkoutPage.isHeadingDisplayed("Address Details"), "Address section missing!");
            assertTrue(checkoutPage.isHeadingDisplayed("Review Your Order"), "Order review section missing!");
        });

        logStep("15. Enter description in comment text area and click 'Place Order'",
                () -> {
                    checkoutPage.typeOnCommentTextArea("Please deliver ASAP.");
                    checkoutPage.clickPlaceOrderLink();
                });

        List<PaymentData> paymentsData = TestDataLoader.loadPaymentData("paymentData.json");
        PaymentData validPaymentInfo = paymentsData.getFirst();
        logStep("16. Enter payment details and submit", () -> paymentPage.fillPaymentInformation(validPaymentInfo));

        logStep("17. Click 'Pay and Confirm Order' button", paymentPage::submitPaymentInformation);

//        logStep("18. Verify success message 'Your order has been placed successfully!'", () -> {
//            // Wait up to 3s for transient message before redirect
//            assertEquals("Congratulations! Your order has been confirmed!",
//                    paymentPage.getSuccessMessageText());
//        });

        logStep("19. Click 'Download Invoice' button and verify invoice is downloaded successfully", () -> {
            Path invoicePath = paymentPage.downloadInvoice();
            assertTrue(Files.exists(invoicePath), "Invoice not downloaded!");
            try {
                assertTrue(Files.size(invoicePath) > 0, "Invoice file is empty!");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        logStep("20. Click 'Continue' button", paymentPage::clickContinue);

        logStep("21. Click 'Delete Account' button", homePage::clickDeleteButton);

        logStep("22. Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> {
            assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted.");
            deleteAccountPage.clickContinueButton();
        });
    }

}
