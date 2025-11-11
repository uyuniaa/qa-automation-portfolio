package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.internal.shadowed.jackson.databind.ser.Serializers;
import org.testng.annotations.Test;
import pages.*;

public class LogoutTest extends BaseTest {

    @Test(priority = 1)
    @Description("User Logout")
    public void UserCheckoutLogout() {
        LoginPage loginPage = new LoginPage(driver);
        LogoutPage logoutPage = new LogoutPage(driver);

        loginPage.setUser_name("standard_user");
        loginPage.setPass("secret_sauce");
        loginPage.setLogin_btn();

        logoutPage.setBtnThreeDots();
        logoutPage.setBtnLogout();
    }
}
