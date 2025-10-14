package enrich_exercises;

import org.apache.logging.log4j.LogManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.Logger;
import setup.DriverFactory;

import java.lang.reflect.Method;

public class BaseTest {
    protected static WebDriver driver;
    private static final Logger logger = LogManager.getLogger();

    @BeforeAll
    public static void setUp() {
        driver = DriverFactory.getDriver();
    }

    @AfterAll
    public static void tearDown() {
        DriverFactory.quitDriver();
    }

    @BeforeEach
    void logTestStart(TestInfo testInfo) {
        driver.manage().deleteAllCookies();
        String className = this.getClass().getSimpleName();
        String methodName = testInfo.getTestMethod()
                .map(Method::getName)
                .orElse("UnknownMethod");
        logger.info("===== Starting Test: {}.{} =====", className, methodName);
    }

    @AfterEach
    void logTestEnd(TestInfo testInfo) {
        String className = this.getClass().getSimpleName();
        String methodName = testInfo.getTestMethod()
                .map(Method::getName)
                .orElse("UnknownMethod");

        logger.info("===== Completed Test: {}.{} =====\n", className, methodName);
    }

    protected void logStep(String stepDescription, Runnable action) {
        try {
            action.run();
            logger.info(stepDescription + " ✅");
        } catch (AssertionError | Exception e) {
            logger.error(stepDescription+ " ❌");
            throw e;
        }
    }
}