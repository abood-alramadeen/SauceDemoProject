package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void loginAndAddProductToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);

        productsPage.addFirstProductToCart();

        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        cartPage.clickCheckout();
        checkoutPage = new CheckoutPage(driver);
    }

    @Test(priority = 1, description = "Verify checkout information page loads")
    public void testCheckoutPageLoad() {
        Assert.assertEquals(checkoutPage.getPageTitle(), "Checkout: Your Information",
                "Checkout page title should be 'Checkout: Your Information'");
    }

    @Test(priority = 2, description = "Verify successful checkout with valid information")
    public void testSuccessfulCheckout() {
        checkoutPage.fillCheckoutInformation("John", "Doe", "12345");
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getPageTitle(), "Checkout: Overview",
                "User should be on Checkout Overview page");

        Assert.assertTrue(checkoutPage.getOrderItemCount() > 0,
                "Order items should be displayed");

        Assert.assertFalse(checkoutPage.getSubtotal().isEmpty(),
                "Subtotal should be displayed");
        Assert.assertFalse(checkoutPage.getTax().isEmpty(),
                "Tax should be displayed");
        Assert.assertFalse(checkoutPage.getTotal().isEmpty(),
                "Total should be displayed");

        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.isCompleteHeaderDisplayed(),
                "Order completion header should be displayed");
        Assert.assertEquals(checkoutPage.getCompleteHeader(), "Thank you for your order!",
                "Completion header should say 'Thank you for your order!'");
    }

    @Test(priority = 3, description = "Verify checkout fails with empty first name")
    public void testCheckoutWithEmptyFirstName() {
        checkoutPage.fillCheckoutInformation("", "Doe", "12345");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"),
                "Error message should indicate First Name is required");
    }

    @Test(priority = 4, description = "Verify checkout fails with empty last name")
    public void testCheckoutWithEmptyLastName() {
        checkoutPage.fillCheckoutInformation("John", "", "12345");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.getErrorMessage().contains("Last Name is required"),
                "Error message should indicate Last Name is required");
    }

    @Test(priority = 5, description = "Verify checkout fails with empty postal code")
    public void testCheckoutWithEmptyPostalCode() {
        checkoutPage.fillCheckoutInformation("John", "Doe", "");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.getErrorMessage().contains("Postal Code is required"),
                "Error message should indicate Postal Code is required");
    }

    @Test(priority = 6, description = "Verify checkout fails with all empty fields")
    public void testCheckoutWithAllEmptyFields() {
        checkoutPage.clickContinue();

        Assert.assertFalse(checkoutPage.getErrorMessage().isEmpty(),
                "Error message should be displayed");
    }

    @Test(priority = 7, description = "Verify cancel button on checkout page")
    public void testCancelCheckout() {
        checkoutPage.clickCancel();

        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart",
                "User should be redirected back to cart page");
    }

    @Test(priority = 8, description = "Verify price calculation is correct")
    public void testPriceCalculation() {
        checkoutPage.fillCheckoutInformation("John", "Doe", "12345");
        checkoutPage.clickContinue();

        String subtotal = checkoutPage.getSubtotal();
        String tax = checkoutPage.getTax();
        String total = checkoutPage.getTotal();

        Assert.assertTrue(subtotal.contains("$"),
                "Subtotal should contain dollar sign");
        Assert.assertTrue(tax.contains("$"),
                "Tax should contain dollar sign");
        Assert.assertTrue(total.contains("$"),
                "Total should contain dollar sign");
    }

    @Test(priority = 9, description = "Verify back to products button after order completion")
    public void testBackToProductsAfterOrder() {
        checkoutPage.fillCheckoutInformation("John", "Doe", "12345");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        checkoutPage.clickBackToProducts();

        Assert.assertEquals(productsPage.getPageTitle(), "Products",
                "User should be redirected back to Products page");

        Assert.assertEquals(productsPage.getCartBadgeCount(), "0",
                "Cart should be empty after completing order");
    }

    @Test(priority = 10, description = "Verify complete order flow with multiple products")
    public void testCompleteOrderWithMultipleProducts() {
        checkoutPage.clickCancel();
        cartPage.clickContinueShopping();

        productsPage.addProductToCartByIndex(1);
        productsPage.addProductToCartByIndex(2);

        productsPage.clickCartIcon();
        cartPage.clickCheckout();

        checkoutPage.fillCheckoutInformation("Jane", "Smith", "54321");
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getOrderItemCount(), 3,
                "Order should contain 3 items");

        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.isCompleteHeaderDisplayed(),
                "Order should be completed successfully");
    }
}