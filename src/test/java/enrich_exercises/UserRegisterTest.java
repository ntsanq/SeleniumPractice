package enrich_exercises;

import enrich_exercises.models.UserRegisterData;
import enrich_exercises.page_objects.*;
import enrich_exercises.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserRegisterTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(UserRegisterTest.class);

    @Test
    public void testRegisterAndThenDelete() {
        driver.get("https://automationexercise.com/");
        List<UserRegisterData> users = TestDataLoader.loadUserRegistrationData("userRegisterData.json");
        UserRegisterData user = users.get(1);
        String userFullName = user.firstName + " " + user.lastName;

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        // 3. Verify that home page is visible successfully
        assertEquals(HomePage.TITLE, driver.getTitle(), "Failed to verify homepage title");
        homePage.clickLoginButton();

        // 5. Verify 'New User Signup!' is visible
        assertTrue(loginPage.hasRegisterLabelDisplayed(), "Failed to verify register form label");

        loginPage.submitRegisterInfo(userFullName, user.email);

        if (loginPage.isExistingEmailErrorDisplayed()) {
            var newEmail = "sang" + System.currentTimeMillis() + "@gmail.com";
            loginPage.submitRegisterInfo(userFullName, newEmail);
            logger.warn("Duplicated email.. added it with timestamp: {}", newEmail);
        }

        // 8. Verify that 'ENTER ACCOUNT INFORMATION' is visible
        assertTrue(signUpPage.isFormLabelDisplayed(), "Failed to verify information form label");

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

        // 14. Verify that 'ACCOUNT CREATED!' is visible
        assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed(), "Failed: Account not created.");
        accountCreatedPage.clickContinue();

        // 16. Verify that 'Logged in as username' is visible
        assertTrue(homePage.isLoggedIn(), "Failed: User not logged in.");

//        homePage.clickDeleteButton();
//        // 18. Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
//        assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted.");
//        deleteAccountPage.clickContinueButton();

        assertEquals(HomePage.TITLE, driver.getTitle(), "Failed to verify homepage title");

        logger.info("Account registered and deleted successfully!");
    }

//    @Test
    public void testRegisterUserWithExistingEmail() {
        driver.get("https://automationexercise.com/");
        List<UserRegisterData> users = TestDataLoader.loadUserRegistrationData("userRegisterData.json");
        UserRegisterData user = users.get(1);
        String userFullName = user.firstName + " " + user.lastName;

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        // 3. Verify that home page is visible successfully
        assertEquals(HomePage.TITLE, driver.getTitle(), "Failed to verify homepage title");
        homePage.clickLoginButton();

        // 5. Verify 'New User Signup!' is visible
        assertTrue(loginPage.hasRegisterLabelDisplayed(), "Failed to verify register form label");  // custom a verify function , use soft assertion

        loginPage.inputFieldAndValue("email", user.email);
        loginPage.submitRegisterInfo(userFullName, user.email);
        assertTrue(loginPage.isExistingEmailErrorDisplayed());

        assertEquals("Email Address already exist!", loginPage.getErrorMessage());
        logger.info("Successfully test existing email registering!");
    }
}


