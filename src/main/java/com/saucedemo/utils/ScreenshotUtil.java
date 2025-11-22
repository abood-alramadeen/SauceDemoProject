package com.saucedemo.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = screenshotName + "_" + timestamp + ".png";

            String screenshotPath = System.getProperty("user.dir")
                    + "/test-output/Screenshots/" + fileName;

            // Create Screenshots directory if it doesn't exist
            File directory = new File(System.getProperty("user.dir") + "/test-output/Screenshots/");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Take screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(screenshotPath);

            // Copy file to destination
            FileUtils.copyFile(source, destination);

            System.out.println("Screenshot captured: " + screenshotPath);
            return screenshotPath;

        } catch (Exception e) {
            System.out.println("Exception while taking screenshot: " + e.getMessage());
            return null;
        }
    }

    public static String getScreenshotBase64(WebDriver driver) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            return ts.getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            System.out.println("Exception while getting base64 screenshot: " + e.getMessage());
            return null;
        }
    }
}