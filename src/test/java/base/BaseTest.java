package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.OutputType;
import org.simpleenergy.AutomationClient;
import org.simpleenergy.config.AutomationConfig;
import org.simpleenergy.model.EmailNotificationRequest;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utils.ConfigReader;
import utils.ExtentManager;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BaseTest {

    protected IOSDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;

    private final AutomationConfig config =
            AutomationConfig.builder()
                    .baseUrl("https://unmoving-uncaring-playlist.ngrok-free.dev")
                    .apiKey("tp_live_x1VXp6Ce+OIlSzd56Gh10Czn9mPYWW7nNmBJkcAIrBU=")
                    .batchSize(50)
                    .build();
    private final AutomationClient automationClient = new AutomationClient(config);

    @BeforeSuite
    public void beforeSuite() {
        extent = ExtentManager.getInstance();
        automationClient.sendEmail(
                EmailNotificationRequest.builder()
                        .recipients(List.of("shreya.shetty@simpleenergy.in"))
                        .projectName("simpleconnectios")
                        .platform("iOS")
                        .environment("stage")
                        .duration("00:00")
                        .totalTests(1)
                        .passedTests(1)
                        .failedTests(0)
                        .skippedTests(0)
                        .build());
        System.out.println("Executed after suite ");
    }



    @BeforeMethod
    public void setUp() throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions()
                .setPlatformVersion(ConfigReader.get("platformVersion"))
                .setDeviceName(ConfigReader.get("deviceName"))
                .setAutomationName(ConfigReader.get("automationName"))
                .setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("newCommandTimeout", 240)))
                .setNoReset(false)
                .setShouldTerminateApp(true);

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

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (test != null && driver != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                test.fail(result.getThrowable());
                try {
                    String base64Screenshot = driver.getScreenshotAs(OutputType.BASE64);
                    test.addScreenCaptureFromBase64String(base64Screenshot, result.getName());
                } catch (Exception ignored) {
                }
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                test.pass("Test passed");
            }
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        ExtentManager.flushAll();

    }
}
