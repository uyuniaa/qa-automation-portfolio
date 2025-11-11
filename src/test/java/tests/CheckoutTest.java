package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    @Test(priority = 1)
    @Description("User Checkout One Item")
    public void UserCheckoutOneItem() {
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        loginPage.setUser_name("standard_user");
        loginPage.setPass("secret_sauce");
        loginPage.setLogin_btn();
        productsPage.setProduct1();
        productsPage.scrollToAddToCart();
        productsPage.setAddTocartOnProduct();
        productsPage.setClickCart();

        cartPage.setCheckout();

        checkoutPage.setFirst_name("yunia");
        checkoutPage.setLast_name("uyun");
        checkoutPage.setPostal_code("12345");
        checkoutPage.setBtnContinue();
        checkoutPage.scrollToFinish();
        checkoutPage.setFinish();
    }

    @Test(priority = 1)
    @Description("User Checkout Two Item")
    public void UserCheckoutTwoItem() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        loginPage.setUser_name("standard_user");
        loginPage.setPass("secret_sauce");
        loginPage.setLogin_btn();

        productsPage.setProduct1();
        productsPage.scrollToAddToCart();
        productsPage.setAddTocartOnProduct();
        productsPage.setBtnBack();
        productsPage.setProduct2();
        productsPage.scrollToAddToCart();
        productsPage.setAddTocartOnProduct();
        productsPage.setClickCart();

        cartPage.scrollToCheckout();
        cartPage.setCheckout();

        checkoutPage.setFirst_name("yunia");
        checkoutPage.setLast_name("uyun");
        checkoutPage.setPostal_code("12345");
        checkoutPage.setBtnContinue();
        checkoutPage.scrollToFinish();
        checkoutPage.setFinish();

    }
}
