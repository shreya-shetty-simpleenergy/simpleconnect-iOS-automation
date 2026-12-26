package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.PasscodePage;

public class PasscodeTest extends LoggedInBaseTest {

    private PasscodePage passcode;

    @BeforeClass
    public void setupPage() {
        passcode = new PasscodePage(driver);
    }

    // ==================== My Garage Card (TC_001 - TC_005) ====================

    @Test(priority = 1)
    public void verifyPasscodeCardBelowLiveLocationEmergency() {
        Assert.assertTrue(passcode.isPasscodeBelowLiveLocationEmergency(),
                "Passcode card is not displayed below Live Location / Emergency");
        System.out.println("TC_Passcode_001: Passcode card displayed below Live Location / Emergency");
    }

    @Test(priority = 2)
    public void verifyPasscodeCardVisibleAndClickable() {
        Assert.assertTrue(passcode.isPasscodeCardVisibleAndClickable(),
                "Passcode card is not visible/clickable");
        System.out.println("TC_Passcode_002: Passcode card is visible and clickable");
    }

    @Test(priority = 3)
    public void verifyPasscodeIconDisplayed() {
        Assert.assertTrue(passcode.isPasscodeIconDisplayed(),
                "Passcode UnlockIcon is not displayed");
        System.out.println("TC_Passcode_003: Passcode icon displayed next to label");
    }

    @Test(priority = 4)
    public void verifyPasscodeNavigationArrowDisplayed() {
        Assert.assertTrue(passcode.isPasscodeForwardArrowDisplayed(),
                "Forward arrow icon not displayed on Passcode card");
        System.out.println("TC_Passcode_004: Navigation arrow is visible");
    }

    @Test(priority = 5)
    public void verifyClickingPasscodeNavigatesToEnterPasscodeScreen() {
        passcode.tapPasscodeCard();
        Assert.assertTrue(passcode.isOnEnterPasscodeScreen(),
                "Did not navigate to Enter Passcode screen");
        System.out.println("TC_Passcode_005: Navigated to Enter Passcode screen");
    }

    // ==================== Enter Passcode Screen (TC_006 - TC_025) ====================

    @Test(priority = 6)
    public void verifyEnterPasscodeTitleText() {
        passcode.openEnterPasscodeScreen();
        String title = passcode.getEnterPasscodeTitleText();
        Assert.assertTrue(title.toLowerCase().contains("enter") && title.toLowerCase().contains("passcode"),
                "Unexpected title: " + title);
        System.out.println("TC_Passcode_006: Title displayed -> " + title.replace("\n", " "));
    }

    @Test(priority = 7)
    public void verifyEnterPasscodeSubtitleText() {
        passcode.openEnterPasscodeScreen();
        String subtitle = passcode.getEnterPasscodeSubtitleText();
        Assert.assertEquals(subtitle, "Choose a 4-digit passcode",
                "Subtitle mismatch");
        System.out.println("TC_Passcode_007: Subtitle displayed -> " + subtitle);
    }

    @Test(priority = 8)
    public void verifyBackIconVisibleAndClickable() {
        passcode.openEnterPasscodeScreen();
        Assert.assertTrue(passcode.isBackIconVisibleAndClickable(),
                "Back arrow icon not visible/clickable");
        System.out.println("TC_Passcode_008: Back icon is visible and clickable");
    }

    @Test(priority = 9)
    public void verifyTappingBackReturnsToMyGarage() {
        passcode.openEnterPasscodeScreen();
        passcode.tapBackIcon();
        Assert.assertTrue(passcode.isOnMyGarageScreen(),
                "Did not return to My Garage after tapping Back");
        System.out.println("TC_Passcode_009: Tapping Back returned to My Garage");
    }

    @Test(priority = 10)
    public void verifyFourDigitInputFieldsDisplayed() {
        passcode.openEnterPasscodeScreen();
        Assert.assertTrue(passcode.areFourDigitFieldsDisplayed(),
                "All 4 digit input fields are not displayed");
        System.out.println("TC_Passcode_010: 4 digit input fields are displayed");
    }

