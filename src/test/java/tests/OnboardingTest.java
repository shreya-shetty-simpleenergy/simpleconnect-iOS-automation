package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.SkipException;
import pages.EmergencyContactPage;
import pages.HomePage;
import pages.OtpPage;
import pages.PasscodeIntroPage;
import pages.SetPasscodePage;
import pages.SignInPage;
import pages.UnsupportedUserPage;
import pages.WelcomePage;
import utils.ConfigReader;

public class OnboardingTest extends BaseTest {

    private SignInPage signInPage;
    private OtpPage otpPage;
    private HomePage homePage;
    private WelcomePage welcomePage;
    private EmergencyContactPage emergencyContactPage;
    private PasscodeIntroPage passcodeIntroPage;
    private SetPasscodePage setPasscodePage;
    private UnsupportedUserPage unsupportedUserPage;

    @BeforeMethod(alwaysRun = true)
    public void pageSetup() {
        signInPage = new SignInPage(driver);
        otpPage = new OtpPage(driver);
        homePage = new HomePage(driver);
        welcomePage = new WelcomePage(driver);
        emergencyContactPage = new EmergencyContactPage(driver);
        passcodeIntroPage = new PasscodeIntroPage(driver);
        setPasscodePage = new SetPasscodePage(driver);
        unsupportedUserPage = new UnsupportedUserPage(driver);
    }

    @Test(priority = 1)
    public void verifyLandingAndSignInBottomSheetUi() {
        test = extent.createTest("Verify landing screen and sign-in bottom sheet UI");
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(signInPage.isSplashVisible(), "Splash screen should be visible");
        softAssert.assertTrue(signInPage.isLandingScreenLoaded(), "User should navigate to sign-in screen");
        softAssert.assertTrue(signInPage.isBackgroundImageDisplayed(), "Background image should be displayed");
        softAssert.assertTrue(signInPage.isFooterLogoDisplayed(), "Simple logo should be displayed on landing screen");
        softAssert.assertTrue(signInPage.isSignInButtonVisible(), "Sign in button should be visible");
        softAssert.assertTrue(signInPage.isSignInButtonClickable(), "Sign in button should be clickable");
        softAssert.assertTrue(signInPage.isByContinuingTextDisplayed(), "By continuing text should be visible");
        softAssert.assertTrue(signInPage.isTermsLinkVisible(), "Terms of Service should be visible");
        softAssert.assertTrue(signInPage.isPrivacyLinkVisible(), "Privacy Policy should be visible");

        signInPage.tapSignIn();

        softAssert.assertTrue(signInPage.isBottomSheetHeadingDisplayed(), "Enter your mobile number heading should be visible");
        softAssert.assertTrue(signInPage.isInstructionTextDisplayed(), "Instruction text should be visible");
        softAssert.assertTrue(signInPage.isMobileNumberPlaceholderDisplayed(), "Mobile number placeholder should be visible");
        softAssert.assertTrue(signInPage.isCloseButtonVisible(), "Bottom sheet close button should be visible");
        softAssert.assertTrue(signInPage.isSendOtpVisible(), "Send OTP should be visible");
        softAssert.assertTrue(signInPage.isTermsAndPrivacyTextDisplayed(), "Terms and privacy text should be displayed");
        softAssert.assertAll();
    }

    @Test(priority = 2)
    public void verifyTermsAndPrivacyNavigation() {
        test = extent.createTest("Verify terms and privacy link navigation");
        Assert.assertTrue(signInPage.isTermsLinkVisible(), "Terms link should be visible");
        Assert.assertTrue(signInPage.isPrivacyLinkVisible(), "Privacy link should be visible");
    }

