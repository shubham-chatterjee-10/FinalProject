package org.example.tests;

import org.example.pages.BenchFilterPage;
import org.example.pages.HomePage;
import org.example.pages.SetteesBenchesPage;
import org.example.utils.DriverManager;
import org.example.utils.ExcelUtils;
import org.example.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class PepperfryTest {

    WebDriver driver;
    ExcelUtils excel;
    HomePage homePage;
    SetteesBenchesPage setteesBenchesPage;
    BenchFilterPage benchFilterPage;

    @BeforeClass
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser) throws Exception {
        String excelPath = System.getProperty("user.dir") + "\\Resources\\ProductListDetails.xlsx";
        excel = new ExcelUtils(excelPath);

        driver = DriverManager.initDriver(browser);

        homePage = new HomePage(driver);
        setteesBenchesPage = new SetteesBenchesPage(driver);
        benchFilterPage = new BenchFilterPage(driver);
    }


@AfterClass(alwaysRun = true)
public void tearDown() {
    try {
        if (excel != null) excel.save();
    } catch (Exception e) {
        System.out.println("Excel save failed: " + e.getMessage());
    }

    try {
        DriverManager.quitDriver();
    } catch (Exception e) {
        System.out.println("Quit failed: " + e.getMessage());
    }
}

    //  Open website and validate title
    @Test(priority = 1, description = "Open Pepperfry and validate title")
    public void testHomePageTitle() {
        homePage.openUrl("https://www.pepperfry.com/");
        String title = homePage.getPageTitle();
        System.out.println("Page Title: " + title);

        if (title.contains("Online Furniture Shopping Store")) {
            System.out.println("PASS: Title contains 'Online Furniture Shopping Store'");
        } else {
            System.out.println("Fail: Title does not contain 'Online Furniture Shopping Store' " );
        }
    }

    // Close popup if present
    @Test(priority = 2, dependsOnMethods = "testHomePageTitle", alwaysRun = true,
            description = "Close popup if present")
    public void testClosePopup() {
        homePage.closePopupIfPresent();
    }

    //  Navigate to Settees & Benches
    @Test(priority = 3, dependsOnMethods = "testClosePopup", alwaysRun = true,
            description = "Hover on Furniture and click Settees & Benches")
    public void testNavigateToSetteesBenches() throws InterruptedException {
        homePage.hoverOnFurniture();
        homePage.clickSetteesBenches();
        System.out.println("Navigated to Settees & Benches page.");
    }

    //  Display bench count
    @Test(priority = 4, dependsOnMethods = "testNavigateToSetteesBenches", alwaysRun = true,
            description = "Display bench count and write to Excel")
    public void testBenchCount() throws InterruptedException {
        String benchText = setteesBenchesPage.getBenchCountText();
        Assert.assertFalse(benchText.isEmpty(), "Bench count text is empty.");
        excel.writeResultString(1, benchText, excel.getExpectedString(1));
        System.out.println("Bench count written to Excel: " + benchText);
    }

    //  Display settee count
    @Test(priority = 5, dependsOnMethods = "testNavigateToSetteesBenches", alwaysRun = true,
            description = "Display settee count and write to Excel")
    public void testSetteeCount() throws InterruptedException {
        String setteeText = setteesBenchesPage.getSetteeCountText();
        Assert.assertFalse(setteeText.isEmpty(), "Settee count text is empty.");
        excel.writeResultString(2, setteeText, excel.getExpectedString(2));
        System.out.println("Settee count written to Excel: " + setteeText);
    }

    // Display recamier count
    @Test(priority = 6, dependsOnMethods = "testNavigateToSetteesBenches", alwaysRun = true,
            description = "Display recamier count and write to Excel")
    public void testRecamierCount() throws InterruptedException {
        String recamierText = setteesBenchesPage.getRecamierCountText();
        Assert.assertFalse(recamierText.isEmpty(), "Recamier count text is empty.");
        excel.writeResultString(3, recamierText, excel.getExpectedString(3));
        System.out.println("Recamier count written to Excel: " + recamierText);
    }

    // Click on Benches tab
    @Test(priority = 7, dependsOnMethods = "testNavigateToSetteesBenches", alwaysRun = true,
            description = "Click on Benches tab")
    public void testClickBenchesTab() {
        setteesBenchesPage.clickBenchesTab();
    }

    //  Open More Filters
    @Test(priority = 8, dependsOnMethods = "testClickBenchesTab", alwaysRun = true,
            description = "Open More Filters panel")
    public void testOpenMoreFilters() throws InterruptedException {
        benchFilterPage.openMoreFilters();
    }

    //  Open Material accordion
    @Test(priority = 9, dependsOnMethods = "testOpenMoreFilters", alwaysRun = true,
            description = "Open Material accordion")
    public void testOpenMaterialAccordion() throws InterruptedException {
        benchFilterPage.openMaterialAccordion();
    }

    //  Select Metal material
    @Test(priority = 10, dependsOnMethods = "testOpenMaterialAccordion", alwaysRun = true,
            description = "Select Metal material filter")
    public void testSelectMetalMaterial() throws InterruptedException {
        benchFilterPage.selectMetalMaterial();
    }

    //  Apply filter
    @Test(priority = 11, dependsOnMethods = "testSelectMetalMaterial", alwaysRun = true,
            description = "Apply the filter")
    public void testApplyFilter() throws InterruptedException {
        benchFilterPage.applyFilter();
    }

    //  Verify metal bench count
    @Test(priority = 12, dependsOnMethods = "testApplyFilter", alwaysRun = true,
            description = "Scroll down and verify metal bench count")
    public void testMetalBenchCount() throws InterruptedException {
        benchFilterPage.scrollDownToProducts();
        int metalCount = benchFilterPage.getMetalBenchCount();
        Assert.assertTrue(metalCount > 0, "No metal benches found after filtering.");
        excel.writeResultInt(4, metalCount, excel.getExpectedInt(4));


        System.out.println("  Metal Benches Found: " + metalCount);

    }

    //  Take screenshot
    @Test(priority = 13, dependsOnMethods = "testApplyFilter", alwaysRun = true,
            description = "Take screenshot of filtered results")
    public void testTakeScreenshot() {
        ScreenshotUtils.takeScreenshot(driver);
    }
}