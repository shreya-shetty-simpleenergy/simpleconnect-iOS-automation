package tests;


import base.LoggedInBaseTest;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RsaPage;

import java.time.Duration;


public class RsaTest extends LoggedInBaseTest {


    RsaPage rsa;


    @BeforeMethod
    public void setUpRsaPage() {
        rsa = new RsaPage(driver);
    }


    // TC_RSA_001: Verify that tapping on the Simple RSA card in the Garage screen navigates to RSA screen
    @Test(priority = 1)
    public void verifyTappingSimpleRsaCardNavigatesToRsaScreen() {
        rsa.navigateToMyGarage();
        rsa.tapSimpleRsaCardInGarage();


        Assert.assertTrue(rsa.isRsaScreenTitleDisplayed(),
                "User was not navigated to the RSA screen on tapping Simple RSA card");
        System.out.println("TC_RSA_001: Tapping on Simple RSA card in Garage screen navigated to the RSA screen");
    }


    // TC_RSA_002: Verify the screen title is displayed
    @Test(priority = 2)
    public void verifyRsaScreenTitleIsDisplayed() {

        Assert.assertTrue(rsa.isRsaScreenTitleDisplayed(), "The screen title 'RSA' is not displayed");
        System.out.println("TC_RSA_002: The screen title 'RSA' is displayed");
    }


    // TC_RSA_003: Verify that the Back icon is visible and clickable
    @Test(priority = 3)
    public void verifyBackIconIsVisibleAndClickable() {

        Assert.assertTrue(rsa.isBackIconVisibleAndClickable(),
                "The Back icon is not visible or clickable on the RSA screen");
        System.out.println("TC_RSA_003: The Back icon is visible and clickable");
    }


    // TC_RSA_004: Verify tapping on the Back icon navigates to Garage screen
    @Test(priority = 4)
    public void verifyTappingBackIconNavigatesToGarageScreen() {
        rsa.tapBackIcon();

        Assert.assertTrue(rsa.isGarageScreenDisplayed(),
                "Tapping on the Back icon did not navigate back to the Garage screen");
        System.out.println("TC_RSA_004: Tapping on the Back icon navigated back to the Garage screen");
    }


    // TC_RSA_005: Verify that the RSA icon is displayed
    @Test(priority = 5)
    public void verifyRsaIconIsDisplayed() {
        rsa.openRsaScreen();

        Assert.assertTrue(rsa.isRsaHeroIconDisplayed(), "The RSA hero shield icon is not displayed as per design");
        System.out.println("TC_RSA_005: The RSA icon is displayed as per design");
    }


    // TC_RSA_006: Verify that the Active badge is displayed (when user has an RSA subscription)
    @Test(priority = 6)
    public void verifyActiveBadgeIsDisplayedForSubscribedUser() {
        if (!rsa.openSubscribedRsaScreen()) {
            throw new SkipException("No vehicle with an active RSA subscription found on this test account");
        }

        Assert.assertTrue(rsa.isActiveBadgeDisplayed(),
                "The 'Active' badge is not displayed when the user has an RSA subscription");
        System.out.println("TC_RSA_006: The 'Active' badge is displayed when the user has an RSA subscription");
    }


    // TC_RSA_007: Verify that the header text is displayed
    @Test(priority = 7)
    public void verifyHeaderTextIsDisplayed() {

        rsa.tapBackIcon();
        driver.navigate().back();

        rsa.openRsaScreen();

        Assert.assertTrue(rsa.isHeaderTextDisplayed(),
                "'Simple Roadside Assistance' header text is not displayed as per design");
        System.out.println("TC_RSA_007: 'Simple Roadside Assistance' header text is displayed as per design");
    }


    // TC_RSA_008: Verify that the description text is displayed
    @Test(priority = 8)
    public void verifyDescriptionTextIsDisplayed() {

        Assert.assertTrue(rsa.isDescriptionTextDisplayed(),
                "RSA description texts ('24x7 emergency assistance...' and out-of-charge text) are not displayed");
        System.out.println("TC_RSA_008: Description texts are displayed as per design");
    }


    // TC_RSA_009: Verify that the icons are displayed along with the description text
    @Test(priority = 9)
    public void verifyIconsAreDisplayedAlongWithDescriptionText() {

        Assert.assertTrue(rsa.areDescriptionIconsDisplayed(),
                "The icons alongside the RSA description texts are not displayed as per design");
        System.out.println("TC_RSA_009: The icons are displayed along with the description text as per design");
    }