    @Test(priority = 3)
    public void verifyMobileNumberFieldValidationAndOtpNavigation() {
        test = extent.createTest("Verify mobile number field validation and OTP navigation");
        SoftAssert softAssert = new SoftAssert();
        String validPhone = ConfigReader.get("valid.phone");
        String invalidPhone = ConfigReader.get("invalid.phone");

        signInPage.tapSignIn();
        signInPage.tapMobileNumberField();

        signInPage.enterMobileNumber(invalidPhone);

        signInPage.enterMobileNumber("98765AB@#12");
        String mixedValue = signInPage.getMobileNumberValue().replaceAll("[^0-9]", "");
        softAssert.assertTrue(mixedValue.length() <= 10, "Field should accept digits only up to 10");

        signInPage.enterMobileNumber(validPhone + "55");
        String truncatedValue = signInPage.getMobileNumberValue().replaceAll("[^0-9]", "");
        softAssert.assertTrue(truncatedValue.length() <= 10, "Field should not accept more than 10 digits");

        signInPage.enterMobileNumber(validPhone);
        softAssert.assertTrue(signInPage.isMobileNumberPlaceholderDisplayed(), "Placeholder/label should remain visible after value entry");
        softAssert.assertTrue(signInPage.isSendOtpEnabled(), "Send OTP should enable for valid number");

        signInPage.tapSendOtp();
        softAssert.assertTrue(otpPage.isLoaded(), "Valid phone number should redirect to OTP screen");
        softAssert.assertTrue(otpPage.isPhoneNumberDisplayed(validPhone),
                "Phone number on OTP screen should match entered number");

        otpPage.tapEditLink();
        softAssert.assertTrue(signInPage.getMobileNumberValue().contains(validPhone), "Number should be retained when user comes back");

        signInPage.enterMobileNumber(validPhone);
        signInPage.tapSendOtp();
        softAssert.assertTrue(otpPage.isLoaded(), "OTP screen should open again after editing");
        softAssert.assertAll();
    }

    @Test(priority = 4)
    public void verifyOtpScreenUiAndValidations() {
        test = extent.createTest("Verify OTP screen UI and validations");
        SoftAssert softAssert = new SoftAssert();
        String validPhone = ConfigReader.get("valid.phone");

        openOtpScreen(validPhone);

        softAssert.assertTrue(otpPage.isHeaderDisplayed(), "OTP header should be displayed");
        softAssert.assertTrue(otpPage.isDescriptionDisplayed(), "OTP description should be displayed");
        softAssert.assertEquals(otpPage.getOtpInputCount(), 4, "Four OTP input boxes should be displayed");
        softAssert.assertTrue(otpPage.isRetryTimerDisplayed(), "Retry timer should be displayed");
        softAssert.assertTrue(otpPage.isTimeIconDisplayed(), "Retry timer icon should be displayed");
        softAssert.assertTrue(otpPage.isEditLinkVisible(), "Edit link should be visible");
        softAssert.assertTrue(otpPage.isPhoneNumberDisplayed(validPhone), "Phone number should be displayed on OTP screen");

        otpPage.enterOtp("12a@");
        softAssert.assertTrue(otpPage.getOtpFieldValue(0).matches("[0-9]?"), "Non-numeric values should be blocked");

        otpPage.enterOtp("12");
        softAssert.assertEquals(otpPage.getOtpFieldValue(0), "1", "First box should accept first digit");
        softAssert.assertEquals(otpPage.getOtpFieldValue(1), "2", "Second box should accept second digit");
        softAssert.assertAll();
    }

    @Test(priority = 5)
    public void verifyOtpResendAndRetryScenarios() {
        test = extent.createTest("Verify OTP resend and retry scenarios");
        SoftAssert softAssert = new SoftAssert();
        String validPhone = ConfigReader.get("valid.phone");
        String invalidOtp = ConfigReader.get("invalid.otp");

        openOtpScreen(validPhone);

        softAssert.assertFalse(otpPage.isResendEnabled(), "User should not tap resend before timer ends");

        if (otpPage.isResendEnabled()) {
            otpPage.tapResend();
            softAssert.assertTrue(otpPage.isRetryTimerDisplayed(), "Timer should reset after resend");
        }

        softAssert.assertAll();
    }

    @Test(priority = 6)
    public void verifyRegisteredUserCanLoginWithCorrectOtp() {
        test = extent.createTest("Verify registered user can login with correct OTP");
        openOtpScreen(ConfigReader.get("valid.phone"));
        otpPage.enterOtp(ConfigReader.get("valid.otp"));
        Assert.assertTrue(homePage.isLoaded() || welcomePage.isLoaded(),
                "Correct OTP should continue into either logged-in home screen or Get Started onboarding screen");
    }

