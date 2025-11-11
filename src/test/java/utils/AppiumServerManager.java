package utils;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

import java.io.File;

public class AppiumServerManager {
    private static AppiumDriverLocalService service;

    public static void startServer() {
        // Path ke Appium (pastikan Appium diinstal secara global)
        String appiumPath = "C:\\Users\\YuniaAmbarwati\\AppData\\Roaming\\npm\\node_modules\\appium"; // Sesuaikan dengan path Appium Anda
        File appiumJs = new File(appiumPath);

        // Build Appium Service
        AppiumServiceBuilder builder = new AppiumServiceBuilder()
                .withAppiumJS(appiumJs)
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                //.withArgument(GeneralServerFlag.BASEPATH, "/wd/hub") // Pastikan ini ada
                .withArgument(GeneralServerFlag.LOG_LEVEL, "info");

        // Start Appium Server
        service = AppiumDriverLocalService.buildService(builder);
        service.start();

        System.out.println("Appium Server started on: " + service.getUrl());
    }

    public static void stopServer() {
        if (service != null) {
            service.stop();
            System.out.println("Appium Server stopped.");
        }
    }
}