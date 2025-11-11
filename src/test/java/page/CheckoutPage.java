package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        this.js = (JavascriptExecutor) driver;
    }

    By buttonCheckout = By.cssSelector("a[class='btn btn-default check_out']");

    @Step("click button checkout")
    public void CreateOrder() {
        js.executeScript("arguments[0].scrollIntoView(true);",driver.findElement(buttonCheckout));
        wait.until(ExpectedConditions.elementToBeClickable(buttonCheckout));
        driver.findElement(buttonCheckout).click();
    }
}
