package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PasscodePage {

    private final IOSDriver driver;
    private final WebDriverWait wait;

    public PasscodePage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ==================== My Garage Locators (TC_001 - TC_005) ====================

    By accountSectionIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'AccountSectionIcon' OR name CONTAINS[c] 'garage' " +
                    "OR label CONTAINS[c] 'garage' OR name CONTAINS[c] 'settings' OR label CONTAINS[c] 'settings')"
    );

    By myGarageToolbarTitle = AppiumBy.accessibilityId("garage_toolbar_title_label");

    By liveLocationEmergencyCard = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND name == 'Live Location / Emergency'"
    );

    By passcodeCard = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND name == 'Passcode'"
    );

    By passcodeCardLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND name == 'Passcode'"
    );

    By passcodeCardIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND name == 'UnlockIcon'"
    );

    By passcodeCardForwardArrow = AppiumBy.xpath(
            "//XCUIElementTypeButton[@name='Passcode']//XCUIElementTypeImage[@name='forwordArrow']"
    );

    // ==================== Enter Passcode Locators (TC_006 - TC_028) ====================

    By enterPasscodeTitle = AppiumBy.accessibilityId("passcode_auth_enter_title_label");
    By enterPasscodeSubtitle = AppiumBy.accessibilityId("passcode_auth_enter_subtitle_label");
    By backButtonWhite = AppiumBy.accessibilityId("BackArrowWhite");

    By hiddenTextField = AppiumBy.xpath(
            "//XCUIElementTypeOther[@name='passcode_auth_enter_hidden_text_field']//XCUIElementTypeTextField"
    );

    By digit0 = AppiumBy.accessibilityId("passcode_auth_enter_digit_0");
    By digit1 = AppiumBy.accessibilityId("passcode_auth_enter_digit_1");
    By digit2 = AppiumBy.accessibilityId("passcode_auth_enter_digit_2");
    By digit3 = AppiumBy.accessibilityId("passcode_auth_enter_digit_3");

    By numericKeyboard = AppiumBy.className("XCUIElementTypeKeyboard");

    By passcodeMatchedText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Passcode matched'"
    );

    By invalidAttempt1Text = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Attempt 1/3'"
    );

    By invalidAttempt2Text = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Attempt 2/3'"
    );

    By tempLockedText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'temporarily locked'"
    );

    // ==================== Forgot Passcode / Verify OTP Locators (TC_029 - TC_056) ====================

    By forgotPasscodeButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Forgot passcode' OR name CONTAINS[c] 'forgot')"
    );

    By verifySharedOtpTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Verify the shared OTP'"
    );

    By verifySharedOtpSubtitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'We have shared a 4-digit OTP'"
    );

    By resendOtpButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Resend OTP' OR name CONTAINS[c] 'Resend')"
    );

    By verifyingText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Verifying'"
    );

    By otpVerifiedText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'OTP Verified'"
    );

    By invalidOtpError = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Invalid or expired OTP'"
    );

    By timerText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label MATCHES '.*\\\\d{1,2}:\\\\d{2}.*'"
    );

    // ==================== Set New / Confirm Passcode Locators (TC_057 - TC_071) ====================

    By setNewPasscodeTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Set new passcode'"
    );

    By continueButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND label == 'Continue'"
    );

    By confirmPasscodeTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Confirm passcode'"
    );

    By confirmPasscodeSubtitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Re-enter your 4-digit passcode'"
    );

    By confirmButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND label == 'Confirm'"
    );

    // ==================== Confirm Passcode Errors & Success (TC_072 - TC_080) ====================

    By passcodeMustMatchError = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Passcode must match'"
    );

    By sameAsOldPasscodeError = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'cannot be the same as the old passcode'"
    );

    By passcodeSetSuccessTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Passcode set successfully'"
    );

    By passcodeSetSuccessSubtitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Your new passcode is now active'"
    );

    By newPasscodeCardLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'NEW PASSCODE'"
    );

    By doneButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND label == 'Done'"
    );

    // ==================== Passcode Lock Screen (TC_084 - TC_100) ====================

    By passcodeLockTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Passcode Lock'"
    );

    By passcodeLockSubtitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'default phone lock'"
    );

    By documentsLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Documents'"
    );

    By otaUpdatesLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'OTA Updates'"
    );

    By incognitoLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Incognito'"
    );

    By lockSwitches = AppiumBy.className("XCUIElementTypeSwitch");

    By resetPasscodeButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND label CONTAINS[c] 'Reset passcode'"
    );

    // ==================== Reset Passcode Screen (TC_101 - TC_128) ====================

    By resetPasscodeTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Reset passcode'"
    );

    By passcodeResetSuccessTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Passcode reset successfully'"
    );

    By successTickIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND (name CONTAINS[c] 'tick' OR name CONTAINS[c] 'check' OR name CONTAINS[c] 'success')"
    );

    // ==================== Navigation & My Garage Helpers ====================

    public boolean isOnEnterPasscodeScreen() {
        return !driver.findElements(enterPasscodeTitle).isEmpty();
    }

    public boolean isOnMyGarageScreen() {
        return !driver.findElements(myGarageToolbarTitle).isEmpty()
                || !driver.findElements(passcodeCard).isEmpty();
    }

    public void navigateToMyGarage() {
        if (isOnMyGarageScreen()) {
            return;
        }
        if (isOnEnterPasscodeScreen() && !driver.findElements(backButtonWhite).isEmpty()) {
            driver.findElements(backButtonWhite).get(0).click();
            if (isOnMyGarageScreen()) {
                return;
            }
        }
        wait.until(ExpectedConditions.elementToBeClickable(accountSectionIcon)).click();
    }

    public void scrollToPasscodeCardInGarage() {
        navigateToMyGarage();
        for (int i = 0; i < 4; i++) {
            List<WebElement> cards = driver.findElements(passcodeCard);
            if (!cards.isEmpty() && cards.get(0).isDisplayed()) {
                return;
            }
            Dimension size = driver.manage().window().getSize();
            Map<String, Object> params = new HashMap<>();
            params.put("duration", 0.3);
            params.put("fromX", size.width / 2);
            params.put("fromY", (int) (size.height * 0.78));
            params.put("toX", size.width / 2);
            params.put("toY", (int) (size.height * 0.30));
            driver.executeScript("mobile: dragFromToForDuration", params);
        }
    }

    public boolean isPasscodeBelowLiveLocationEmergency() {
        scrollToPasscodeCardInGarage();
        int emergencyY = driver.findElement(liveLocationEmergencyCard).getLocation().getY();
        int passcodeY = driver.findElement(passcodeCard).getLocation().getY();
        return passcodeY > emergencyY;
    }

    public boolean isPasscodeCardVisibleAndClickable() {
        scrollToPasscodeCardInGarage();
        WebElement card = wait.until(ExpectedConditions.visibilityOfElementLocated(passcodeCard));
        return card.isDisplayed() && card.isEnabled();
    }

    public boolean isPasscodeIconDisplayed() {
        scrollToPasscodeCardInGarage();
        return !driver.findElements(passcodeCardIcon).isEmpty();
    }

    public boolean isPasscodeForwardArrowDisplayed() {
        scrollToPasscodeCardInGarage();
        return !driver.findElements(passcodeCardForwardArrow).isEmpty();
    }

    public void tapPasscodeCard() {
        scrollToPasscodeCardInGarage();
        wait.until(ExpectedConditions.elementToBeClickable(passcodeCard)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(enterPasscodeTitle));
    }

    public void openEnterPasscodeScreen() {
        if (isOnEnterPasscodeScreen()) {
            return;
        }
        tapPasscodeCard();
    }

    // ==================== Enter Passcode Helpers ====================

    public String getEnterPasscodeTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(enterPasscodeTitle)).getText().trim();
    }

    public String getEnterPasscodeSubtitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(enterPasscodeSubtitle)).getText().trim();
    }

    public boolean isBackIconVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(backButtonWhite));
        return btn.isDisplayed() && btn.isEnabled();
    }

    public void tapBackIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(backButtonWhite)).click();
    }

    public boolean areFourDigitFieldsDisplayed() {
        return !driver.findElements(digit0).isEmpty()
                && !driver.findElements(digit1).isEmpty()
                && !driver.findElements(digit2).isEmpty()
                && !driver.findElements(digit3).isEmpty();
    }

    public void tapPasscodeInputField() {
        wait.until(ExpectedConditions.elementToBeClickable(hiddenTextField)).click();
    }

    public boolean isNumericKeyboardDisplayed() {
        return !driver.findElements(numericKeyboard).isEmpty();
    }

    public void enterPasscode(String code) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(hiddenTextField));
        field.click();
        field.sendKeys(code);
    }

    public String getEnteredDigitsCombined() {
        return driver.findElement(digit0).getText()
                + driver.findElement(digit1).getText()
                + driver.findElement(digit2).getText()
                + driver.findElement(digit3).getText();
    }

    public void clearPasscodeField() {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(hiddenTextField));
        field.clear();
    }

    public boolean isPasscodeMatchedDisplayed() {
        return !driver.findElements(passcodeMatchedText).isEmpty();
    }

    public boolean isInvalidAttempt1Displayed() {
        return !driver.findElements(invalidAttempt1Text).isEmpty();
    }

    public boolean isInvalidAttempt2Displayed() {
        return !driver.findElements(invalidAttempt2Text).isEmpty();
    }

    public boolean isTempLockedDisplayed() {
        return !driver.findElements(tempLockedText).isEmpty();
    }

    // ==================== Forgot Passcode / Verify OTP Helpers ====================

    public boolean isForgotPasscodeButtonVisibleAndClickable() {
        List<WebElement> btns = driver.findElements(forgotPasscodeButton);
        return !btns.isEmpty() && btns.get(0).isDisplayed() && btns.get(0).isEnabled();
    }

    public void tapForgotPasscode() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasscodeButton)).click();
    }

    public boolean isVerifySharedOtpScreenDisplayed() {
        return !driver.findElements(verifySharedOtpTitle).isEmpty();
    }

    public boolean isVerifySharedOtpSubtitleDisplayed() {
        return !driver.findElements(verifySharedOtpSubtitle).isEmpty();
    }

    public boolean isTimerDisplayed() {
        return !driver.findElements(timerText).isEmpty();
    }

    public boolean isResendOtpDisplayed() {
        return !driver.findElements(resendOtpButton).isEmpty();
    }

    public void tapResendOtp() {
        wait.until(ExpectedConditions.elementToBeClickable(resendOtpButton)).click();
    }

    public boolean isInvalidOtpErrorDisplayed() {
        return !driver.findElements(invalidOtpError).isEmpty();
    }

    public boolean isVerifyingTextDisplayed() {
        return !driver.findElements(verifyingText).isEmpty();
    }

    public boolean isOtpVerifiedDisplayed() {
        return !driver.findElements(otpVerifiedText).isEmpty();
    }

    // ==================== Set New / Confirm Passcode Helpers ====================

    public boolean isSetNewPasscodeScreenDisplayed() {
        return !driver.findElements(setNewPasscodeTitle).isEmpty();
    }

    public void tapContinueButton() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public boolean isConfirmPasscodeScreenDisplayed() {
        return !driver.findElements(confirmPasscodeTitle).isEmpty();
    }

    public boolean isConfirmPasscodeSubtitleDisplayed() {
        return !driver.findElements(confirmPasscodeSubtitle).isEmpty();
    }

    public boolean isConfirmButtonDisplayed() {
        return !driver.findElements(confirmButton).isEmpty();
    }

    // ==================== Helper Methods (TC_072 - TC_128) ====================

    public void tapConfirmButton() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }

    public boolean isPasscodeMustMatchErrorDisplayed() {
        return !driver.findElements(passcodeMustMatchError).isEmpty();
    }

    public boolean isSameAsOldPasscodeErrorDisplayed() {
        return !driver.findElements(sameAsOldPasscodeError).isEmpty();
    }

    public boolean isPasscodeSetSuccessScreenDisplayed() {
        return !driver.findElements(passcodeSetSuccessTitle).isEmpty();
    }

    public boolean isPasscodeSetSuccessSubtitleDisplayed() {
        return !driver.findElements(passcodeSetSuccessSubtitle).isEmpty();
    }

    public boolean isNewPasscodeCardDisplayed() {
        return !driver.findElements(newPasscodeCardLabel).isEmpty();
    }

    public boolean isDoneButtonVisibleAndClickable() {
        List<WebElement> btns = driver.findElements(doneButton);
        return !btns.isEmpty() && btns.get(0).isDisplayed() && btns.get(0).isEnabled();
    }

    public void tapDoneButton() {
        wait.until(ExpectedConditions.elementToBeClickable(doneButton)).click();
    }

    public boolean isPasscodeLockScreenDisplayed() {
        return !driver.findElements(passcodeLockTitle).isEmpty();
    }

    public boolean isPasscodeLockSubtitleDisplayed() {
        return !driver.findElements(passcodeLockSubtitle).isEmpty();
    }

    public boolean areAllThreeLockFieldsDisplayed() {
        return !driver.findElements(documentsLabel).isEmpty()
                && !driver.findElements(otaUpdatesLabel).isEmpty()
                && !driver.findElements(incognitoLabel).isEmpty();
    }

    public int getToggleSwitchCount() {
        return driver.findElements(lockSwitches).size();
    }

    public void toggleSwitchByIndex(int index) {
        List<WebElement> switches = driver.findElements(lockSwitches);
        switches.get(index).click();
    }

    public String getSwitchValueByIndex(int index) {
        return driver.findElements(lockSwitches).get(index).getAttribute("value");
    }

    public boolean isResetPasscodeButtonVisibleAndClickable() {
        List<WebElement> btns = driver.findElements(resetPasscodeButton);
        return !btns.isEmpty() && btns.get(0).isDisplayed() && btns.get(0).isEnabled();
    }

    public void tapResetPasscodeButton() {
        wait.until(ExpectedConditions.elementToBeClickable(resetPasscodeButton)).click();
    }

    public boolean isResetPasscodeScreenDisplayed() {
        return !driver.findElements(resetPasscodeTitle).isEmpty();
    }

    public boolean isPasscodeResetSuccessScreenDisplayed() {
        return !driver.findElements(passcodeResetSuccessTitle).isEmpty();
    }

    public boolean isSuccessTickIconDisplayed() {
        return !driver.findElements(successTickIcon).isEmpty();
    }

    public void minimizeAndRestoreApp(int seconds) {
        driver.runAppInBackground(Duration.ofSeconds(seconds));
    }

    public void rapidTapPasscodeField(int taps) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(hiddenTextField));
        for (int i = 0; i < taps; i++) {
            field.click();
        }
    }

    public void terminateAndRelaunchApp() {
        String bundleId = "com.sepl.ios";
        driver.terminateApp(bundleId);
        driver.activateApp(bundleId);
    }



}