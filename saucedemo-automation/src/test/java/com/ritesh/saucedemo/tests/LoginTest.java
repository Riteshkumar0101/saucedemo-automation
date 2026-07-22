package com.ritesh.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.ritesh.saucedemo.pages.LoginPage;
import com.ritesh.saucedemo.pages.ProductsPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);
        Assert.assertTrue(products.isProductsPageDisplayed(), "Products page should be displayed after valid login");
    }

    @Test
    public void invalidLoginTest() {
        LoginPage login = new LoginPage(driver);
        login.login("invalid_user", "wrong_password");

        Assert.assertTrue(login.isErrorDisplayed(), "Error message should be displayed for invalid login");
    }
}
