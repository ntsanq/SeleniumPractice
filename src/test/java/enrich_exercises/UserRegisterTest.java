package enrich_exercises;

import enrich_exercises.models.UserRegisterData;
import enrich_exercises.page_objects.*;
import enrich_exercises.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserRegisterTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(UserRegisterTest.class);

    private void handleExistingEmail(LoginPage loginPage, String fullName) {
        var newEmail = "sang" + System.currentTimeMillis() + "@gmail.com";
        loginPage.fillNameAndEmailOnRegistration(fullName, newEmail);
        loginPage.clickRegistrationSubmitButton();
        logger.warn("Duplicated email.. added it with timestamp: {}", newEmail);
    }

    @Test
    @DisplayName("Test Case 1: Register User")
    public void testRegisterAndThenDelete() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);
        List<UserRegisterData> users = TestDataLoader.loadUserRegistrationData("userRegisterData.json");
        UserRegisterData user = users.get(1);
        String userFullName = user.firstName + " " + user.lastName;

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle(), "Failed to verify homepage title");

        logger.info("4. Click on 'Signup / Login' button");
        homePage.clickLoginButton();

        logger.info("5. Verify 'New User Signup!' is visible");
        assertTrue(loginPage.isRegisterLabelDisplayed(), "Failed to verify register form label");

        logger.info("6. Enter name and email address");
        loginPage.fillNameAndEmailOnRegistration(userFullName, user.email);
        logger.info("7. Click 'Signup' button");
        loginPage.clickRegistrationSubmitButton();

        // handle existing email
        if (loginPage.isExistingEmailErrorDisplayed()) {
            handleExistingEmail(loginPage, userFullName);
        }

        logger.info("8. Verify that 'ENTER ACCOUNT INFORMATION' is visible");
        assertTrue(signUpPage.isFormLabelDisplayed(), "Failed to verify information form label");

        logger.info("9-13 Fill details: Title, Name, Email, Password, Date of birth"); //get from UserRegisterData.json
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

        logger.info("14. Verify that 'ACCOUNT CREATED!' is visible");
        assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed(), "Failed: Account not created.");

        logger.info("15. Click 'Continue' button");
        accountCreatedPage.clickContinue();

        logger.info("16. Verify that 'Logged in as username' is visible");
        assertTrue(homePage.isLoggedIn(), "Failed: User not logged in.");

        logger.info("17. Click 'Delete Account' button");
        homePage.clickDeleteButton();
        assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted.");

        logger.info("18. Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button");
        deleteAccountPage.clickContinueButton();
    }

    @Test
    @DisplayName("Test Case 5: Register User with existing email")
    public void testRegisterUserWithExistingEmail() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);
        List<UserRegisterData> users = TestDataLoader.loadUserRegistrationData("userRegisterData.json");
        UserRegisterData user = users.get(1);
        String userFullName = user.firstName + " " + user.lastName;

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle(), "Failed to verify homepage title");

        logger.info("4. Click on 'Signup / Login' button");
        homePage.clickLoginButton();

        logger.info("5. Verify 'New User Signup!' is visible");
        assertTrue(loginPage.isRegisterLabelDisplayed(), "Failed to verify register form label");

        logger.info("6. Enter name and already registered email address");
        loginPage.fillNameAndEmailOnRegistration(userFullName, user.email);

        logger.info("7. Click 'Signup' button");
        loginPage.clickRegistrationSubmitButton();

        logger.info("8. Verify error 'Email Address already exist!' is visible");
        assertTrue(loginPage.isExistingEmailErrorDisplayed());


        assertEquals("Email Address already exist!", loginPage.getRegisterErrorMessage());
    }
}


