package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;

public class EmergencyContactPage {

    IOSDriver driver;

    public EmergencyContactPage(IOSDriver driver) {
        this.driver = driver;
    }

    By header = AppiumBy.iOSNsPredicateString("label CONTAINS 'Add emergency contact'");
    By description = AppiumBy.iOSNsPredicateString("label CONTAINS 'emergency contact'");
    By nameField = AppiumBy.accessibilityId("ercNameInput");
    By mobileField = AppiumBy.accessibilityId("ercMobileInput");
    By contactIcon = AppiumBy.accessibilityId("ContactPicker");
    By continueButton = AppiumBy.accessibilityId("Continue");
    By backButton = AppiumBy.accessibilityId("Back");
    By stepIndicator = AppiumBy.accessibilityId("StepIndicator");
    By errorText = AppiumBy.iOSNsPredicateString("label CONTAINS 'invalid' OR label CONTAINS 'same as'");

    public boolean isLoaded() {
        return !driver.findElements(header).isEmpty() && driver.findElement(header).isDisplayed();
    }

    public boolean isHeaderDisplayed() {
        return driver.findElement(header).isDisplayed();
    }

    public boolean isDescriptionDisplayed() {
        return driver.findElement(description).isDisplayed();
    }

    public boolean isNameFieldDisplayed() {
        return driver.findElement(nameField).isDisplayed();
    }

    public boolean isMobileFieldDisplayed() {
        return driver.findElement(mobileField).isDisplayed();
    }

    public boolean isStepIndicatorDisplayed() {
        return driver.findElement(stepIndicator).isDisplayed();
    }

    public void enterName(String name) {
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterMobile(String mobile) {
        driver.findElement(mobileField).clear();
        driver.findElement(mobileField).sendKeys(mobile);
    }

    public String getNameValue() {
        return driver.findElement(nameField).getAttribute("value");
    }

    public String getMobileValue() {
        return driver.findElement(mobileField).getAttribute("value");
    }

    public boolean isContactIconDisplayed() {
        return driver.findElement(contactIcon).isDisplayed();
    }

    public void tapContactIcon() {
        driver.findElement(contactIcon).click();
    }

    public void allowContactsPermission() {
        By allowButton = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton' AND (label == 'Allow' OR label == 'OK' OR name == 'Allow')");
        if (!driver.findElements(allowButton).isEmpty()) {
            driver.findElement(allowButton).click();
        }
    }

    public void denyContactsPermission() {
        By denyButton = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton' AND (label == 'Don\\'t Allow' OR label == 'Not Now' OR name == 'Don\\'t Allow')");
        if (!driver.findElements(denyButton).isEmpty()) {
            driver.findElement(denyButton).click();
        }
    }

    public boolean isContinueEnabled() {
        return driver.findElement(continueButton).isEnabled();
    }

    public boolean isContinueVisible() {
        return driver.findElement(continueButton).isDisplayed();
    }

    public void tapContinue() {
        driver.findElement(continueButton).click();
    }

    public void tapBack() {
        driver.findElement(backButton).click();
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(errorText).isEmpty() && driver.findElement(errorText).isDisplayed();
    }
}