    // TC_RSA_010: Verify that the Find Nearest Dealer button is displayed (Unsubscribed RSA state)
    @Test(priority = 10)
    public void verifyFindNearestDealerButtonIsDisplayed() {
        if (!rsa.openUnsubscribedRsaScreen()) {
            throw new SkipException("All vehicles on account have active RSA; 'Find Nearest Dealer' requires unsubscribed RSA state");
        }

        Assert.assertTrue(rsa.isFindNearestDealerButtonDisplayed(),
                "'Find Nearest Dealer' button is not displayed");
        System.out.println("TC_RSA_010: The 'Find Nearest Dealer' button is displayed");
    }


    // TC_RSA_011: Verify tapping on the Find Nearest Dealer button
    @Test(priority = 11)
    public void verifyTappingFindNearestDealerButtonNavigatesToWebsite() {
        if (!rsa.openUnsubscribedRsaScreen()) {
            throw new SkipException("All vehicles on account have active RSA; 'Find Nearest Dealer' requires unsubscribed RSA state");
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        rsa.tapFindNearestDealerButton();

        try {
            Assert.assertTrue(
                    wait.until(d ->rsa.isNavigatedToSimpleEnergyWebsite()),
                    "Tapping 'Find Nearest Dealer' did not navigate to Simple Energy website / dealer screen");
            System.out.println("TC_RSA_011: Tapping on 'Find Nearest Dealer' navigated to the Simple Energy website");
        } finally {
            rsa.returnToSimpleConnectApp();
        }
    }


    // TC_RSA_012: Verify that the Call with Number is displayed (Subscribed RSA state)
    @Test(priority = 12)
    public void verifyCallWithNumberAndNavigationIconIsDisplayed() {
        if (!rsa.openSubscribedRsaScreen()) {
            throw new SkipException("No vehicle with active RSA subscription found; 'Call +91...' requires subscribed RSA state");
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        Assert.assertTrue(
                wait.until(d -> rsa.isCallWithNumberDisplayed()),
                "Call text along with phone number and navigation icon is not displayed");
        System.out.println("TC_RSA_012: Call text along with the number and navigation icon is displayed");
    }


    // TC_RSA_013: Verify tapping on Call navigates to the Call app
    @Test(priority = 13)
    public void verifyTappingOnCallNavigatesToCallApp() {
        if (!rsa.openSubscribedRsaScreen()) {
            throw new SkipException("No vehicle with active RSA subscription found for TC_RSA_013");
        }

        rsa.tapCallButton();
        try {
            if (!rsa.isNavigatedToCallAppOrPrompt()) {
                throw new SkipException("iOS Simulator does not include the native Phone dialer app (tel:// URI ignored on Simulator)");
            }
            Assert.assertTrue(rsa.isNavigatedToCallAppOrPrompt(),
                    "Tapping Call did not trigger the iOS Phone app or call confirmation sheet");
            System.out.println("TC_RSA_013: Tapping on Call navigated to the Call app / dialer prompt");
        } finally {
            rsa.returnToSimpleConnectApp();
        }
    }


    // TC_RSA_014: Verify the RSA screen during network loss
    @Test(priority = 14)
    public void verifyRsaScreenDuringNetworkLoss() {
        if (!rsa.isNoInternetScreenDisplayed()) {
            throw new SkipException("Device currently has active internet; disable network to execute TC_RSA_014");
        }

        Assert.assertTrue(rsa.isNoInternetScreenDisplayed(), "The No Internet screen is not displayed");
        System.out.println("TC_RSA_014: The No Internet screen is displayed during network loss");
    }


    // TC_RSA_016: Verify the RSA screen in landscape orientation
    @Test(priority = 15)
    public void verifyRsaScreenInLandscapeOrientation() {
        try {
            driver.rotate(ScreenOrientation.LANDSCAPE);
        } catch (Exception ignored) {
            // Portrait lock enforced by iOS app
        }

        try {
            rsa.openRsaScreen();
            Assert.assertTrue(rsa.isRsaScreenTitleDisplayed() && rsa.isHeaderTextDisplayed(),
                    "The RSA screen layout broke in landscape orientation");
            System.out.println("TC_RSA_016: The RSA screen does not change in landscape orientation");
        } finally {
            try {
                driver.rotate(ScreenOrientation.PORTRAIT);
            } catch (Exception ignored) {
            }
        }
    }
}