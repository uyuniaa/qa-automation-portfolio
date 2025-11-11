package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
        WebDriver driver;
        WebDriverWait wait;

        public LoginPage(WebDriver driver){
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        }

        By userName = By.cssSelector("input[data-qa='login-email']");
        By password = By.cssSelector("input[data-qa='login-password']");
        By button = By.cssSelector("button[data-qa='login-button']");
        By loggedIn = By.tagName("b");

        public void navigateToLogin(){
            String URL = "https://www.automationexercise.com/login";
            driver.get(URL);
            driver.manage().window().maximize();
            wait.until(ExpectedConditions.urlToBe(URL));
        }

        @Step  ("set user name")
        public void setUserName (String user){
            wait.until(ExpectedConditions.elementToBeClickable(userName));
            driver.findElement(userName).sendKeys(user);
        }

        @Step  ("set user password")
        public void setPassword (String pass){
            wait.until(ExpectedConditions.elementToBeClickable(password));
            driver.findElement(password).sendKeys(pass);

         }

        @Step  ("click button")
        public void setButton (){
            wait.until(ExpectedConditions.elementToBeClickable(button));
            driver.findElement(button).click();
        }

        @Step  ("login success")
        public void LoginSuccess (){
        wait.until(ExpectedConditions.elementToBeClickable(loggedIn));
        String account = driver.findElement(loggedIn).getText();
        if (account.equals("uyunia")){
            System.out.println("sukses, sudah login sebagai" + account);
        } else {
            throw new AssertionError("Login gagall" + account);
        }

        }

         public void LoginFailed (){

        }
}
