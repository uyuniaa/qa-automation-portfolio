package test;

import base.baseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import page.*;

public class ProdukTest extends baseTest {


    @Test
    public void CheckoutProduk() {
        ProductPage productPage = new ProductPage(getDriver());
        CartPage cartPage = new CartPage(getDriver());
        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        PaymentPage paymentPage = new PaymentPage(getDriver());

        productPage.OpenProductPage();
        productPage.AddToCartt();

        cartPage.AddToCart();
        cartPage.ProductCheckout();

        checkoutPage.CreateOrder();

        paymentPage.PaymentForm();
        paymentPage.OrderConfirmation();
        Assert.assertTrue(paymentPage.VerifySuccessOrder());
    }
}





