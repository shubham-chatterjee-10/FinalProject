package org.example.utils;

import org.openqa.selenium.*;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    public static void takeScreenshot(WebDriver driver) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            File target = new File(System.getProperty("user.dir") + "\\Screenshot\\fullpage_" + timestamp + ".png");
            target.getParentFile().mkdirs();
            src.renameTo(target);
            System.out.println("Screenshot saved: " + target.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Failed to take screenshot: " + e.getMessage());
        }
    }
}