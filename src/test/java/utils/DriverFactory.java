package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {

    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        if (driver == null) {
            try {
                DesiredCapabilities caps = new DesiredCapabilities();
                caps.setCapability("platformName", "Android");
                caps.setCapability("automationName", "UiAutomator2");
                caps.setCapability("deviceName", "Android Emulator");
                caps.setCapability("appPackage", "com.shoppingcart.demo");
                caps.setCapability("appActivity", "com.shoppingcart.demo.MainActivity");
                caps.setCapability("noReset", true);

                driver = new AndroidDriver(
                        new URL("http://127.0.0.1:4723/wd/hub"),
                        caps
                );

            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        return driver;
    }
}
