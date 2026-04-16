package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    JavascriptExecutor js;
    WebDriverWait wait;

    // Locators
    By popupClose     = By.xpath("//div[@class='modal-body']/a");
    By furnitureMenu  = By.linkText("Furniture");
    By setteesBenches = By.linkText("Settees & Benches");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Action methods
    public void openUrl(String url) {
        driver.get(url);
        System.out.println("Opened: " + url);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void closePopupIfPresent() {
        try {
            Thread.sleep(4000);
            WebElement closeBtn = driver.findElement(popupClose);
            js.executeScript("arguments[0].click()", closeBtn);
            System.out.println("Popup closed.");
        } catch (Exception e) {
            System.out.println("No popup found: " + e.getMessage());
        }
    }

    public void hoverOnFurniture() throws InterruptedException {
        WebElement furniture = wait.until(ExpectedConditions.visibilityOfElementLocated(furnitureMenu));
        new Actions(driver).moveToElement(furniture).perform();
        System.out.println("Hovered over Furniture menu.");
        Thread.sleep(2000);
        js.executeScript("window.scrollBy(0, 300);");
        Thread.sleep(1000);
    }

    public void clickSetteesBenches() {
        WebElement settees = wait.until(ExpectedConditions.elementToBeClickable(setteesBenches));
        settees.click();
        System.out.println("Clicked on Settees & Benches.");
        wait.until(ExpectedConditions.titleContains("Bench"));
    }
}