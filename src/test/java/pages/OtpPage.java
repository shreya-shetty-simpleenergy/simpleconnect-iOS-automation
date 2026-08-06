package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class OtpPage {

    IOSDriver driver;

    public OtpPage(IOSDriver driver) {
        this.driver = driver;
    }

    By header = AppiumBy.accessibilityId("Verify your\nmobile number");
    By description = AppiumBy.accessibilityId("Enter the OTP sent via SMS to");
    By phoneNumberText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`label MATCHES '.*[0-9]{10}.*'`]");
    By otpPlaceholder = AppiumBy.accessibilityId("-");
    By otpInputField = AppiumBy.className("XCUIElementTypeTextField");
    By retryInTimer = AppiumBy.iOSNsPredicateString("label CONTAINS 'Retry in'");
    By resendButton = AppiumBy.iOSNsPredicateString("label CONTAINS 'Resend'");
    By editLink = AppiumBy.accessibilityId("edit");
    By timeIcon = AppiumBy.accessibilityId("TimeIcon");
    By errorText = AppiumBy.iOSNsPredicateString("label CONTAINS[c] 'OTP verification failed' OR label CONTAINS[c] 'invalid' OR label CONTAINS[c] 'wrong' OR label CONTAINS[c] 'expired'");
    By backButton = AppiumBy.accessibilityId("Back");

    public boolean isLoaded() {
        return driver.findElement(header).isDisplayed();
    }

    public boolean isHeaderDisplayed() {
        return driver.findElement(header).isDisplayed();
    }

    public boolean isDescriptionDisplayed() {
        return driver.findElement(description).isDisplayed();
    }

    public int getOtpInputCount() {
        return driver.findElements(otpPlaceholder).size();
    }

    public boolean isRetryTimerDisplayed() {
        return driver.findElement(retryInTimer).isDisplayed();
    }

    public boolean isTimeIconDisplayed() {
        return driver.findElement(timeIcon).isDisplayed();
    }

    public boolean isResendVisible() {
        return !driver.findElements(resendButton).isEmpty();
    }

    public boolean isResendEnabled() {
        return isResendVisible() && driver.findElement(resendButton).isEnabled();
    }

    public void tapResend() {
        driver.findElement(resendButton).click();
    }

    public void enterOtp(String otp) {
        WebElement field = driver.findElement(otpInputField);
        field.clear();
        field.sendKeys(otp);
    }

    public String getOtpFieldValue(int index) {
        String value = driver.findElement(otpInputField).getAttribute("value");
        if (value == null || value.isEmpty() || index >= value.length()) {
            return "";
        }
        return String.valueOf(value.charAt(index));
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(errorText).isEmpty() && driver.findElement(errorText).isDisplayed();
    }

    public boolean isEditLinkVisible() {
        return driver.findElement(editLink).isDisplayed();
    }

    public void tapEditLink() {
        driver.findElement(editLink).click();
    }

    public boolean isPhoneNumberDisplayed(String phoneNumber) {
        List<WebElement> phoneTexts = driver.findElements(phoneNumberText);
        for (WebElement element : phoneTexts) {
            if (element.getText().contains(phoneNumber)) {
                return true;
            }
        }

        String lastFourDigits = phoneNumber.substring(phoneNumber.length() - 4);
        List<WebElement> allTexts = driver.findElements(AppiumBy.className("XCUIElementTypeStaticText"));
        for (WebElement element : allTexts) {
            String text = element.getText();
            if (text != null && (text.contains(phoneNumber) || text.contains(lastFourDigits))) {
                return true;
            }
        }
        return false;
    }

    public void tapBack() {
        if (!driver.findElements(backButton).isEmpty()) {
            driver.findElement(backButton).click();
        } else {
            driver.navigate().back();
        }
    }
}
