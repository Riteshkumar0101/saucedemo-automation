package com.ritesh.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.ritesh.saucedemo.pages.CartPage;
import com.ritesh.saucedemo.pages.CheckoutPage;
import com.ritesh.saucedemo.pages.LoginPage;
import com.ritesh.saucedemo.pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void endToEndCheckoutTest() {
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);
        products.addBackpackToCart();
        products.goToCart();

        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.isItemInCart(), "Cart should contain the added item");
        cart.proceedToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.fillCheckoutInfo("Ritesh", "Kumar", "173212");
        checkout.finishCheckout();

        Assert.assertTrue(checkout.isOrderComplete(), "Order should complete successfully");
    }
}
