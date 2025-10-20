package enrich_exercises;

import enrich_exercises.page_objects.AllProductsPage;
import enrich_exercises.page_objects.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LeftSideBarTest extends BaseTest {
    @Test
    @DisplayName("Test Case 18: View Category Products")
    public void testViewCategoryProducts() {
        logStep("1. Launch browser", () -> {});

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);

        logStep("3. Verify that categories are visible on left side bar", () -> assertTrue(homePage.getSidebar().isSideBarDisplayed()));
        logStep("4. Click on 'Women' category", () -> {
            homePage.getSidebar().clickOnCategory("Women");
        });
        logStep("5. Click on any category link under 'Women' category, for example: Dress", () -> {
            homePage.getSidebar().clickOnCategoryItem("Women", "Dress");
        });
        logStep("5. Click on any category link under 'Women' category, for example: Dress", () -> {
            allProductsPage.isH2HeadingDisplayed("Women - Dress Products");
        });
    }

    @Test
    @DisplayName("Test Case 19: View & Cart Brand Products")
    public void testViewBrandsOnLeftSideBar() {
        logStep("1. Launch browser", () -> {});

        logStep("2. Navigate to url", () -> driver.get(HomePage.URL));

        HomePage homePage = new HomePage(driver);
        AllProductsPage allProductsPage = new AllProductsPage(driver);

        logStep("3. Click on 'Products' button", homePage::clickAllProductsLink);
        logStep("4. Verify that Brands are visible on left side bar", () -> {
            assertTrue(homePage.getSidebar().isSideBarHeadingDisplayed("Brands"));
        });
        logStep("5. Click on any brand name", () -> {
            homePage.getSidebar().clickOnBrandItem("Polo");
        });
        logStep("6. Verify that user is navigated to brand page and brand products are displayed", () -> {
            allProductsPage.isH2HeadingDisplayed("Brand - Polo Products");
        });
    }
}
