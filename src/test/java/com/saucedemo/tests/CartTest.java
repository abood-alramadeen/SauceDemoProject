package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    private ProductsPage productsPage;
    private CartPage cartPage;

    @BeforeMethod
    public void loginAndNavigateToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(priority = 1, description = "Verify cart page displays correctly")
    public void testCartPageDisplay() {
        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart",
                "Cart page title should be 'Your Cart'");
    }

    @Test(priority = 2, description = "Verify empty cart shows no items")
    public void testEmptyCart() {
        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemCount(), 0,
                "Cart should be empty with no products added");
    }

    @Test(priority = 3, description = "Verify cart shows added products")
    public void testCartShowsAddedProducts() {
        productsPage.addProductToCartByIndex(0);
        productsPage.addProductToCartByIndex(1);

        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemCount(), 2,
                "Cart should show 2 items");
    }

    @Test(priority = 4, description = "Verify product details in cart")
    public void testProductDetailsInCart() {
        String productName = productsPage.getFirstProductName();
        String productPrice = productsPage.getFirstProductPrice();

        productsPage.addFirstProductToCart();

        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getFirstItemName(), productName,
                "Product name in cart should match product name on products page");
        Assert.assertEquals(cartPage.getFirstItemPrice(), productPrice,
                "Product price in cart should match product price on products page");
    }

    @Test(priority = 5, description = "Verify removing product from cart")
    public void testRemoveProductFromCart() {
        productsPage.addFirstProductToCart();
        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemCount(), 1,
                "Cart should have 1 item");

        cartPage.removeFirstItem();

        Assert.assertEquals(cartPage.getCartItemCount(), 0,
                "Cart should be empty after removing item");
    }

    @Test(priority = 6, description = "Verify removing all products from cart")
    public void testRemoveAllProductsFromCart() {
        productsPage.addAllProductsToCart();
        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemCount(), 6,
                "Cart should have 6 items");

        cartPage.removeAllItems();

        Assert.assertEquals(cartPage.getCartItemCount(), 0,
                "Cart should be empty after removing all items");
    }

    @Test(priority = 7, description = "Verify continue shopping button")
    public void testContinueShoppingButton() {
        productsPage.addFirstProductToCart();
        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        cartPage.clickContinueShopping();

        Assert.assertEquals(productsPage.getPageTitle(), "Products",
                "User should be redirected back to Products page");
    }

    @Test(priority = 8, description = "Verify checkout button is displayed")
    public void testCheckoutButtonDisplayed() {
        productsPage.addFirstProductToCart();
        productsPage.clickCartIcon();
        cartPage = new CartPage(driver);

        Assert.assertTrue(cartPage.isCheckoutButtonDisplayed(),
                "Checkout button should be displayed in cart");
    }
}