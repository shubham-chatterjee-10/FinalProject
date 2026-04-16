package org.example.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    public static WebDriver initDriver(String browser) {
        WebDriver driver;

        if ("edge".equalsIgnoreCase(browser)) {
            driver = new EdgeDriver();
            System.out.println(" Edge browser launched.");
        } else {
            driver = new ChromeDriver();
            System.out.println("Chrome browser launched.");
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driverThread.set(driver);
        return driver;
    }


    public static void quitDriver() {
        WebDriver driver = driverThread.get();
        if (driver != null) {
            driver.quit();
            driverThread.remove();
            System.out.println(" Browser closed.");
        }
    }
}