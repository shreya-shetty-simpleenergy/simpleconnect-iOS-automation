package base;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

import java.net.URL;
import java.time.Duration;

public class LoggedInBaseTest {

    protected IOSDriver driver;

    @BeforeClass
    public void setUp() throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setPlatformVersion(ConfigReader.get("platformVersion"))
                .setDeviceName(ConfigReader.get("deviceName"))
                .setAutomationName(ConfigReader.get("automationName"))
                .setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("newCommandTimeout", 240)))
                .setNoReset(true)
                .setShouldTerminateApp(false);

        if (!ConfigReader.get("app").isEmpty()) {
            options.setApp(ConfigReader.get("app"));
        }
        if (!ConfigReader.get("bundleId").isEmpty()) {
            options.setBundleId(ConfigReader.get("bundleId"));
        }
        if (!ConfigReader.get("udid").isEmpty()) {
            options.setUdid(ConfigReader.get("udid"));
        }

        driver = new IOSDriver(new URL(ConfigReader.get("appium.server.url")), options);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
