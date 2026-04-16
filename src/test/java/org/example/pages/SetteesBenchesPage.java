package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SetteesBenchesPage {

    WebDriver driver;
    JavascriptExecutor js;
    Actions actions;

    // Locators
    By setteeCount   = By.xpath("//div[normalize-space()='Settees']/following-sibling::div[contains(@class,'ng-star-inserted')]");
    By benchCount    = By.xpath("//div[normalize-space()='Benches']/following-sibling::div[contains(@class,'ng-star-inserted')]");
    By recamierCount = By.xpath("//div[normalize-space()='Recamiers']/following-sibling::div[contains(@class,'ng-star-inserted')]");
    By benchTab      = By.xpath("//div[normalize-space()='Benches']");

    // Constructor
    public SetteesBenchesPage(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
    }

    // Action methods
    public String getBenchCountText() throws InterruptedException {
        WebElement el = driver.findElement(benchCount);
        actions.moveToElement(el).perform();
        String text = el.getText();
        System.out.println("Benches: " + text);
        Thread.sleep(3000);
        return text;
    }

    public String getSetteeCountText() throws InterruptedException {
        WebElement el = driver.findElement(setteeCount);
        actions.moveToElement(el).perform();
        String text = el.getText();
        System.out.println("Settees: " + text);
        Thread.sleep(3000);
        return text;
    }

    public String getRecamierCountText() throws InterruptedException {
        WebElement el = driver.findElement(recamierCount);
        actions.moveToElement(el).perform();
        String text = el.getText();
        System.out.println("Recamiers: " + text);
        Thread.sleep(3000);
        return text;
    }

    public void clickBenchesTab() {
        WebElement el = driver.findElement(benchTab);
        js.executeScript("arguments[0].click();", el);
        System.out.println("Clicked on Benches tab.");
    }
}