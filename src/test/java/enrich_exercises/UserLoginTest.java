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
    private static final Logger logger = LogManager.getLogger(UserLoginTest.class);

    @Test
    @DisplayName("Test Case 2: Login User with correct email and password")
    public void testLoginWithCorrectInfo() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);
        List<UserLoginData> users = TestDataLoader.loadUserLoginData("userLoginData.json");
        UserLoginData user1 = users.getFirst(); // first user for this test

        String email = user1.email;
        String password = user1.password;

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);


        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Click on 'Signup / Login' button");
        homePage.clickLoginButton();

        logger.info("5. Verify 'Login to your account' is visible");
        assertTrue(loginPage.isLoginLabelDisplayed(), "Login label not found!");

        logger.info("6. Enter correct email address and password");
        loginPage.fillNameAndEmailOnLogin(email, password);

        logger.info("7. Click 'login' button");
        loginPage.clickLoginSubmitButton();
        assertFalse(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password");

        logger.info("8. Verify that 'Logged in as username' is visible");
        homePage.isLoggedIn();

        logger.info("9. Click 'Delete Account' button");
        homePage.clickDeleteButton();

        logger.info("10. Verify that 'ACCOUNT DELETED!' is visible");
        assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted.");
    }


    @Test
    @DisplayName("Test Case 3: Login User with incorrect email and password")
    public void testLoginWithIncorrectInfo() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);
        String email = "something@gmail.com";
        String password = "somepassword";

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Click on 'Signup / Login' button");
        homePage.clickLoginButton();

        logger.info("5. Verify 'Login to your account' is visible");
        assertTrue(loginPage.isLoginLabelDisplayed(), "Login label not found!");

        logger.info("6. Enter correct email address and password");
        loginPage.fillNameAndEmailOnLogin(email, password);

        logger.info("7. Click 'login' button");
        loginPage.clickLoginSubmitButton();

        logger.info("8. Verify error 'Your email or password is incorrect!' is visible");
        assertTrue(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password");

        logger.info("Successfully test Logged in with incorrect info!");
    }

    @Test
    @Order(0)
    @DisplayName("Test Case 4: Logout User")
    public void testLogoutAfterSuccessLogging() {
        logger.info("1. Launch browser");
        logger.info("2. Navigate to url");
        driver.get(HomePage.URL);
        List<UserLoginData> users = TestDataLoader.loadUserLoginData("userLoginData.json");
        UserLoginData user1 = users.get(1);

        String email = user1.email;
        String password = user1.password;

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        logger.info("3. Verify that home page is visible successfully");
        assertEquals(HomePage.TITLE, driver.getTitle());

        logger.info("4. Click on 'Signup / Login' button");
        homePage.clickLoginButton();

        logger.info("5. Verify 'Login to your account' is visible");
        assertTrue(loginPage.isLoginLabelDisplayed(), "Login label not found!");

        logger.info("6. Enter correct email address and password");
        loginPage.fillNameAndEmailOnLogin(email, password);

        logger.info("7. Click 'login' button");
        loginPage.clickLoginSubmitButton();
        assertFalse(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password on " + email);

        logger.info("8. Verify that 'Logged in as username' is visible");
        homePage.isLoggedIn();

        logger.info("9. Click 'Logout' button");
        homePage.clickLogoutButton();

        logger.info("10. Verify that user is navigated to login page");
        assertEquals(LoginPage.TITLE, driver.getTitle(), "Failed to verify homepage title");
    }

}
