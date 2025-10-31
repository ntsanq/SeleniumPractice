package enrich_exercises.page_objects;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    private static final Logger logger = LogManager.getLogger(BasePage.class);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        int defaultTimeout = 10;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(defaultTimeout));
    }

    /* =========================
       WAIT HELPERS
       ========================= */
    protected WebElement waitUntilVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitUntilClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected List<WebElement> waitUntilAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected WebElement waitUtilPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected boolean waitToCheckIfElementRemoved(By locator) {
        return wait.until(d -> d.findElements(locator).isEmpty());
    }

    protected void waitUntilFileExists(Path filePath, int timeoutSeconds) {
        long endTime = System.currentTimeMillis() + timeoutSeconds * 1000L;
        while (System.currentTimeMillis() < endTime) {
            if (Files.exists(filePath) && Files.isReadable(filePath)) {
                return;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException ignored) {}
        }
        throw new RuntimeException("❌ File not found after waiting " + timeoutSeconds + "s: " + filePath);
    }

    /* =========================
       CLICK METHODS
       ========================= */
    protected void click(By locator) {
        WebElement element = waitUntilVisible(locator);
        click(element);
    }

    protected void click(WebElement element) {
        try {
            scrollIntoView(element);
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (ElementClickInterceptedException | TimeoutException e) {
            jsClick(element);
        } catch (Exception e) {
            logger.error("❌ Click failed: {}", e.getMessage());
            throw e;
        }
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", element);
    }


    /* =========================
       TYPE METHODS
       ========================= */
    protected void type(By locator, String text) {
        WebElement element = waitUntilVisible(locator);
        type(element, text);
    }

    protected void type(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }

    /* =========================
       HOVER METHODS
       ========================= */
    protected void hover(By locator) {
        WebElement element = waitUntilVisible(locator);
        hover(element);
    }

    protected void hover(WebElement element) {
        scrollIntoView(element);
        Actions actions = new Actions(driver);
        actions.moveToElement(element)
                .pause(Duration.ofMillis(300))
                .perform();
    }

    /* =========================
       SCROLL & DISPLAY HELPERS
       ========================= */
    protected void scrollIntoView(WebElement element) {
        try {
            new Actions(driver)
                    .moveToElement(element)
                    .pause(Duration.ofMillis(200))
                    .perform();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        }
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitUntilVisible(locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    /* =========================
       ALERT HANDLERS
       ========================= */
    protected boolean isAlertPresent() {
        try {
            wait.withTimeout(Duration.ofSeconds(3))
                    .until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected String getAlertText() {
        try {
            Alert alert = driver.switchTo().alert();
            return alert.getText();
        } catch (NoAlertPresentException e) {
            return null;
        }
    }

    protected void acceptAlert() {
        try {
            driver.switchTo().alert().accept();
        } catch (NoAlertPresentException ignored) {
        }
    }

    protected void dismissAlert() {
        try {
            driver.switchTo().alert().dismiss();
        } catch (NoAlertPresentException ignored) {
        }
    }

    protected void sendKeysToAlert(String text) {
        try {
            driver.switchTo().alert().sendKeys(text);
        } catch (NoAlertPresentException ignored) {
        }
    }

    /* =========================
       UTILITY: HIDE ADS
       ========================= */
    protected void hideAds() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelectorAll('iframe, ins, .adsbygoogle').forEach(e => e.style.display='none');"
            );
        } catch (Exception e) {
            logger.warn("⚠️ Failed to hide ads: {}", e.getMessage());
        }
    }
}
