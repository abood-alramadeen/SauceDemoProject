package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductsPage {

    private WebDriver driver;

    // Web Elements
    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(css = "button[id^='add-to-cart']")
    private List<WebElement> addToCartButtons;

    @FindBy(css = "button[id^='remove']")
    private List<WebElement> removeButtons;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> productPrices;

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Page Actions
    public String getPageTitle() {
        return pageTitle.getText();
    }

    public boolean isPageTitleDisplayed() {
        return pageTitle.isDisplayed();
    }

    public void clickCartIcon() {
        cartIcon.click();
    }

    public String getCartBadgeCount() {
        try {
            return cartBadge.getText();
        } catch (Exception e) {
            return "0";
        }
    }

    public void clickMenuButton() {
        menuButton.click();
    }

    public void clickLogout() {
        clickMenuButton();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        logoutLink.click();
    }

    public void sortProducts(String sortOption) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(sortOption);
    }

    public int getProductCount() {
        return productItems.size();
    }

    public void addFirstProductToCart() {
        if (!addToCartButtons.isEmpty()) {
            addToCartButtons.get(0).click();
        }
    }

    public void addProductToCartByIndex(int index) {
        if (index < addToCartButtons.size()) {
            addToCartButtons.get(index).click();
        }
    }

    public void addAllProductsToCart() {
        for (WebElement button : addToCartButtons) {
            button.click();
        }
    }

    public void removeFirstProductFromCart() {
        if (!removeButtons.isEmpty()) {
            removeButtons.get(0).click();
        }
    }

    public String getFirstProductName() {
        if (!productNames.isEmpty()) {
            return productNames.get(0).getText();
        }
        return "";
    }

    public String getFirstProductPrice() {
        if (!productPrices.isEmpty()) {
            return productPrices.get(0).getText();
        }
        return "";
    }

    public void clickFirstProduct() {
        if (!productNames.isEmpty()) {
            productNames.get(0).click();
        }
    }
}