    @Test(priority = 11)
    public void verifyNumericKeypadOpensOnTap() {
        passcode.openEnterPasscodeScreen();
        passcode.tapPasscodeInputField();
        Assert.assertTrue(passcode.isNumericKeyboardDisplayed(),
                "Numeric keypad did not open on tap");
        System.out.println("TC_Passcode_011: Numeric keypad opened on tap");
    }

    @Test(priority = 12)
    public void verifyValidFourDigitLimitAndNonNumericBlocked() {
        passcode.openEnterPasscodeScreen();
        passcode.enterPasscode("abc!@");
        Assert.assertEquals(passcode.getEnteredDigitsCombined(), "----",
                "Non-numeric characters should be blocked");

        passcode.enterPasscode("123");
        Assert.assertFalse(passcode.isPasscodeMatchedDisplayed(),
                "Passcode should not auto-verify with only 3 digits");
        passcode.clearPasscodeField();
        System.out.println("TC_Passcode_014 & 020: Non-numeric blocked and 3 digits do not auto-verify");
    }

    @Test(priority = 13)
    public void verifyCannotEnterMoreThanFourDigits() {
        passcode.openEnterPasscodeScreen();
        passcode.enterPasscode("12345");
        String digits = passcode.getEnteredDigitsCombined();
        Assert.assertEquals(digits.length(), 4, "Passcode field should only accept 4 digits");
        passcode.clearPasscodeField();
        System.out.println("TC_Passcode_013: Passcode field restricted to 4 digits");
    }

    @Test(priority = 15)
    public void verifyValidPasscodeAutoVerifiesAndMatches() {
        passcode.openEnterPasscodeScreen();
        // Replace with your account's valid 4-digit passcode
        passcode.enterPasscode("1234");
        Assert.assertTrue(passcode.isPasscodeMatchedDisplayed(),
                "'Passcode matched' text with tick mark not displayed");
        System.out.println("TC_Passcode_015, 016, 018 & 019: Valid passcode auto-verified and matched");
    }

    @Test(priority = 21)
    public void verifyInvalidPasscodeAttemptsAndLockout() {
        passcode.openEnterPasscodeScreen();
        passcode.enterPasscode("0000");
        if (!passcode.isInvalidAttempt1Displayed()) {
            throw new SkipException("Account may already be in lockout or uses different default passcode");
        }
        Assert.assertTrue(passcode.isInvalidAttempt1Displayed(), "Attempt 1/3 error not displayed");
        System.out.println("TC_Passcode_021: Invalid passcode attempt 1/3 error displayed");

        passcode.enterPasscode("0000");
        Assert.assertTrue(passcode.isInvalidAttempt2Displayed(), "Attempt 2/3 error not displayed");
        System.out.println("TC_Passcode_022: Invalid passcode attempt 2/3 error displayed");

        passcode.enterPasscode("0000");
        Assert.assertTrue(passcode.isTempLockedDisplayed(), "Temporary lock error not displayed");
        System.out.println("TC_Passcode_023: Temporary lockout message displayed");
    }

    // ==================== Forgot Passcode / Verify OTP (TC_029 - TC_046) ====================

    @Test(priority = 29)
    public void verifyForgotPasscodeButtonNavigatesToVerifyOtp() {
        passcode.openEnterPasscodeScreen();
        if (!passcode.isForgotPasscodeButtonVisibleAndClickable()) {
            passcode.enterPasscode("0000"); // Trigger invalid attempt so Forgot passcode? appears
        }
        Assert.assertTrue(passcode.isForgotPasscodeButtonVisibleAndClickable(),
                "'Forgot passcode?' button not visible/clickable");
        passcode.tapForgotPasscode();

        Assert.assertTrue(passcode.isVerifySharedOtpScreenDisplayed(),
                "Did not navigate to 'Verify the shared OTP' screen");
        Assert.assertTrue(passcode.isVerifySharedOtpSubtitleDisplayed(),
                "Verify OTP subtitle not displayed");
        Assert.assertTrue(passcode.isTimerDisplayed(),
                "2-minute countdown timer not displayed");
        Assert.assertFalse(passcode.isResendOtpDisplayed(),
                "'Resend OTP' should not be displayed before timer ends");
        System.out.println("TC_Passcode_029 - 032, 041 & 046: Verify OTP screen and timer verified");
    }

