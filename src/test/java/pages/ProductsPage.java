package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Step;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class ProductsPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sauce Labs Backpack\")")
    private WebElement product1;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sauce Labs Bike Light\")")
    private WebElement product2;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"BACK TO PRODUCTS\")")
    private WebElement btnBack;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"test-ADD TO CART\")")
    private WebElement addTocartOnProduct;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(3)")
    private WebElement clickCart;

    public ProductsPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(80));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @Step("User Click Product 1")
    public void setProduct1() {
        wait.until(ExpectedConditions.elementToBeClickable(product1));
        product1.click();

    }

    @Step("User Click Product 2")
    public void setProduct2() {
        wait.until(ExpectedConditions.elementToBeClickable(product2));
        product2.click();

    }

    @Step("User Click Button Back")
    public void setBtnBack() {
        wait.until(ExpectedConditions.elementToBeClickable(btnBack));
        btnBack.click();
    }

    @Step("User Click Add To Cart")
    public void setAddTocartOnProduct () {
        wait.until(ExpectedConditions.elementToBeClickable(addTocartOnProduct));
        addTocartOnProduct.click();
    }

    @Step("User Click Cart")
    public void setClickCart () {
        wait.until(ExpectedConditions.elementToBeClickable(clickCart));
        clickCart.click();
    }

    @Step ("User Scroll To Add To Cart")
    public void scrollToAddToCart() {
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))" +
                            ".scrollIntoView(new UiSelector().text(\"test-ADD TO CART\"))"));
        } catch (Exception e) {
            for (int i = 0; i < 3; i++) {
                swipeUp();
            }
        }
    }

    public void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);

        Map<String, Object> params = new HashMap<>();
        params.put("startX", startX);
        params.put("startY", startY);
        params.put("endX", startX);
        params.put("endY", endY);
        params.put("duration", 500);

        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", params);
    }
    }

