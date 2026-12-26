package base;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.simpleenergy.AutomationClient;
import org.simpleenergy.config.AutomationConfig;
import org.simpleenergy.model.EmailNotificationRequest;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

import java.net.URL;
import java.time.Duration;
import java.util.List;

public class LoggedInBaseTest {

    protected IOSDriver driver;

//    private final AutomationConfig config =
//            AutomationConfig.builder()
//                    .baseUrl("https://unmoving-uncaring-playlist.ngrok-free.dev")
//                    .apiKey("tp_live_x1VXp6Ce+OIlSzd56Gh10Czn9mPYWW7nNmBJkcAIrBU=")
//                    .batchSize(50)
//                    .build();
//    private final AutomationClient automationClient = new AutomationClient(config);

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

//        automationClient.sendEmail(
//                EmailNotificationRequest.builder()
//                        .recipients(List.of("shreya.shetty@simpleenergy.in"))
//                        .projectName("simpleconnectios")
//                        .platform("iOS")
//                        .environment("stage")
//                        .duration("00:00")
//                        .totalTests(1)
//                        .passedTests(1)
//                        .failedTests(0)
//                        .skippedTests(0)
//                        .build());
//        System.out.println("Executed after suite ");
    }
}