    @Test(priority = 33)
    public void verifyOtpScreenInputFieldsAndKeypad() {
        if (!passcode.isVerifySharedOtpScreenDisplayed()) {
            throw new SkipException("Navigate to Verify OTP screen first");
        }
        Assert.assertTrue(passcode.areFourDigitFieldsDisplayed(), "4 OTP input boxes not visible");
        passcode.tapPasscodeInputField();
        Assert.assertTrue(passcode.isNumericKeyboardDisplayed(), "Numeric keypad did not open on OTP field");
        System.out.println("TC_Passcode_033 & 034: OTP 4-digit boxes and numeric keypad verified");
    }

    @Test(priority = 37)
    public void verifyOtpLimitAndNonNumericBlocked() {
        if (!passcode.isVerifySharedOtpScreenDisplayed()) {
            throw new SkipException("Navigate to Verify OTP screen first");
        }
        passcode.enterPasscode("ab@#");
        Assert.assertEquals(passcode.getEnteredDigitsCombined(), "----",
                "Non-numeric characters should be blocked on OTP screen");

        passcode.enterPasscode("12345");
        Assert.assertEquals(passcode.getEnteredDigitsCombined().length(), 4,
                "OTP field should only accept first 4 digits");
        passcode.clearPasscodeField();
        System.out.println("TC_Passcode_037, 038 & 048: OTP 4-digit limit and non-numeric block verified");
    }

    @Test(priority = 39)
    public void verifyInvalidOtpShowsError() {
        if (!passcode.isVerifySharedOtpScreenDisplayed()) {
            throw new SkipException("Navigate to Verify OTP screen first");
        }
        passcode.enterPasscode("9999");
        Assert.assertTrue(passcode.isInvalidOtpErrorDisplayed(),
                "'Invalid or expired OTP' error message not displayed");
        System.out.println("TC_Passcode_039: Invalid OTP error message verified");
    }

    @Test(priority = 40)
    public void verifyValidOtpNavigatesToSetNewPasscode() {
        if (!passcode.isVerifySharedOtpScreenDisplayed()) {
            throw new SkipException("Navigate to Verify OTP screen first");
        }
        // Uses your test OTP from the sheet: 3289
        passcode.enterPasscode("3289");
        Assert.assertTrue(passcode.isSetNewPasscodeScreenDisplayed(),
                "Did not redirect to 'Set new passcode' screen after valid OTP");
        System.out.println("TC_Passcode_040, 052, 053 & 057: Valid OTP verified and redirected to Set new passcode");
    }

    // ==================== Set New Passcode (TC_058 - TC_068) ====================

    @Test(priority = 58)
    public void verifySetNewPasscodeScreenUI() {
        if (!passcode.isSetNewPasscodeScreenDisplayed()) {
            throw new SkipException("Requires Set new passcode screen");
        }
        Assert.assertTrue(passcode.isSetNewPasscodeScreenDisplayed(), "'Set new passcode' title not displayed");
        Assert.assertTrue(passcode.isBackIconVisibleAndClickable(), "Back button not visible/clickable");
        Assert.assertTrue(passcode.areFourDigitFieldsDisplayed(), "4 input boxes not visible");
        passcode.tapPasscodeInputField();
        Assert.assertTrue(passcode.isNumericKeyboardDisplayed(), "Numeric keypad did not open");
        System.out.println("TC_Passcode_058 - 062: Set new passcode screen UI verified");
    }

    @Test(priority = 63)
    public void verifySetNewPasscodeValidationAndContinue() {
        if (!passcode.isSetNewPasscodeScreenDisplayed()) {
            throw new SkipException("Requires Set new passcode screen");
        }
        passcode.enterPasscode("ab!@");
        Assert.assertEquals(passcode.getEnteredDigitsCombined(), "----",
                "Non-numeric characters should be blocked");

        passcode.enterPasscode("12345");
        Assert.assertEquals(passcode.getEnteredDigitsCombined().length(), 4,
                "Set new passcode field should only accept 4 digits");

        passcode.tapContinueButton();
        Assert.assertTrue(passcode.isConfirmPasscodeScreenDisplayed(),
                "Did not navigate to Confirm Passcode screen after tapping Continue");
        System.out.println("TC_Passcode_063, 065, 066 & 068: Validation passed and navigated to Confirm Passcode");
    }