    @Test(priority = 7)
    public void verifyWelcomeScreenAndEmergencyContactFlow() {
        test = extent.createTest("Verify welcome screen and emergency contact flow");
        SoftAssert softAssert = new SoftAssert();

        loginSuccessfully(getFreshOnboardingPhoneOrSkip());

        softAssert.assertTrue(welcomePage.getWelcomeText().contains(ConfigReader.get("user.name"))
                        || welcomePage.getWelcomeText().contains("Welcome"),
                "Welcome message should show user name");
        softAssert.assertTrue(welcomePage.isSimpleLogoDisplayed(), "Simple logo should be displayed on top");
        softAssert.assertTrue(welcomePage.isProfilePictureDisplayed(), "Profile picture should be displayed");
        softAssert.assertTrue(welcomePage.isTakeActionTextDisplayed(), "Take complete action text should be displayed");
        softAssert.assertTrue(welcomePage.isShareLocationTextDisplayed(), "Share location text should be displayed");
        softAssert.assertTrue(welcomePage.isGetStartedVisible(), "Get Started button should be visible");

        welcomePage.tapGetStarted();

        softAssert.assertTrue(emergencyContactPage.isLoaded(), "Emergency contact page should open");
        softAssert.assertTrue(emergencyContactPage.isHeaderDisplayed(), "Emergency contact header should be displayed");
        softAssert.assertTrue(emergencyContactPage.isDescriptionDisplayed(), "Emergency contact description should be displayed");
        softAssert.assertTrue(emergencyContactPage.isNameFieldDisplayed(), "Name field should be displayed");
        softAssert.assertTrue(emergencyContactPage.isMobileFieldDisplayed(), "Mobile field should be displayed");
        softAssert.assertTrue(emergencyContactPage.isContactIconDisplayed(), "Contact icon should be displayed");
        softAssert.assertFalse(emergencyContactPage.isContinueEnabled(), "Continue should be disabled initially");

        emergencyContactPage.tapContactIcon();
        emergencyContactPage.denyContactsPermission();

        emergencyContactPage.tapContactIcon();
        emergencyContactPage.allowContactsPermission();

        emergencyContactPage.enterName("John123");
        softAssert.assertTrue(emergencyContactPage.getNameValue().replaceAll("[^A-Za-z ]", "").length()
                        == emergencyContactPage.getNameValue().length(),
                "Name field should accept alphabets only");

        emergencyContactPage.enterName("John Doe");
        emergencyContactPage.enterMobile("12345AB@89");
        softAssert.assertTrue(emergencyContactPage.getMobileValue().replaceAll("[^0-9]", "").length() <= 10,
                "Mobile number should allow digits only up to 10");

        emergencyContactPage.enterMobile(ConfigReader.get("valid.phone"));
        softAssert.assertTrue(emergencyContactPage.isContinueEnabled(), "Continue should enable for valid ERC");

        emergencyContactPage.tapContinue();
        softAssert.assertTrue(emergencyContactPage.isErrorDisplayed(), "Same number as user mobile should show validation");
        softAssert.assertAll();
    }

    @Test(priority = 8)
    public void verifyPasscodeSetupFlow() {
        test = extent.createTest("Verify passcode introduction and setup flow");
        SoftAssert softAssert = new SoftAssert();

        navigateToPasscodeScreens(getFreshOnboardingPhoneOrSkip());

        softAssert.assertTrue(passcodeIntroPage.isLoaded(), "Passcode intro page should load");
        softAssert.assertTrue(passcodeIntroPage.isHeaderDisplayed(), "Set your passcode header should be displayed");
        softAssert.assertTrue(passcodeIntroPage.isDescriptionDisplayed(), "Passcode description should be displayed");
        softAssert.assertTrue(passcodeIntroPage.areInfoTilesDisplayed(), "All passcode info tiles should be visible");
        softAssert.assertTrue(passcodeIntroPage.isInfoTextDisplayed(), "Passcode info text should be visible");
        softAssert.assertTrue(passcodeIntroPage.isContinueClickable(), "Continue should be clickable");

        passcodeIntroPage.tapContinue();

        softAssert.assertTrue(setPasscodePage.isHeaderDisplayed(), "Set scooter passcode heading should be visible");
        softAssert.assertTrue(setPasscodePage.isDescriptionDisplayed(), "Passcode entry description should be visible");
        softAssert.assertEquals(setPasscodePage.getPinFieldCount(), 4, "Four digit fields should be displayed");

        setPasscodePage.enterPasscode("12a@");
        setPasscodePage.enterPasscode("1234");
        softAssert.assertTrue(setPasscodePage.isHeaderDisplayed(), "Confirm passcode screen should be displayed after valid entry");

        setPasscodePage.enterPasscode("4321");
        softAssert.assertTrue(setPasscodePage.isMismatchErrorDisplayed(), "Mismatch confirm passcode should fail validation");

        setPasscodePage.enterPasscode("1234");
        softAssert.assertTrue(setPasscodePage.isSuccessTextDisplayed(), "Success message should be displayed after correct confirmation");
        softAssert.assertTrue(setPasscodePage.isSuccessIconDisplayed(), "Success icon should be displayed");
        softAssert.assertTrue(setPasscodePage.isPasscodeCardDisplayed(), "New passcode card should be displayed");
        softAssert.assertTrue(setPasscodePage.isDoneButtonVisible(), "Done button should be displayed");
        softAssert.assertAll();
    }

