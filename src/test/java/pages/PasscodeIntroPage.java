package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;

public class PasscodeIntroPage {

    IOSDriver driver;

    public PasscodeIntroPage(IOSDriver driver) {
        this.driver = driver;
    }

    By header = AppiumBy.iOSNsPredicateString("label == 'Set your passcode'");
    By description = AppiumBy.iOSNsPredicateString("label CONTAINS 'passcode'");
    By enhancedProtectionTile = AppiumBy.iOSNsPredicateString("label CONTAINS 'Enhanced Protection'");
    By quickUnlockTile = AppiumBy.iOSNsPredicateString("label CONTAINS 'Quick Unlock'");
    By seamlessControlTile = AppiumBy.iOSNsPredicateString("label CONTAINS 'Seamless Control'");
    By infoText = AppiumBy.iOSNsPredicateString("label CONTAINS '4-digit' OR label CONTAINS 'secure'");
    By continueButton = AppiumBy.accessibilityId("Continue");
    By backButton = AppiumBy.accessibilityId("Back");

    public boolean isLoaded() {
        return !driver.findElements(header).isEmpty() && driver.findElement(header).isDisplayed();
    }

    public boolean isHeaderDisplayed() {
        return driver.findElement(header).isDisplayed();
    }

    public boolean isDescriptionDisplayed() {
        return driver.findElement(description).isDisplayed();
    }

    public boolean areInfoTilesDisplayed() {
        return driver.findElement(enhancedProtectionTile).isDisplayed()
                && driver.findElement(quickUnlockTile).isDisplayed()
                && driver.findElement(seamlessControlTile).isDisplayed();
    }

    public boolean isInfoTextDisplayed() {
        return driver.findElement(infoText).isDisplayed();
    }

    public boolean isContinueClickable() {
        return driver.findElement(continueButton).isEnabled();
    }

    public void tapContinue() {
        driver.findElement(continueButton).click();
    }

    public void tapBack() {
        driver.findElement(backButton).click();
    }
}
