package page;

import base.TestListener;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;
    TestListener testListener;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        this.testListener = new TestListener();
    }

    By viewCart = By.cssSelector("a[href='/view_cart']");
    By ProcessToCheckout = By.cssSelector("a[class='btn btn-default check_out']");

    @Step("open cart page")
    public void AddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(viewCart));
        driver.findElement(viewCart).click();
//       testListener.onTestSuccess();
    }

    @Step  ("click checkout")
    public void ProductCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(ProcessToCheckout));
        driver.findElement(ProcessToCheckout).click();
    }
}
