package base;

import org.openqa.selenium.WebDriver;
import page.LoginPage;

public class CommonSteps {
    WebDriver driver;

    public CommonSteps(WebDriver driver){
        this.driver = driver;
    }

    public void loginToDashboard(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLogin();
        loginPage.setUserName("uni@gmail.com");
        loginPage.setPassword("uyun123");
        loginPage.setButton();
        loginPage.LoginSuccess();
    }
}
