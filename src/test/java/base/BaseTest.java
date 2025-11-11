package base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;

import utils.AppiumServerManager;

public class BaseTest {
    protected AppiumDriver driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {

        AppiumServerManager.startServer();

        UiAutomator2Options options = new UiAutomator2Options();
        options.setUdid("73f2a8fc");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.swaglabsmobileapp");
        options.setAppActivity(".MainActivity");


        URL appiumServer = new URL("http://127.0.0.1:4723");

        driver = new AndroidDriver(appiumServer, options);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        AppiumServerManager.stopServer();
    }
}