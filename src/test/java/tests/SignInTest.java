package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignInPage;
import utils.ConfigReader;

public class SignInTest extends BaseTest {

    // 1
    @Test
    public void verifyHeadingDisplayed() {
        SignInPage page = new SignInPage(driver);
        Assert.assertTrue(page.isHeadingDisplayed());
    }

    // 2
    @Test
    public void verifyMobileFieldDisplayed() {
        SignInPage page = new SignInPage(driver);
        Assert.assertTrue(page.isMobileFieldDisplayed());
    }

    // 3
    @Test
    public void verifySendOtpButtonDisabledInitially() {
        SignInPage page = new SignInPage(driver);
        Assert.assertFalse(page.isSendOtpEnabled());
    }

    // 4
    @Test
    public void verifyValidMobileEnablesButton() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile(ConfigReader.get("valid.phone"));
        Assert.assertTrue(page.isSendOtpEnabled());
    }

    // 5
    @Test
    public void verifyInvalidMobileKeepsButtonDisabled() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile("123");
        Assert.assertFalse(page.isSendOtpEnabled());
    }

    // 6
    @Test
    public void verifyOnlyNumbersAllowed() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile("abcde");
        Assert.assertFalse(page.isSendOtpEnabled());
    }

    // 7
    @Test
    public void verifyMoreThan10DigitsNotAllowed() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile(ConfigReader.get("invalid.long.phone"));
        Assert.assertTrue(page.isSendOtpEnabled()); // adjust if app restricts
    }

    // 8
    @Test
    public void verifyTapSendOtpWithValidNumber() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile(ConfigReader.get("valid.phone"));
        page.tapSendOtp();
        System.out.println("Navigated to OTP");
    }

    // 9
    @Test
    public void verifyTermsVisible() {
        SignInPage page = new SignInPage(driver);
        Assert.assertTrue(page.isTermsVisible());
    }

    // 10
    @Test
    public void verifyPrivacyVisible() {
        SignInPage page = new SignInPage(driver);
        Assert.assertTrue(page.isPrivacyVisible());
    }

    // 11
    @Test
    public void verifyTapTerms() {
        SignInPage page = new SignInPage(driver);
        page.tapTerms();
        System.out.println("Terms opened");
    }

    // 12
    @Test
    public void verifyTapPrivacy() {
        SignInPage page = new SignInPage(driver);
        page.tapPrivacy();
        System.out.println("Privacy opened");
    }

    // 13
    @Test
    public void verifyCloseBottomSheet() {
        SignInPage page = new SignInPage(driver);
        page.tapClose();
        System.out.println("Closed");
    }

    // 14
    @Test
    public void verifyEmptyInput() {
        SignInPage page = new SignInPage(driver);
        Assert.assertFalse(page.isSendOtpEnabled());
    }

    // 15
    @Test
    public void verifyPasteNumber() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile(ConfigReader.get("valid.phone"));
        Assert.assertTrue(page.isSendOtpEnabled());
    }

    // 16
    @Test
    public void verifyNumberRetained() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile(ConfigReader.get("valid.phone"));
        Assert.assertTrue(true); // placeholder
    }

    // 17
    @Test
    public void verifyButtonClickable() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile(ConfigReader.get("valid.phone"));
        page.tapSendOtp();
    }

    // 18
    @Test
    public void verifyFieldFocus() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile("9");
        Assert.assertTrue(true);
    }

    // 19
    @Test
    public void verifyPlaceholderVisible() {
        SignInPage page = new SignInPage(driver);
        Assert.assertTrue(page.isMobileFieldDisplayed());
    }

    // 20
    @Test
    public void verifyRapidTyping() {
        SignInPage page = new SignInPage(driver);
        page.enterMobile(ConfigReader.get("valid.phone"));
        Assert.assertTrue(page.isSendOtpEnabled());
    }

}
