package pages;

import com.demoQA.selenium.App;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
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

public class LoginPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy (xpath = "//android.widget.EditText[@content-desc=\"test-Username\"]")
    private WebElement user_name;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Password\")")
    private WebElement user_password;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"test-LOGIN\")")
    private WebElement login_btn;

    public LoginPage (AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(80));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @Step ("User Set Username")
   public void setUser_name (String user){
        wait.until(ExpectedConditions.elementToBeClickable(user_name));
        user_name.sendKeys(user);
   }
    @Step ("User Set Password")
    public void setPass (String password){
        wait.until(ExpectedConditions.elementToBeClickable(user_password));
        user_password.sendKeys(password);
    }

    @Step ("User Click Button Login")
    public  void setLogin_btn (){
        wait.until(ExpectedConditions.elementToBeClickable(login_btn));
        login_btn.click();
        AllureAttachments.takeScreenshot(driver, "Login Success");
    }
}
