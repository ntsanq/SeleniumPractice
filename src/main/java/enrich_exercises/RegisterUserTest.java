package enrich_exercises;

import enrich_exercises.models.User;
import enrich_exercises.page_objects.*;
import enrich_exercises.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import setup.Main;

public class RegisterUserTest extends Main {

    private static final Logger logger = LogManager.getLogger(RegisterUserTest.class);

    public static void main(String[] args) {
        try {
            driver.get("https://automationexercise.com/");
            User user = TestDataLoader.loadSingleUser("userRegisterData.json");

            HomePage homePage = new HomePage(driver);
            LoginPage loginPage = new LoginPage(driver);
            SignUpPage signUpPage = new SignUpPage(driver);
            AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
            DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

            homePage.clickLoginButton();
            loginPage.fillBasicRegisterInfo(user.name, user.email);

            if (loginPage.isEmailError()) {
                user.email = "sang" + System.currentTimeMillis() + "@gmail.com";
                loginPage.fillBasicRegisterInfo(user.name, user.email);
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
        } catch (Exception e) {
            logger.error("Unexpected error during RegisterUserTest execution", e);
        } finally {
            if (driver != null) {
                driver.quit();
                logger.info("Driver closed.");
            }
        }
    }

}