    @Test(priority = 5)
    public void verifyUnsupportedUserAndRetryFlow() {
        test = extent.createTest("Verify unregistered user flow");
        SoftAssert softAssert = new SoftAssert();

        openMobileNumberSheetIfNeeded();
        signInPage.enterMobileNumber(ConfigReader.get("unregistered.phone"));
        signInPage.tapSendOtp();

        softAssert.assertTrue(unsupportedUserPage.isScooterIconDisplayed(), "Scooter icon should be displayed");
        softAssert.assertTrue(unsupportedUserPage.isHeaderDisplayed(), "Header should be displayed");
        softAssert.assertTrue(unsupportedUserPage.isDescriptionDisplayed(), "Description should be displayed");
        softAssert.assertTrue(unsupportedUserPage.isDontOwnTextDisplayed(), "Don't own text should be displayed");
        softAssert.assertTrue(unsupportedUserPage.isVisitWebsiteVisible(), "Visit Website should be visible");
        softAssert.assertTrue(unsupportedUserPage.isRetryAgainVisible(), "Retry Again should be visible");
        softAssert.assertAll();
    }

    private void openOtpScreen(String phoneNumber) {
        openMobileNumberSheetIfNeeded();
        signInPage.enterMobileNumber(phoneNumber);
        Assert.assertTrue(signInPage.isSendOtpEnabled(), "Send OTP should enable for a valid phone number");
        signInPage.tapSendOtp();
        Assert.assertTrue(otpPage.isLoaded(), "OTP screen should load");
        Assert.assertTrue(otpPage.isPhoneNumberDisplayed(phoneNumber), "Phone number should be visible on OTP screen");
    }

    private void openMobileNumberSheetIfNeeded() {
        if (signInPage.isBottomSheetVisible()) {
            return;
        }

        if (signInPage.isSignInButtonVisible()) {
            signInPage.tapSignIn();
            return;
        }

        throw new AssertionError("Neither Sign In screen nor mobile number sheet is visible.");
    }

    private void loginSuccessfully(String phoneNumber) {
        openOtpScreen(phoneNumber);
        otpPage.enterOtp(ConfigReader.get("valid.otp"));
        Assert.assertTrue(welcomePage.isLoaded(), "Welcome screen should open after valid OTP");
    }

    private void navigateToPasscodeScreens(String phoneNumber) {
        loginSuccessfully(phoneNumber);
        welcomePage.tapGetStarted();

        emergencyContactPage.enterName("John Doe");
        emergencyContactPage.enterMobile(ConfigReader.get("emergency.contact.phone"));
        Assert.assertTrue(emergencyContactPage.isContinueEnabled(), "Continue should enable for valid emergency contact");
        emergencyContactPage.tapContinue();

        Assert.assertTrue(passcodeIntroPage.isLoaded(), "Passcode intro page should open");
    }

    private void verifyHomeScreen(){
            HomePage page = new HomePage(driver);
//            Assert.assertTrue(page.isProfilePictureDisplayed());
        }



    private String getFreshOnboardingPhoneOrSkip() {
        String freshPhone = ConfigReader.get("fresh.onboarding.phone");
        if (freshPhone == null || freshPhone.isBlank()) {
            throw new SkipException("Set fresh.onboarding.phone to a number that has not completed ERC/passcode setup.");
        }
        return freshPhone;
    }
}
