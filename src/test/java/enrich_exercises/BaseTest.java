package enrich_exercises;

import enrich_exercises.page_objects.HomePage;
import org.apache.logging.log4j.LogManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.Logger;
import setup.DriverFactory;

import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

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
        logger.info("🧪 Starting Test: {}.{}", testInfo.getTestClass().get().getSimpleName(), testInfo.getDisplayName());
        logger.info("Environment: {}", System.getProperty("env", "QA"));
        logger.info("Browser: {}", System.getProperty("browser", "Chrome"));
        logger.info("Base URL: {}", HomePage.URL);
    }

    @AfterEach
    void logTestEnd() {
    }

    protected void logStep(String stepDescription, Runnable action) {
        long start = System.currentTimeMillis();
        try {
            action.run();
            long duration = System.currentTimeMillis() - start;
            logger.info("✅ Step: {} ({}s)", stepDescription, String.format("%.2f", duration / 1000.0));
        } catch (Exception e) {
            long duration = System.currentTimeMillis() - start;
            logger.error("❌ Step FAILED: {} ({}s)", stepDescription, String.format("%.2f", duration / 1000.0));
            captureScreenshot(stepDescription);
            logger.error("Cause: {}", e.getMessage(), e);
            throw e; // rethrow so the test fails
        }
    }

    protected void captureScreenshot(String stepDescription) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String fileName = stepDescription.replaceAll("[^a-zA-Z0-9]", "_") + "_" + System.currentTimeMillis() + ".png";
            Path destination = Paths.get("screenshots", fileName);
            Files.createDirectories(destination.getParent());
            Files.copy(screenshot.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
            logger.info("📸 Screenshot saved: {}", destination.toAbsolutePath());
        } catch (Exception e) {
            logger.warn("Failed to capture screenshot: {}", e.getMessage());
        }
    }

}