package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(1)")
    private WebElement btnThreeDots;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"LOGOUT\")")
    private WebElement btnLogout;

    public LogoutPage (AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(80));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @Step("User Click Three Dots Button")
    public void setBtnThreeDots (){
        wait.until(ExpectedConditions.elementToBeClickable(btnThreeDots));
        btnThreeDots.click();
    }

    @Step ("User Click Button Logout")
    public void setBtnLogout (){
        wait.until(ExpectedConditions.elementToBeClickable(btnLogout));
        btnLogout.click();
    }
}
