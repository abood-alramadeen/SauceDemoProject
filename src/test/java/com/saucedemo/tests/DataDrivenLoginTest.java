package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.CSVUtil;
import com.saucedemo.utils.ExcelUtil;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenLoginTest extends BaseTest {

    // Example 1: DataProvider from Excel
    @DataProvider(name = "loginDataFromExcel")
    public Object[][] getLoginDataFromExcel() {
        String excelPath = System.getProperty("user.dir") + "/src/test/resources/testdata/LoginData.xlsx";
        ExcelUtil excel = new ExcelUtil(excelPath, "LoginData");
        Object[][] data = excel.getAllData();
        excel.close();
        return data;
    }

    // Example 2: DataProvider from CSV
    @DataProvider(name = "loginDataFromCSV")
    public Object[][] getLoginDataFromCSV() {
        String csvPath = System.getProperty("user.dir") + "/src/test/resources/testdata/LoginData.csv";
        CSVUtil csv = new CSVUtil(csvPath);
        return csv.getAllDataAsArray();
    }

    // Example 3: DataProvider with hardcoded data
    @DataProvider(name = "loginDataHardcoded")
    public Object[][] getLoginDataHardcoded() {
        return new Object[][] {
                {"standard_user", "secret_sauce", true},
                {"locked_out_user", "secret_sauce", false},
                {"invalid_user", "secret_sauce", false},
                {"standard_user", "wrong_password", false},
                {"", "", false}
        };
    }

    // Test using Excel DataProvider
    @Test(dataProvider = "loginDataFromExcel", enabled = false,
            description = "Data-driven login test using Excel")
    public void testLoginWithExcelData(String username, String password, String expectedResult) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        boolean shouldPass = expectedResult.equalsIgnoreCase("pass");

        if (shouldPass) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                    "Login should be successful for: " + username);
        } else {
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed for: " + username);
        }
    }

    // Test using CSV DataProvider
    @Test(dataProvider = "loginDataFromCSV", enabled = false,
            description = "Data-driven login test using CSV")
    public void testLoginWithCSVData(String username, String password, String expectedResult) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        boolean shouldPass = expectedResult.equalsIgnoreCase("pass");

        if (shouldPass) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                    "Login should be successful for: " + username);
        } else {
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed for: " + username);
        }
    }

    // Test using Hardcoded DataProvider
    @Test(dataProvider = "loginDataHardcoded",
            description = "Data-driven login test with hardcoded data")
    public void testLoginWithHardcodedData(String username, String password, boolean shouldPass) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        if (shouldPass) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                    "Login should be successful for: " + username);
        } else {
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed for: " + username);
        }
    }
}