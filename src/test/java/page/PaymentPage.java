package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {
    WebDriver driver;
    WebDriverWait wait;

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(80));
    }

    By name = By.name("name_on_card");
    By cardNumber = By.name("card_number");
    By cvc = By.name("cvc");
    By month = By.name("expiry_month");
    By year = By.name("expiry_year");
    By ConfirmPayment = By.id("submit");
    By success = By.xpath("//p[contains(text(),'Congratulations! Your order has been confirmed!')]");

    @Step("set payment form")
    public void PaymentForm() {
        driver.findElement(name).sendKeys("uyun");
        driver.findElement(cardNumber).sendKeys("876776555678");
        driver.findElement(cvc).sendKeys("123");
        driver.findElement(month).sendKeys("8");
        driver.findElement(year).sendKeys("2026");
    }

    @Step  ("click confirm payment")
    public void OrderConfirmation() {
        wait.until(ExpectedConditions.elementToBeClickable(ConfirmPayment));
        driver.findElement(ConfirmPayment).click();
    }

    @Step  ("verify success order")
    public boolean VerifySuccessOrder() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(success));
        return driver.findElement(success).isDisplayed();
    }

}
