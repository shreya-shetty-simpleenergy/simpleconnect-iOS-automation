package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WarrantyPage {
    IOSDriver driver;
    WebDriverWait wait;

    public WarrantyPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    By warrantyCard = AppiumBy.xpath("//XCUIElementTypeScrollView[@name=\"garage_screen\"]/XCUIElementTypeOther[3]/XCUIElementTypeImage[@name=\"forwordArrow\"]");
    By warrantyHeaderText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"WARRANTY\"`][1]");
    By backButton = AppiumBy.accessibilityId("BackButton");
    By supportIcon = AppiumBy.accessibilityId("Support");
    By supportBackBtn = AppiumBy.accessibilityId("BackButton");
    By ctaBatteryToggle = AppiumBy.accessibilityId("Battery & Motor");
    By warrantyScreen = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeOther' AND name == 'warranty_screen'");

    By batteryAndMotorTab = AppiumBy.accessibilityId("Battery & Motor");

    By vehicleTab = AppiumBy.accessibilityId("Vehicle");

    By batteryAndMotorContainer = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeOther' AND name == 'notifications_important_toggle_button'");

    By vehicleContainer = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeOther' AND name == 'notifications_other_toggle_button'");

    By warrantyStatus = AppiumBy.accessibilityId("Active");

    By warrantyShieldIcon = AppiumBy.accessibilityId("TickIconWithShapeFilled");

    By warrantyTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Warranty'");

    By warrantySubtitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Valid until'");






    public void tapOnWarrantyCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(warrantyCard)).click();
    }
    public boolean isTitleTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warrantyHeaderText)).isDisplayed();
    }
    public boolean isBackButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(backButton)).isDisplayed();
    }
    public void tapBackButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(backButton)).click();
    }
    public boolean isSupportIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(supportIcon)).isDisplayed();
    }
    public void tapOnSupportIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(supportIcon)).click();
    }
    public void tapSupportBackButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(supportBackBtn)).click();
    }
    public boolean isCTAToggleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ctaBatteryToggle)).isDisplayed();
    }

    public boolean isBatteryAndMotorTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryAndMotorTab)).isDisplayed();
    }

    public void tapBatteryAndMotorTab() {
        wait.until(ExpectedConditions.elementToBeClickable(batteryAndMotorContainer)).click();
    }

    public boolean isVehicleTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleTab)).isDisplayed();
    }

    public void tapVehicleTab() {
        wait.until(ExpectedConditions.elementToBeClickable(vehicleContainer)).click();
    }

    public boolean isWarrantyStatusDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warrantyStatus)).isDisplayed();
    }

    public String getWarrantyStatus() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warrantyStatus)).getText();
    }

    public boolean isWarrantyShieldIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warrantyShieldIcon)).isDisplayed();
    }

    public String getWarrantyTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warrantyTitle)).getText();
    }

    public String getWarrantySubtitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warrantySubtitle)).getText();
    }

    public boolean isValidUntilDateDisplayed() {
        return getWarrantySubtitle().contains("Valid until");
    }

    public boolean isWarrantyDistanceDisplayed() {
        return getWarrantySubtitle().matches("(?is).*\\b[\\d,]+\\s*km\\b.*");
    }

    public boolean isWarrantyDateFormatCorrect() {
        return getWarrantySubtitle().matches(
                "(?s).*\\b[A-Z][a-z]{2} \\d{1,2}, \\d{4}\\b.*");
    }

    public boolean isWhicheverOccursFirstDisplayed() {
        return getWarrantySubtitle().toLowerCase().contains("whichever occurs first");
    }









}
