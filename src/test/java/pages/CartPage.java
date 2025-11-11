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
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class CartPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy (uiAutomator = "new UiSelector().description(\"test-CHECKOUT\")")
    private WebElement checkout;

    public CartPage (AppiumDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(80));
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @Step("User Click Checkout")
    public void setCheckout (){
        checkout.click();
    }

    @Step ("User Scroll To Checkout Button")
    public void scrollToCheckout() {
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))" +
                            ".scrollIntoView(new UiSelector().description(\"test-CHECKOUT\"))"));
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
