package com.saucedemo.base;

import com.saucedemo.utils.ExtentReportManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {

    public WebDriver driver;
    protected String baseUrl = "https://www.saucedemo.com/";

    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser) {
        ExtentReportManager.info("Setting up browser: " + browser);

        // Setup WebDriver based on browser parameter
        if (browser.equalsIgnoreCase("chrome")) {
            setupChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            setupFirefoxDriver();
        } else {
            System.out.println("Browser not supported. Using Chrome as default.");
            setupChromeDriver();
        }

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Navigate to base URL
        driver.get(baseUrl);
        ExtentReportManager.info("Navigated to: " + baseUrl);
    }

    private void setupChromeDriver() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        // Uncomment for headless mode
        // options.addArguments("--headless");

        driver = new ChromeDriver(options);
        ExtentReportManager.info("Chrome browser launched successfully");
    }

    private void setupFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");

        // Uncomment for headless mode
        // options.addArguments("--headless");

        driver = new FirefoxDriver(options);
        ExtentReportManager.info("Firefox browser launched successfully");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            ExtentReportManager.info("Closing browser");
            driver.quit();
        }
    }

    // Utility methods
    public void navigateTo(String url) {
        driver.get(url);
        ExtentReportManager.info("Navigated to: " + url);
    }

    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        ExtentReportManager.info("Current URL: " + url);
        return url;
    }

    public String getPageTitle() {
        String title = driver.getTitle();
        ExtentReportManager.info("Page Title: " + title);
        return title;
    }
}