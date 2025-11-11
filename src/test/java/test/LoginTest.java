package test;

import jdk.jfr.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import page.LoginPage;

public class LoginTest {
    WebDriver driver = new ChromeDriver();

    public static void main(String[] args) {
        LoginTest lt = new LoginTest();
        lt.validLoginTest();
    }

    @Test
    @Description("Berhasil login")
    public void validLoginTest (){
        LoginPage masuk = new LoginPage(driver);
        masuk.navigateToLogin();
        masuk.setUserName("uni@gmail.com");
        masuk.setPassword("uyun123");
        masuk.setButton();
        masuk.LoginSuccess();
    }
}
