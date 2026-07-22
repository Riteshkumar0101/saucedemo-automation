package com.ritesh.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    WebDriver driver;

    private By productsTitle = By.className("title");
    private By searchSortDropdown = By.className("product_sort_container");
    private By cartIcon = By.className("shopping_cart_link");
    private By backpackAddToCart = By.id("add-to-cart-sauce-labs-backpack");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductsPageDisplayed() {
        return driver.findElement(productsTitle).getText().equalsIgnoreCase("Products");
    }

    public void addBackpackToCart() {
        driver.findElement(backpackAddToCart).click();
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
}
