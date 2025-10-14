package enrich_exercises;

import enrich_exercises.models.UserLoginData;
import enrich_exercises.page_objects.DeleteAccountPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.page_objects.LoginPage;
import enrich_exercises.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class UserLoginTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger();

    @Test
    @DisplayName("Test Case 2: Login User with correct email and password")
    public void testLoginWithCorrectInfo() {
        List<UserLoginData> users = TestDataLoader.loadUserLoginData("userLoginData.json");
        UserLoginData user1 = users.getFirst();
        String email = user1.email;
        String password = user1.password;

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        logStep("1. Launch browser and navigate to URL", () -> driver.get(HomePage.URL));

        logStep("2. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle(), "Home page title does not match"));

        logStep("3. Click on 'Signup / Login' button", homePage::clickLoginButton);

        logStep("4. Verify 'Login to your account' is visible", () -> assertTrue(loginPage.isLoginLabelDisplayed(), "Login label not found!"));

        logStep("5. Enter correct email address and password", () -> loginPage.fillNameAndEmailOnLogin(email, password));

        logStep("6. Click 'Login' button", loginPage::clickLoginSubmitButton);

        logStep("7. Verify successful login and no error message", () -> assertFalse(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password"));

        logStep("8. Verify that 'Logged in as username' is visible", homePage::isLoggedIn);

        logStep("9. Click 'Delete Account' button", homePage::clickDeleteButton);

        logStep("10. Verify that 'ACCOUNT DELETED!' is visible", () -> assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted."));
    }

    @Test
    @DisplayName("Test Case 3: Login User with incorrect email and password")
    public void testLoginWithIncorrectInfo() {
        String email = "something@gmail.com";
        String password = "somepassword";

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        logStep("1. Launch browser and navigate to URL", () -> driver.get(HomePage.URL));

        logStep("2. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("3. Click on 'Signup / Login' button", homePage::clickLoginButton);

        logStep("4. Verify 'Login to your account' is visible", () -> assertTrue(loginPage.isLoginLabelDisplayed(), "Login label not found!"));

        logStep("5. Enter incorrect email address and password", () -> loginPage.fillNameAndEmailOnLogin(email, password));

        logStep("6. Click 'Login' button", loginPage::clickLoginSubmitButton);

        logStep("7. Verify error 'Your email or password is incorrect!' is visible", () -> assertTrue(loginPage.isLoginErrorDisplayed(), "Expected login error message not visible"));

        logger.info("✅ Successfully verified login with incorrect info.");
    }

    @Test
    @Order(0)
    @DisplayName("Test Case 4: Logout User")
    public void testLogoutAfterSuccessLogging() {
        List<UserLoginData> users = TestDataLoader.loadUserLoginData("userLoginData.json");
        UserLoginData user = users.get(1);
        String email = user.email;
        String password = user.password;

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        logStep("1. Launch browser and navigate to URL", () -> driver.get(HomePage.URL));

        logStep("2. Verify that home page is visible successfully", () -> assertEquals(HomePage.TITLE, driver.getTitle()));

        logStep("3. Click on 'Signup / Login' button", homePage::clickLoginButton);

        logStep("4. Verify 'Login to your account' is visible", () -> assertTrue(loginPage.isLoginLabelDisplayed(), "Login label not found!"));

        logStep("5. Enter correct email address and password", () -> loginPage.fillNameAndEmailOnLogin(email, password));

        logStep("6. Click 'Login' button", loginPage::clickLoginSubmitButton);

        logStep("7. Verify successful login and no error message", () -> assertFalse(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password for " + email));

        logStep("8. Verify that 'Logged in as username' is visible", homePage::isLoggedIn);

        logStep("9. Click 'Logout' button", homePage::clickLogoutButton);

        logStep("10. Verify that user is navigated to login page", () -> assertEquals(LoginPage.TITLE, driver.getTitle(), "Failed to verify login page title after logout"));
    }

}
