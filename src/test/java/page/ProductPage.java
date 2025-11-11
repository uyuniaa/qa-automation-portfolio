package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        this.js = (JavascriptExecutor) driver;

    }

    By productLink = By.cssSelector("a[href='/products']");
    By addToCart = By.cssSelector("a[data-product-id='1']");
    By btnNext = By.cssSelector(".btn-success.close-modal");
    By productDetails = By.cssSelector("a[href='/product_details/1']");
    By quantity = By.id("quantity");
    By btnAddToCart = By.cssSelector("button[type='button']");

    @Step ("Open product page")
    public void OpenProductPage() {
        wait.until(ExpectedConditions.elementToBeClickable(productLink));
        driver.findElement(productLink).click();
    }

    @Step  ("Add to cart")
    public void AddToCartt() {
      js.executeScript("arguments[0].scrollIntoView(true);",driver.findElement(productDetails));
        wait.until(ExpectedConditions.elementToBeClickable(productDetails));
        driver.findElement(productDetails).click();
        driver.findElement(quantity).click();
        driver.findElement(quantity).clear();
        driver.findElement(quantity).sendKeys("3");
        driver.findElement(btnAddToCart).click();
        wait.until(ExpectedConditions.elementToBeClickable(btnNext));
        driver.findElement(btnNext).click();
    }
}