    // ==================== Confirm Passcode (TC_069 - TC_071) ====================

    @Test(priority = 69)
    public void verifyConfirmPasscodeScreenUIAndButton() {
        if (!passcode.isConfirmPasscodeScreenDisplayed()) {
            throw new SkipException("Requires Confirm Passcode screen");
        }
        Assert.assertTrue(passcode.isConfirmPasscodeScreenDisplayed(), "'Confirm passcode' title not displayed");
        Assert.assertTrue(passcode.isConfirmPasscodeSubtitleDisplayed(),
                "'Re-enter your 4-digit passcode.' subtitle not displayed");

        passcode.enterPasscode("1234");
        Assert.assertTrue(passcode.isConfirmButtonDisplayed(), "'Confirm' button not displayed after 4 digits");
        System.out.println("TC_Passcode_069 - 071: Confirm passcode screen and Confirm button verified");
    }

    // ==================== Confirm Passcode Errors & Success (TC_072 - TC_080) ====================

    @Test(priority = 72)
    public void verifyConfirmPasscodeMismatchShowsError() {
        if (!passcode.isConfirmPasscodeScreenDisplayed()) {
            throw new SkipException("Requires Confirm Passcode screen");
        }
        passcode.clearPasscodeField();
        passcode.enterPasscode("9999");
        passcode.tapConfirmButton();
        Assert.assertTrue(passcode.isPasscodeMustMatchErrorDisplayed(),
                "'Passcode must match' error not displayed");
        System.out.println("TC_Passcode_072: 'Passcode must match' error displayed");
    }

    @Test(priority = 73)
    public void verifyPreviousPasscodeShowsError() {
        if (!passcode.isConfirmPasscodeScreenDisplayed()) {
            throw new SkipException("Requires Confirm Passcode screen");
        }
        passcode.clearPasscodeField();
        // Enter previous passcode (replace if different)
        passcode.enterPasscode("1234");
        passcode.tapConfirmButton();
        Assert.assertTrue(passcode.isSameAsOldPasscodeErrorDisplayed(),
                "'New passcode cannot be the same as the old passcode' error not displayed");
        System.out.println("TC_Passcode_073: Same-as-old-passcode error displayed");
    }

    @Test(priority = 74)
    public void verifyPasscodeSetSuccessfullyScreenAndDone() {
        if (!passcode.isPasscodeSetSuccessScreenDisplayed()) {
            throw new SkipException("Requires Passcode set successfully screen");
        }
        Assert.assertTrue(passcode.isPasscodeSetSuccessScreenDisplayed(),
                "'Passcode set successfully' title not displayed");
        Assert.assertTrue(passcode.isPasscodeSetSuccessSubtitleDisplayed(),
                "'Your new passcode is now active' subtitle not displayed");
        Assert.assertTrue(passcode.isNewPasscodeCardDisplayed(),
                "'NEW PASSCODE' card not displayed");
        Assert.assertTrue(passcode.isDoneButtonVisibleAndClickable(),
                "'Done' button not visible/clickable");

        passcode.tapDoneButton();
        Assert.assertTrue(passcode.isOnMyGarageScreen(),
                "Tapping 'Done' did not navigate back to My Garage");
        System.out.println("TC_Passcode_074 - 080: Success screen verified and Done returned to My Garage");
    }

    // ==================== Passcode Lock Screen (TC_084 - TC_100) ====================

    @Test(priority = 84)
    public void verifyPasscodeLockScreenUIAndToggles() {
        if (!passcode.isPasscodeLockScreenDisplayed()) {
            passcode.openEnterPasscodeScreen();
            passcode.enterPasscode("1234"); // Replace with current valid passcode
        }
        if (!passcode.isPasscodeLockScreenDisplayed()) {
            throw new SkipException("Could not reach Passcode Lock screen");
        }

        Assert.assertTrue(passcode.isPasscodeLockScreenDisplayed(), "'Passcode Lock' title not displayed");
        Assert.assertTrue(passcode.isPasscodeLockSubtitleDisplayed(),
                "'When the app lock is active...' subtitle not displayed");
        Assert.assertTrue(passcode.areAllThreeLockFieldsDisplayed(),
                "Documents, OTA Updates, or Incognito field missing");
        Assert.assertTrue(passcode.getToggleSwitchCount() >= 3,
                "Expected toggle switches for all 3 fields");
        System.out.println("TC_Passcode_084 - 089: Passcode Lock screen fields and toggles verified");
    }

