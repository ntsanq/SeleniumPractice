package enrich_exercises;

import enrich_exercises.models.User;
import enrich_exercises.page_objects.*;
import enrich_exercises.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

public class UserRegisterTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(UserRegisterTest.class);

    @Test
    public void registerAndThenDelete() {
        driver.get("https://automationexercise.com/");
        User user = TestDataLoader.loadSingleUser("userRegisterData.json");

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        homePage.clickLoginButton();
        loginPage.fillBasicRegisterInfo(user.name, user.email);
        logger.info("Fill basic info on Login/Register page!");

        if (loginPage.isEmailError()) {
            user.email = "sang" + System.currentTimeMillis() + "@gmail.com";
            loginPage.fillBasicRegisterInfo(user.name, user.email);
            logger.warn("Duplicated email.. added it with timestamp!");
        }

        signUpPage.submitOnlyRequiredAccountInfo(
                user.password,
                user.firstName,
                user.lastName,
                user.address,
                user.country,
                user.city,
                user.state,
                user.zipCode,
                user.phoneNumber
        );

        if (!accountCreatedPage.isSuccessfullyCreated()) {
            logger.error("Failed: Account not created.");
            return;
        }
        accountCreatedPage.clickContinue();

        if (!homePage.isLoggedIn()) {
            logger.error("Failed: User not logged in.");
            return;
        }
        homePage.clickDeleteButton();

        if (!deleteAccountPage.isSuccessfullyDeleted()) {
            logger.error("Failed: Account not deleted.");
            return;
        }
        deleteAccountPage.clickContinueButton();
        logger.info("Account created and deleted successfully!");
    }
}


