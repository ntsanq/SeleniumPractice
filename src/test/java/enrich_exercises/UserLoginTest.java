package enrich_exercises;

import enrich_exercises.page_objects.DeleteAccountPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.page_objects.LoginPage;
import enrich_exercises.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;


public class UserLoginTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(UserLoginTest.class);

    @Test
    public void testLoginWithCorrectInfo() {
        driver.get("https://automationexercise.com/");
        List<Map<String, String>> users = TestDataLoader.loadLoginUsers("userLoginData.json");
        Map<String, String> user1 = users.getFirst(); // first user for this test

        String email = user1.get("email");
        String password = user1.get("password");

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);

        // 3. Verify that home page is visible successfully
        assertEquals("Automation Exercise", driver.getTitle());
        homePage.clickLoginButton();

        // 5. Verify 'Login to your account' is visible
        assertTrue(loginPage.hasLoginLabelDisplayed(), "Login label not found!");
        loginPage.submitLoginInfo(email, password);
        assertFalse(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password");

        homePage.clickDeleteButton();
        // 10. Verify that 'ACCOUNT DELETED!' is visible
        assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted.");

        logger.info("Successfully test Logged in with correct info!");
    }


    @Test
    public void testLoginWithIncorrectInfo() {
        driver.get("https://automationexercise.com/");
        String email = "something@gmail.com";
        String password = "somepassword";

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 3. Verify that home page is visible successfully
        assertEquals("Automation Exercise", driver.getTitle());
        homePage.clickLoginButton();

        // 5. Verify 'Login to your account' is visible
        assertTrue(loginPage.hasLoginLabelDisplayed(), "Login label not found!");
        loginPage.submitLoginInfo(email, password);
        // 8. Verify error 'Your email or password is incorrect!' is visible
        assertTrue(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password");

        logger.info("Successfully test Logged in with incorrect info!");
    }

    @Test
    public void testLogoutAfterSuccessLogging() {
        driver.get("https://automationexercise.com/");
        List<Map<String, String>> users = TestDataLoader.loadLoginUsers("userLoginData.json");
        Map<String, String> user1 = users.get(1);

        String email = user1.get("email");
        String password = user1.get("password");

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 3. Verify that home page is visible successfully
        assertEquals("Automation Exercise", driver.getTitle());
        homePage.clickLoginButton();

        // 5. Verify 'Login to your account' is visible
        assertTrue(loginPage.hasLoginLabelDisplayed(), "Login label not found!");
        loginPage.submitLoginInfo(email, password);
        assertFalse(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password on " + email);

        // 8. Verify that 'Logged in as username' is visible
        homePage.isLoggedIn();
        homePage.clickLogoutButton();

        assertEquals("Automation Exercise - Signup / Login", driver.getTitle(), "Failed to verify homepage title");
        logger.info("Successfully test Logged out after success logging!");
    }

}
