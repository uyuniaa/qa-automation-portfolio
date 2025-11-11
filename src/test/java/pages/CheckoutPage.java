package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Step;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.AllureAttachments;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class CheckoutPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"First Name\")")
    private WebElement first_name;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Last Name\")")
    private WebElement last_name;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Zip/Postal Code\")")
    private WebElement postal_code;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"test-CONTINUE\")")
    private WebElement btnContinue;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"FINISH\")")
    private WebElement finish;

    public CheckoutPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(80));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @Step("User Set First Name")
    public void setFirst_name(String first) {
        wait.until(ExpectedConditions.elementToBeClickable(first_name));
        first_name.sendKeys(first);
    }

    @Step ("User Set Last Name")
    public void setLast_name(String last) {
        wait.until(ExpectedConditions.elementToBeClickable(last_name));
        last_name.sendKeys(last);
    }

    @Step ("User Set Postal code")
    public void setPostal_code(String zip) {
        wait.until(ExpectedConditions.elementToBeClickable(postal_code));
        postal_code.sendKeys(zip);
    }

    @Step ("User Click Button Continue")
    public void setBtnContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(btnContinue));
        btnContinue.click();
    }

    @Step ("User Scroll To Finish Button")
    public void scrollToFinish() {
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))" +
                            ".scrollIntoView(new UiSelector().text(\"FINISH\"))"));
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

    @Step ("User Click Button Finish")
    public void setFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finish));
        finish.click();
        AllureAttachments.takeScreenshot(driver, "Success Checkout");
    }
}
