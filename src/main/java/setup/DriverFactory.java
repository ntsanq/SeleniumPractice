package setup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            var options = new ChromeOptions();
//            --no-sandbox — To skip this isolation.
//            --headless — Runs Chrome in headless mode (no GUI).
//            --disable-gpu — Disables GPU hardware acceleration (often used with headless).
//            --window-size=1920,1080 — Sets the browser window size.
//            --disable-dev-shm-usage — Avoids shared memory issues in Docker.
//            --remote-debugging-port=9222 — Enables remote debugging.
//            --disable-extensions — Disables all Chrome extensions.
//            --start-maximized — Opens Chrome in maximized mode.
//            --incognito — Launches Chrome in incognito mode.
//            --disable-popup-blocking — Allows popups.
//            --disable-infobars — Removes "Chrome is being controlled by automated test software" message.
            options.addArguments("--no-sandbox");
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("autofill.profile_enabled", false);
            options.setExperimentalOption("prefs", prefs);

            driver = new ChromeDriver(options);
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

}
