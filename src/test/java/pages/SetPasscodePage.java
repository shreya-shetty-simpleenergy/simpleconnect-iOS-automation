package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SetPasscodePage {

    IOSDriver driver;

    public SetPasscodePage(IOSDriver driver) {
        this.driver = driver;
    }

    By header = AppiumBy.iOSNsPredicateString("label == 'Set scooter passcode' OR label == 'Confirm passcode'");
    By description = AppiumBy.iOSNsPredicateString("label CONTAINS '4-digit' OR label CONTAINS 'confirm'");
    By pinFields = AppiumBy.iOSClassChain("**/XCUIElementTypeSecureTextField");
    By successText = AppiumBy.iOSNsPredicateString("label CONTAINS 'Passcode set successfully' OR label CONTAINS 'success'");
    By successIcon = AppiumBy.accessibilityId("SuccessIcon");
    By passcodeCard = AppiumBy.iOSNsPredicateString("label CONTAINS 'New Passcode'");
    By doneButton = AppiumBy.accessibilityId("Done");
    By mismatchError = AppiumBy.iOSNsPredicateString("label CONTAINS 'does not match' OR label CONTAINS 'try again'");

    public boolean isHeaderDisplayed() {
        return driver.findElement(header).isDisplayed();
    }

    public boolean isDescriptionDisplayed() {
        return driver.findElement(description).isDisplayed();
    }

    public int getPinFieldCount() {
        return driver.findElements(pinFields).size();
    }

    public void enterPasscode(String passcode) {
        List<WebElement> fields = driver.findElements(pinFields);
        for (WebElement field : fields) {
            field.clear();
        }
        for (int i = 0; i < passcode.length() && i < fields.size(); i++) {
            fields.get(i).sendKeys(String.valueOf(passcode.charAt(i)));
        }
    }

    public boolean isMismatchErrorDisplayed() {
        return !driver.findElements(mismatchError).isEmpty() && driver.findElement(mismatchError).isDisplayed();
    }

    public boolean isSuccessTextDisplayed() {
        return !driver.findElements(successText).isEmpty() && driver.findElement(successText).isDisplayed();
    }

    public boolean isSuccessIconDisplayed() {
        return driver.findElement(successIcon).isDisplayed();
    }

    public boolean isPasscodeCardDisplayed() {
        return driver.findElement(passcodeCard).isDisplayed();
    }

    public boolean isDoneButtonVisible() {
        return driver.findElement(doneButton).isDisplayed();
    }

    public void tapDone() {
        driver.findElement(doneButton).click();
    }
}
