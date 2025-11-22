package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue(loginPage.isLoginLogoDisplayed(),
                "Login logo should be displayed");

        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertEquals(productsPage.getPageTitle(), "Products",
                "User should be redirected to Products page");
        Assert.assertTrue(productsPage.isPageTitleDisplayed(),
                "Products page title should be displayed");
    }

    @Test(priority = 2, description = "Verify login fails with invalid username")
    public void testLoginWithInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("invalid_user", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"),
                "Error message should contain 'Epic sadface'");
    }

    @Test(priority = 3, description = "Verify login fails with invalid password")
    public void testLoginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "wrong_password");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"),
                "Error message should contain 'Epic sadface'");
    }

    @Test(priority = 4, description = "Verify login fails with empty credentials")
    public void testLoginWithEmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLoginButton();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"),
                "Error message should indicate username is required");
    }

    @Test(priority = 5, description = "Verify login with locked out user")
    public void testLoginWithLockedUser() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Error message should indicate user is locked out");
    }
}