package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LeftSideBar extends BasePage {

    private static final String CATEGORY_ITEM_XPATH = "//div[@id='%s']//a[contains(text(),'%s')]";
    private static final String CATEGORY_XPATH = "//div[@class='left-sidebar']//a[@href='#%s']";
    private final By wholeSideBar = By.xpath("//div[@class='left-sidebar']");

    public LeftSideBar(WebDriver driver) {
        super(driver);
    }

    public boolean isSideBarDisplayed() {
        return isDisplayed(wholeSideBar);
    }

    public void clickOnCategory(String categoryName) {
        WebElement item = waitUntilClickable(By.xpath(String.format(String.format(CATEGORY_XPATH, categoryName))));
        click(item);
    }

    public void clickOnCategoryItem(String category, String item) {
        WebElement element = waitUntilClickable(By.xpath(String.format(String.format(CATEGORY_ITEM_XPATH, category, item))));
        click(element);
    }
}
