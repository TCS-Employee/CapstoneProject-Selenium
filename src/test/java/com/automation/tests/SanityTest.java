package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SanityTest extends BaseTest {

    @Test
    public void endToEndEcommerceTest() {

        HomePage home = new HomePage(driver);
        home.openHomePage();
        home.clickSignupLogin();

        LoginPage login = new LoginPage(driver);
//        login.login("testing@tcs.com", "TestingTCS");
        login.login("testing@tcs.com", "TestingTCSs");

        Assert.assertTrue(login.isUserLoggedIn(), "Login failed");

        ProductsPage products = new ProductsPage(driver);
        products.openProductsPage();
        products.searchProduct("Dress");
        products.addFirstProductToCart();
        products.clickViewCart();
    }
}
