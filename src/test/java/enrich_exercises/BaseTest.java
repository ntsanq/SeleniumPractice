package enrich_exercises;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;
import setup.DriverFactory;

public class BaseTest {
    protected static WebDriver driver;

    @BeforeAll
    public static void setUp() {
        driver = DriverFactory.getDriver();
    }

    @AfterAll
    public static void tearDown() {
        DriverFactory.quitDriver();
    }
}