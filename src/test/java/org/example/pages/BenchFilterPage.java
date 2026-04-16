package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BenchFilterPage {

    WebDriver driver;
    JavascriptExecutor js;
    WebDriverWait wait;

    // Locators
    By moreFilterBtn     = By.xpath("//span[@class='more-filter text-md ng-star-inserted']");
    By materialAccordion = By.xpath("//accordion-group[1]//div[1]//div[1]//h4[1]");
    By metalCheckbox     = By.xpath("//label[normalize-space()='Metal']");
    By applyButton       = By.xpath("//button[normalize-space()='APPLY']");
    By productCards      = By.xpath("//div[contains(@class,'clip-product-card-wrapper')]");

    // Constructor
    public BenchFilterPage(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Action methods
    public void openMoreFilters() throws InterruptedException {
        WebElement filter = wait.until(ExpectedConditions.presenceOfElementLocated(moreFilterBtn));
        js.executeScript("arguments[0].click();", filter);
        System.out.println("Clicked More Filters.");
        Thread.sleep(5000);
    }

    public void openMaterialAccordion() throws InterruptedException {
        WebElement accordion = wait.until(ExpectedConditions.elementToBeClickable(materialAccordion));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", accordion);
        Thread.sleep(2000);
        accordion = driver.findElement(materialAccordion);
        js.executeScript("arguments[0].click();", accordion);
        System.out.println("Material accordion opened.");
        Thread.sleep(7000);
    }

    public void selectMetalMaterial() throws InterruptedException {
        WebElement metal = wait.until(ExpectedConditions.elementToBeClickable(metalCheckbox));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", metal);
        Thread.sleep(2000);
        metal = driver.findElement(metalCheckbox);
        js.executeScript("arguments[0].click();", metal);
        System.out.println("Selected Metal material.");
        Thread.sleep(5000);
    }

    public void applyFilter() throws InterruptedException {
        WebElement apply = wait.until(ExpectedConditions.presenceOfElementLocated(applyButton));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", apply);
        js.executeScript("arguments[0].click();", apply);
        System.out.println("Clicked Apply button.");
        Thread.sleep(5000);
    }

    public void scrollDownToProducts() throws InterruptedException {
        js.executeScript("window.scrollBy(0, 700)");
        Thread.sleep(5000);
        System.out.println("Scrolled down to filtered products.");
    }

    public int getMetalBenchCount() {
        List<WebElement> cards = driver.findElements(productCards);
        int count = cards.size();
        System.out.println("Total metal benches found: " + count);
        return count;
    }
}