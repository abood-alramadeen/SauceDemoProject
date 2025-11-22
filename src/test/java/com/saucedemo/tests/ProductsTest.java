package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod
    public void loginBeforeTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(priority = 1, description = "Verify products page loads correctly")
    public void testProductsPageLoad() {
        Assert.assertEquals(productsPage.getPageTitle(), "Products",
                "Products page title should be 'Products'");

        Assert.assertTrue(productsPage.getProductCount() > 0,
                "Products should be displayed on the page");

        Assert.assertEquals(productsPage.getProductCount(), 6,
                "There should be 6 products displayed");
    }

    @Test(priority = 2, description = "Verify adding single product to cart")
    public void testAddSingleProductToCart() {
        Assert.assertEquals(productsPage.getCartBadgeCount(), "0",
                "Cart should be empty initially");

        productsPage.addFirstProductToCart();

        Assert.assertEquals(productsPage.getCartBadgeCount(), "1",
                "Cart should show 1 item after adding product");
    }

    @Test(priority = 3, description = "Verify adding multiple products to cart")
    public void testAddMultipleProductsToCart() {
        productsPage.addProductToCartByIndex(0);
        productsPage.addProductToCartByIndex(1);
        productsPage.addProductToCartByIndex(2);

        Assert.assertEquals(productsPage.getCartBadgeCount(), "3",
                "Cart should show 3 items after adding 3 products");
    }

    @Test(priority = 4, description = "Verify adding all products to cart")
    public void testAddAllProductsToCart() {
        productsPage.addAllProductsToCart();

        Assert.assertEquals(productsPage.getCartBadgeCount(), "6",
                "Cart should show 6 items after adding all products");
    }

    @Test(priority = 5, description = "Verify removing product from cart")
    public void testRemoveProductFromCart() {
        productsPage.addFirstProductToCart();
        Assert.assertEquals(productsPage.getCartBadgeCount(), "1",
                "Cart should show 1 item");

        productsPage.removeFirstProductFromCart();
        Assert.assertEquals(productsPage.getCartBadgeCount(), "0",
                "Cart should be empty after removing product");
    }

    @Test(priority = 6, description = "Verify product sorting by name A to Z")
    public void testSortProductsByNameAtoZ() {
        productsPage.sortProducts("Name (A to Z)");

        String firstProduct = productsPage.getFirstProductName();
        Assert.assertTrue(firstProduct.contains("Backpack"),
                "First product should be Sauce Labs Backpack when sorted A to Z");
    }

    @Test(priority = 7, description = "Verify product sorting by name Z to A")
    public void testSortProductsByNameZtoA() {
        productsPage.sortProducts("Name (Z to A)");

        String firstProduct = productsPage.getFirstProductName();
        Assert.assertTrue(firstProduct.contains("Onesie") || firstProduct.contains("T-Shirt"),
                "First product should change when sorted Z to A");
    }

    @Test(priority = 8, description = "Verify product sorting by price low to high")
    public void testSortProductsByPriceLowToHigh() {
        productsPage.sortProducts("Price (low to high)");

        String price = productsPage.getFirstProductPrice();
        Assert.assertFalse(price.isEmpty(),
                "Product price should be displayed");
        Assert.assertTrue(price.contains("$"),
                "Price should contain dollar sign");
    }

    @Test(priority = 9, description = "Verify clicking on product opens details")
    public void testClickProductOpensDetails() {
        String productName = productsPage.getFirstProductName();

        productsPage.clickFirstProduct();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory-item"),
                "URL should contain 'inventory-item' for product details");
    }

    @Test(priority = 10, description = "Verify logout functionality")
    public void testLogout() {
        productsPage.clickLogout();

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginLogoDisplayed(),
                "User should be redirected to login page after logout");
        Assert.assertTrue(driver.getCurrentUrl().equals(baseUrl),
                "URL should be the login page URL");
    }
}