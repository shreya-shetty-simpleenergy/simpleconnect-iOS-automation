package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SignInPage {

    IOSDriver driver;
    WebDriverWait wait;

    public SignInPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By splashText = AppiumBy.accessibilityId("Simple Connect");
    By backgroundImage = AppiumBy.accessibilityId("loginScreenBg");
    By footerLogo = AppiumBy.accessibilityId("SimpleLogoFooter");
    By signInButton = AppiumBy.accessibilityId("Sign In");
    By byContinuingText = AppiumBy.accessibilityId("By continuing, I agree to the ");
    By termsLink = AppiumBy.accessibilityId("Terms of Service");
    By privacyLink = AppiumBy.accessibilityId("Privacy Policy");
    By sheetGrabber = AppiumBy.accessibilityId("Sheet Grabber");
    By dismissPopupRegion = AppiumBy.iOSNsPredicateString("name == 'PopoverDismissRegion'");
    By mobileNumberHeading = AppiumBy.accessibilityId("Enter your\nmobile number");
    By instructionText = AppiumBy.accessibilityId("A 4-digit OTP will be sent to this\nnumber via SMS for verification.");
    By mobileNumberLabel = AppiumBy.accessibilityId("Mobile number");
    By mobileNumberField = AppiumBy.className("XCUIElementTypeTextField");
    By sendOtpButton = AppiumBy.accessibilityId("Send OTP");
    By bottomSheetTermsText = AppiumBy.accessibilityId("By continuing, you agree to our ");
    By bottomSheetTermsLink = AppiumBy.accessibilityId("Terms of Service");
    By bottomSheetPrivacyLink = AppiumBy.accessibilityId("Privacy Policy.");
    By editPhoneNumberLink = AppiumBy.accessibilityId("edit");

    public boolean isSplashVisible() {
        return !driver.findElements(splashText).isEmpty();
    }

    public boolean isLandingScreenLoaded() {
        return driver.findElement(backgroundImage).isDisplayed();
    }

    public boolean isBackgroundImageDisplayed() {
        return driver.findElement(backgroundImage).isDisplayed();
    }

    public boolean isFooterLogoDisplayed() {
        return driver.findElement(footerLogo).isDisplayed();
    }

    public boolean isSignInButtonVisible() {
        return !driver.findElements(signInButton).isEmpty() && driver.findElement(signInButton).isDisplayed();
    }

    public boolean isSignInButtonClickable() {
        return driver.findElement(signInButton).isEnabled();
    }

    public void tapSignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }

    public boolean isByContinuingTextDisplayed() {
        return driver.findElement(byContinuingText).isDisplayed();
    }

    public boolean isTermsLinkVisible() {
        return driver.findElement(termsLink).isDisplayed();
    }

    public boolean isPrivacyLinkVisible() {
        return driver.findElement(privacyLink).isDisplayed();
    }

    public void tapTerms() {
        driver.findElement(termsLink).click();
    }

    public void tapPrivacy() {
        driver.findElement(privacyLink).click();
    }

    public boolean isBottomSheetVisible() {
        return !driver.findElements(mobileNumberHeading).isEmpty() && driver.findElement(mobileNumberHeading).isDisplayed();
    }

    public boolean isBottomSheetHeadingDisplayed() {
        return isBottomSheetVisible();
    }

    public String getBottomSheetHeadingText() {
        return driver.findElement(mobileNumberHeading).getText();
    }

    public boolean isInstructionTextDisplayed() {
        return driver.findElement(instructionText).isDisplayed();
    }

    public boolean isMobileNumberPlaceholderDisplayed() {
        return !driver.findElements(mobileNumberLabel).isEmpty() || !driver.findElements(mobileNumberField).isEmpty();
    }

    public boolean isHeadingDisplayed() {
        return isBottomSheetHeadingDisplayed();
    }

    public boolean isMobileFieldDisplayed() {
        return !driver.findElements(mobileNumberField).isEmpty() && driver.findElement(mobileNumberField).isDisplayed();
    }

    public void tapMobileNumberField() {
        driver.findElement(mobileNumberField).click();
    }

    public void enterMobileNumber(String mobileNumber) {
        WebElement field = driver.findElement(mobileNumberField);
        field.clear();
        field.sendKeys(mobileNumber);
    }

    public void enterMobile(String mobileNumber) {
        enterMobileNumber(mobileNumber);
    }

    public String getMobileNumberValue() {
        return driver.findElement(mobileNumberField).getAttribute("value");
    }

    public boolean isSendOtpVisible() {
        return driver.findElement(sendOtpButton).isDisplayed();
    }

    public boolean isSendOtpEnabled() {
        return driver.findElement(sendOtpButton).isEnabled();
    }

    public void tapSendOtp() {
        driver.findElement(sendOtpButton).click();
    }

    public boolean isCloseButtonVisible() {
        return !driver.findElements(dismissPopupRegion).isEmpty() || !driver.findElements(sheetGrabber).isEmpty();
    }

    public void closeBottomSheet() {
        List<WebElement> dismissRegions = driver.findElements(dismissPopupRegion);
        if (!dismissRegions.isEmpty()) {
            dismissRegions.get(0).click();
            return;
        }

        List<WebElement> grabbers = driver.findElements(sheetGrabber);
        if (!grabbers.isEmpty()) {
            grabbers.get(0).click();
        }
    }

    public void tapClose() {
        closeBottomSheet();
    }

    public boolean isTermsAndPrivacyTextDisplayed() {
        return driver.findElement(bottomSheetTermsText).isDisplayed()
                && driver.findElement(bottomSheetTermsLink).isDisplayed()
                && driver.findElement(bottomSheetPrivacyLink).isDisplayed();
    }

    public boolean isEditLinkVisible() {
        return !driver.findElements(editPhoneNumberLink).isEmpty() && driver.findElement(editPhoneNumberLink).isDisplayed();
    }

    public void tapEditLink() {
        driver.findElement(editPhoneNumberLink).click();
    }

    public boolean isTermsVisible() {
        return isTermsLinkVisible();
    }

    public boolean isPrivacyVisible() {
        return isPrivacyLinkVisible();
    }
}