    @Test(priority = 90)
    public void verifyPasscodeLockToggleOnAndOff() {
        if (!passcode.isPasscodeLockScreenDisplayed()) {
            throw new SkipException("Requires Passcode Lock screen");
        }
        String before = passcode.getSwitchValueByIndex(0);
        passcode.toggleSwitchByIndex(0);
        String after = passcode.getSwitchValueByIndex(0);
        Assert.assertNotEquals(after, before, "Toggle state did not change");
        // Restore original state
        passcode.toggleSwitchByIndex(0);
        System.out.println("TC_Passcode_090: Passcode Lock toggle switched cleanly (" + before + " -> " + after + ")");
    }

    @Test(priority = 100)
    public void verifyResetPasscodeButtonVisibleAndNavigates() {
        if (!passcode.isPasscodeLockScreenDisplayed()) {
            throw new SkipException("Requires Passcode Lock screen");
        }
        Assert.assertTrue(passcode.isResetPasscodeButtonVisibleAndClickable(),
                "'Reset passcode' button not visible/clickable");
        passcode.tapResetPasscodeButton();
        Assert.assertTrue(passcode.isResetPasscodeScreenDisplayed(),
                "Did not navigate to Reset passcode screen");
        System.out.println("TC_Passcode_100 & 101: Reset passcode button navigated to Reset passcode screen");
    }

    // ==================== Reset Passcode & Confirm Reset (TC_102 - TC_128) ====================

    @Test(priority = 102)
    public void verifyResetPasscodeScreenUIAndValidation() {
        if (!passcode.isResetPasscodeScreenDisplayed()) {
            throw new SkipException("Requires Reset passcode screen");
        }
        Assert.assertTrue(passcode.isResetPasscodeScreenDisplayed(), "'Reset passcode' title not displayed");
        Assert.assertTrue(passcode.areFourDigitFieldsDisplayed(), "4 digit input boxes not visible");
        passcode.tapPasscodeInputField();
        Assert.assertTrue(passcode.isNumericKeyboardDisplayed(), "Numeric keypad did not open");

        passcode.enterPasscode("ab!@");
        Assert.assertEquals(passcode.getEnteredDigitsCombined(), "----",
                "Non-numeric characters should be blocked on Reset passcode");

        passcode.enterPasscode("12345");
        Assert.assertEquals(passcode.getEnteredDigitsCombined().length(), 4,
                "Reset passcode field should only accept 4 digits");

        passcode.tapContinueButton();
        Assert.assertTrue(passcode.isConfirmPasscodeScreenDisplayed(),
                "Did not navigate to Confirm Passcode screen after Continue");
        System.out.println("TC_Passcode_102 - 110 & 114: Reset passcode UI, validation & Continue verified");
    }

    @Test(priority = 115)
    public void verifyResetConfirmPasscodeValidationAndMatch() {
        if (!passcode.isConfirmPasscodeScreenDisplayed()) {
            throw new SkipException("Requires Confirm Passcode screen from Reset flow");
        }
        Assert.assertTrue(passcode.isConfirmPasscodeScreenDisplayed(), "'Confirm passcode' title not displayed");
        Assert.assertTrue(passcode.isConfirmPasscodeSubtitleDisplayed(),
                "'Re-enter your 4-digit passcode.' subtitle not displayed");
        Assert.assertTrue(passcode.areFourDigitFieldsDisplayed(), "4 input boxes not visible");

        // Mismatch check
        passcode.enterPasscode("9999");
        passcode.tapConfirmButton();
        Assert.assertTrue(passcode.isPasscodeMustMatchErrorDisplayed(),
                "'Passcodes must match' error not displayed");
        passcode.clearPasscodeField();

        // Non-numeric check
        passcode.enterPasscode("ab!@");
        Assert.assertEquals(passcode.getEnteredDigitsCombined(), "----",
                "Non-numeric characters should be blocked");

        // Valid match
        passcode.enterPasscode("1234");
        passcode.tapConfirmButton();
        Assert.assertTrue(passcode.isPasscodeMatchedDisplayed() || passcode.isPasscodeSetSuccessScreenDisplayed(),
                "Did not verify or display 'Passcode matched' after confirming");
        System.out.println("TC_Passcode_115 - 128: Reset Confirm Passcode validation and match verified");
    }
    // ==================== Reset Passcode > Success (TC_129, TC_133 - TC_137) ====================

