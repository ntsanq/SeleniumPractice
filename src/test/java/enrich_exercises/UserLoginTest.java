package enrich_exercises;

import enrich_exercises.page_objects.DeleteAccountPage;
import enrich_exercises.page_objects.HomePage;
import enrich_exercises.page_objects.LoginPage;
import enrich_exercises.utils.TestDataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;


public class UserLoginTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(UserLoginTest.class);

    @Test
    public void loginWithCorrectInfo() {
        driver.get("https://automationexercise.com/");
        Map<String, String> loginData = TestDataLoader.loadLoginData("userLoginData.json");
        String email = loginData.get("email");
        String password = loginData.get("password");

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver);


//        3. Verify that home page is visible successfully
        assertEquals("Automation Exercise", driver.getTitle());
        homePage.clickLoginButton();

//        5. Verify 'Login to your account' is visible
        assertTrue(loginPage.hasLoginLabelDisplayed(), "Login label not found!");
        loginPage.submitLoginInfo(email, password);
        assertFalse(loginPage.isLoginErrorDisplayed(), "Login failed — wrong email or password");

        homePage.clickDeleteButton();

//        10. Verify that 'ACCOUNT DELETED!' is visible
        assertTrue(deleteAccountPage.isSuccessMessageDisplayed(), "Failed: Account not deleted.");

        logger.info("Logged in with correct info!");
    }
}