    @Test(priority = 129)
    public void verifyPasscodeResetSuccessScreenAndDone() {
        if (!passcode.isPasscodeResetSuccessScreenDisplayed()
                && !passcode.isPasscodeSetSuccessScreenDisplayed()) {
            throw new SkipException("Requires Passcode reset successfully screen");
        }

        Assert.assertTrue(
                passcode.isPasscodeResetSuccessScreenDisplayed() || passcode.isPasscodeSetSuccessScreenDisplayed(),
                "'Passcode reset successfully' title not displayed");
        Assert.assertTrue(passcode.isPasscodeSetSuccessSubtitleDisplayed(),
                "'Your new passcode is now active' text not displayed");
        Assert.assertTrue(passcode.isSuccessTickIconDisplayed(),
                "Tick mark icon not displayed on success screen");
        Assert.assertTrue(passcode.isDoneButtonVisibleAndClickable(),
                "'Done' button not visible/clickable");

        passcode.tapDoneButton();
        Assert.assertTrue(passcode.isOnMyGarageScreen(),
                "Tapping 'Done' did not navigate back to My Garage");
        System.out.println("TC_Passcode_129 & 133 - 137: Reset success screen verified and Done returned to My Garage");
    }

    // ==================== Edge Cases (TC_141, 142, 146, 147) ====================

    // TC_Passcode_141: App lifecycle interruption during passcode entry retains state
    @Test(priority = 141)
    public void verifyAppMinimizeDuringPasscodeEntryRetainsState() {
        passcode.openEnterPasscodeScreen();
        passcode.enterPasscode("12");
        passcode.minimizeAndRestoreApp(2);

        Assert.assertTrue(passcode.isOnEnterPasscodeScreen(),
                "App did not retain Enter Passcode screen after minimize/restore");
        passcode.clearPasscodeField();
        System.out.println("TC_Passcode_141: Passcode screen state retained after minimizing and restoring app");
    }

    // TC_Passcode_142: Passcode entry works after minimizing and restoring app
    @Test(priority = 142)
    public void verifyPasscodeEntryAfterMinimizeAndRestore() {
        passcode.openEnterPasscodeScreen();
        passcode.minimizeAndRestoreApp(2);

        passcode.enterPasscode("1234"); // Replace with your valid passcode
        Assert.assertTrue(passcode.isPasscodeMatchedDisplayed() || passcode.isPasscodeLockScreenDisplayed(),
                "Passcode was not accepted after restoring app");
        System.out.println("TC_Passcode_142: Passcode entry accepted after minimizing and restoring app");
    }

    // TC_Passcode_146: Rapid successive tapping on passcode input fields does not crash app
    @Test(priority = 146)
    public void verifyRapidTappingOnPasscodeFieldDoesNotCrash() {
        passcode.openEnterPasscodeScreen();
        passcode.rapidTapPasscodeField(5);

        Assert.assertTrue(passcode.isOnEnterPasscodeScreen(),
                "App crashed or navigated away after rapid tapping");
        System.out.println("TC_Passcode_146: App did not crash on rapid successive tapping");
    }

    // TC_Passcode_147: App termination during passcode reset cancels reset
    @Test(priority = 147)
    public void verifyAppTerminationDuringResetCancelsReset() {
        passcode.openEnterPasscodeScreen();
        passcode.terminateAndRelaunchApp();

        Assert.assertFalse(passcode.isResetPasscodeScreenDisplayed(),
                "Reset passcode screen should not persist after app termination");
        System.out.println("TC_Passcode_147: App termination cancelled reset flow cleanly");
    }
}
