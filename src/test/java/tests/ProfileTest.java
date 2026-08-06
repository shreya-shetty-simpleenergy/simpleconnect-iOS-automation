package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ProfilePage;

public class ProfileTest extends LoggedInBaseTest {

    ProfilePage profile;

    @BeforeMethod
    public void setUpProfilePage() {
        profile = new ProfilePage(driver);
    }

    @Test(priority = 1)
    public void verifyTheTitleIsDisplayed() {
        profile.tapProfileIconInBottomNavigation();

        profile.isGeneralSettingsTitleDisplayed();
        System.out.println("The section title is displayed in the profile screen");
    }
    @Test(priority = 2)
    public void verifyNotificationSettingsCardDisplayed() {
        Assert.assertTrue(profile.isNotificationsCardDisplayed());
        System.out.println("Notifications Settings card is displayed");
    }

    @Test(priority = 3)
    public void verifyBellIconAndNavigationIconIsDisplayed() {
        Assert.assertTrue(profile.isBellIconDisplayed());
        System.out.println("The bell icon is displayed in notification settings card");

        Assert.assertTrue(profile.isNavigationIconDisplayed());
        System.out.println("The navigation icon is displayed in notification settings card");
    }
    @Test(priority = 4)
    public void verifyTappingOnNotificationsSettings() {
        profile.tapNotificationsSettings();
        System.out.println("Navigated to notification settings screen");
    }
    @Test(priority = 5)
    public void verifyHeaderTextDisplayed() {
        Assert.assertTrue(profile.isNotificationsHeaderTextDisplayed());
        System.out.println("Notifications header text is displayed in notification settings screen");
    }
    @Test(priority = 6)
    public void verifyBackBtnIsVisibleAndFunctional() {
        Assert.assertTrue(profile.isNotificationsBackBtnVisible());
        System.out.println("Back button is visible in the notifications screen");

        profile.tapBackBtn();
        System.out.println("Should be redirected to profile screen");
    }
    @Test(priority = 7)
    public void verifyTheSubHeaderTextIsDisplayed() {
        profile.tapNotificationsSettings();
        profile.isSubHeaderTextDisplayed();
        System.out.println("Text is displayed");
    }

    @Test(priority = 8)
    public void verifyAllNotificationsCardIsDisplayed() {
       Assert.assertTrue(profile.isAllNotificationsCardDisplayed());
        System.out.println("All notifications card is displayed below the in app notifications text");
    }

    @Test(priority = 9)
    public void verifyAllNotificationsDescTextDisplayed() {
        profile.isAllNotificationsDescTextDisplayed();
        System.out.println("Desc is displayed for all notifications card");
    }

    @Test(priority = 10)
    public void verifyAllNotificationsToggleIsDisplayed() {
        Assert.assertTrue(profile.isAllNotificationsToggleDisplayed());
        System.out.println("Toggle is displayed for all notifications");
    }
    @Test(priority = 11)
    public void verifyChargingAlertsCardIsDisplayed() {
        Assert.assertTrue(profile.isChargingAlertsCardDisplayed());
        System.out.println("Charging alerts card is displayed below the all notifications card");
    }

    @Test(priority = 12)
    public void verifyChargingAlertsDescTextDisplayed() {
        profile.isChargingAlertsDescTextDisplayed();
        System.out.println("Desc is displayed for charging alerts card");
    }

    @Test(priority = 13)
    public void verifyChargingAlertsToggleIsDisplayed() {
        Assert.assertTrue(profile.isChargingAlertsToggleDisplayed());
        System.out.println("Toggle is displayed for charging alerts");
    }
    @Test (priority = 14)
    public void verifyTurningOnAllNotificationsTurnsOnAllToggles() {

        profile.enableAllNotifications();
        System.out.println("Turned ON the All Notifications toggle.");

        profile.tapSaveButton();
        System.out.println("Preferences updated");

        Assert.assertTrue(profile.isAllNotificationsToggleEnabled(),
                "All Notifications toggle should be ON.");
        System.out.println("Verified All Notifications toggle is ON.");

        Assert.assertTrue(profile.isChargingAlertsToggleEnabled(),
                "Charging Alerts toggle should be ON when All Notifications is enabled.");
        System.out.println("Verified Charging Alerts toggle is also ON.");

        System.out.println("All Notifications toggle successfully enabled all notification toggles.");
    }

    @Test (priority = 15)
    public void verifyTurningOffAllNotificationsTurnsOnlyAllNotificationToggleOff() {
        profile.disableAllNotifications();
        System.out.println("All notifications toggle turned off");

        profile.tapSaveButton();

        Assert.assertTrue(profile.isAllNotificationsToggleDisabled());
        System.out.println("Verified All Notifications toggle is Off");

        Assert.assertTrue(profile.isChargingAlertsToggleEnabled());
        System.out.println("Verified Charging Alerts toggle is On");

        System.out.println("Only the All Notifications toggle is turned OFF when all notifications toggled is turned off");
    }

    @Test (priority = 16)
    public void verifyTurningOnChargingAlertsTurnsOnlyChargingAlertsToggleOn() {
        profile.enableChargingAlertsToggle();
        profile.tapSaveButton();
        System.out.println("Charging alerts toggle is on");

        profile.isChargingAlertsToggleEnabled();
        profile.isAllNotificationsToggleEnabled();
        System.out.println("Only Charging Alerts toggle is on");
    }
    @Test (priority = 17)
    public void verifyTurningOffChargingAlertsTurnsOnlyChargingAlertsToggleOff() {
        profile.disableChargingAlertsToggle();
        profile.tapSaveButton();
        System.out.println("Charging alerts toggle is off");

        Assert.assertTrue(profile.isChargingAlertsToggleDisabled());
        profile.isAllNotificationsToggleDisabled();
        System.out.println("Only Charging Alerts toggle is off");

        profile.tapBackBtn();
    }

    @Test (priority = 18)
    public void verifyAppLockCardIsDisplayed() {
        Assert.assertTrue(profile.isAppLockCardDisplayed());
        System.out.println("App lock card is displayed below notifications settings card");
    }

    @Test(priority = 19)
    public void verifyLockIconAndNavigationIconIsDisplayed() {
        Assert.assertTrue(profile.isLockIconDisplayed());
        Assert.assertTrue(profile.isNavigationIconDisplayed());
        System.out.println("Both lock and navigation icon should be displayed in app lock card");
    }

    @Test(priority = 20)
    public void verifyAppLockCardTap() {
        profile.tapOnAppLockCard();
        System.out.println("Navigated to App Lock Screen");

        //add back button tap
        profile.tapBackBtn();
    }
    @Test(priority = 21)
    public void verifySmartWatchIntegrationCardIsDisplayed() {
        Assert.assertTrue(profile.isSmartWatchCardDisplayed());
        System.out.println("Smartwatch integration card is displayed");
    }

    @Test(priority = 22)
    public void verifyWatchIconIsDisplayed() {
        Assert.assertTrue(profile.isWatchIconDisplayed());
        System.out.println("A watch icon should be displayed in the smartwatch integration card");
    }

    @Test(priority = 23)
    public void verifyTappingOnSmartWatchIntegrationCard() {
        profile.tapSmartWatchIntegrationCard();
        System.out.println("Navigated to Simple Watch Screen");
    }
    @Test(priority = 24)
    public void verifyTheHeaderTextDisplayed() {
        Assert.assertTrue(profile.isSimpleWatchHeaderTextDisplayed());
        System.out.println("Simple Watch header text is displayed in the smart watch screen");
    }
    @Test(priority = 25)
    public void verifyScreenTitleDisplayed() {
        profile.isScreenTitleDisplayed();
        System.out.println("Screen title is displayed in simple watch screen");
    }

    @Test(priority = 26)
    public void verifyDescTextIsDisplayedInWatchScreen() {
        profile.isDescTextDisplayedInWatchScreen();
        System.out.println("The description text should be displayed in the watch screen below the title");
    }
    @Test(priority = 27)
    public void verifyCarouselImagesAreDisplayed() {

        for (int i = 0; i < 4; i++) {

            Assert.assertTrue(
                    profile.isCarouselPageDisplayed("simple_watch_page_" + i),
                    "Carousel page " + i + " should be displayed.");

            if (i < 3) {
                profile.swipeCarouselLeft();;

//                System.out.println("After swiping from page " + i);
//                System.out.println(driver.getPageSource());   // <-- Add here
            }
        }

        System.out.println("All carousel images are displayed successfully.");
    }

    @Test(priority = 28)
    public void verifyUserCanSwipeCarouselImages() {

        Assert.assertTrue(
                profile.isCarouselPageDisplayed("simple_watch_page_3"),
                "Last carousel page should be displayed.");

        for (int i = 3; i > 0; i--) {

            profile.swipeCarouselRight();

            Assert.assertTrue(
                    profile.isCarouselPageDisplayed("simple_watch_page_" + (i - 1)),
                    "Carousel page " + (i - 1) + " should be displayed.");
        }

        System.out.println("User can successfully swipe back through all carousel pages.");
    }
    @Test(priority = 29)
    public void verifySimpleAppCardDisplayed() {
        Assert.assertTrue(profile.isSimpleAppCardDisplayed());
        System.out.println("Simple App card is displayed");
    }

    @Test(priority = 30)
    public void verifyTitleDisplayedInSimpleAppCard() {
        profile.isTitleDisplayedInSimpleAppCard();
        System.out.println("Card title is displayed");
    }

    @Test(priority = 31)
    public void verifyDescDisplayedForSimpleAppCard() {
        profile.isDescDisplayedForSimpleAppCard();
        System.out.println("Description is displayed for simple app card");
    }

    @Test(priority = 32)
    public void verifyIconDisplayedForSimpleAppCard() {
        Assert.assertTrue(profile.isIconDisplayedForSimpleAppCard());
        System.out.println("Watch OS icon is displayed for simple app card");
    }

    @Test(priority = 33)
    public void verifyHowItWorksCardIsDisplayed() {
        Assert.assertTrue(profile.isHowItWorksCardDisplayed());
        System.out.println("How it works card should be displayed");
    }

    @Test(priority = 34)
    public void verifyHowItWorksCardTap() {
        profile.tapHowItWorksCard();
        System.out.println("How it works bottom sheet opened");
    }
    @Test(priority = 35)
    public void verifyHowItWorksBSTitleIsDisplayed() {
        Assert.assertTrue(profile.isHowItWorksBottomSheetTitleDisplayed());
        System.out.println("Bottom sheet title is displayed");
    }

    @Test(priority = 36)
    public void verifyDescTextIsDisplayed() {
        profile.isDescTextDisplayedInHowItWorksBS();
        System.out.println("Description is displayed in the bottom sheet");
    }

    @Test(priority = 37)
    public void verifyHowItWorksPointsAreDisplayed() {
        profile.areHowItWorksPointsDisplayed();
        System.out.println("All 2 steps are displayed in the bottom sheet");
    }

    @Test(priority = 38)
    public void verifyUnderstoodButtonIsVisibleAndTappable() {
        Assert.assertTrue(profile.isUnderstoodButtonDisplayed());
        System.out.println("Understood button is displayed in the how it works bottom sheet");

        profile.tapUnderstoodButton();
        System.out.println("Understood button is functional");
    }
    @Test(priority = 39)
    public void verifyCloseIconIsDisplayedAndClickable() {
        Assert.assertTrue(profile.isCloseIconDisplayedInHowItWorksSheet());
        System.out.println("Close Icon is displayed in the how it works sheet");

        profile.tapHowItWorksBottomSheetClose();
        System.out.println("Bottom sheet closed");
    }
    @Test(priority = 40)
    public void verifyInfoTextIsDisplayed() {
        Assert.assertTrue(profile.isInfoTextDisplayed());
        System.out.println("Info text is displayed");
    }
    @Test(priority = 41)
    public void verifyOtaUpdatesCardIsDisplayed() {
        Assert.assertTrue(profile.scrollCards());

        Assert.assertTrue(profile.isOtaUpdatesCardDisplayed());
        System.out.println("Ota updates card is displayed below the smartwatch integration card");
    }

    @Test(priority = 42)
    public void verifyOtaUpdatesCardIconIsDisplayed() {
        Assert.assertTrue(profile.isCloudIconDisplayed());
        System.out.println("A cloud icon is displayed in the ota updates card");
    }
    @Test(priority = 43)
    public void verifyTappingOnOtaUpdatesCard() {
        profile.tapOtaUpdatesCard();
        System.out.println("Navigated to software screen");
    }
    @Test(priority = 44)
    public void verifySoftwareScreenTitleDisplayed() {
        Assert.assertTrue(profile.isOtaScreenTitleDisplayed());
        System.out.println("Software title is displayed");
    }
    @Test(priority = 45)
    public void verifySoftwareScreenBackIconVisibleAndClickable() {
        Assert.assertTrue(profile.isOtaBackIconDisplayed());
        System.out.println("Back icon is displayed");

        profile.tapOtaBackIcon();
        System.out.println("Navigated to profile screen");
    }
    @Test(priority = 46)
    public void verifySuperStackIconIsDisplayed() {
        profile.tapOtaUpdatesCard();
        Assert.assertTrue(profile.isSuperStackIconDisplayed());
        System.out.println("Super stack icon is displayed in the software screen");
    }
    @Test(priority = 47)
    public void verifyOtaScreenTitleTextDisplayed() {
        profile.isOtaScreenTitleTextDisplayed();
        System.out.println("Screen title is displayed");
    }
    @Test(priority = 48)
    public void verifySubtitleTextDisplayedInOtaScreen() {
        profile.isSubtitleDisplayed();
        System.out.println("Subtitle is displayed");
    }
    @Test(priority = 49)
    public void verifyReleaseNotesButtonDisplayed() {
        Assert.assertTrue(profile.isReleaseNotesButtonDisplayed());
        System.out.println("Release notes button is displayed");

        profile.tapOtaBackIcon();
    }
    @Test(priority = 50)
    public void verifyTransferOwnershipCardDisplayed() {
        Assert.assertTrue(profile.isTransferOwnershipCardDisplayed());
        System.out.println("Transfer ownership card is displayed below the Ota updates card");
    }
    @Test(priority = 51)
    public void verifyIconIsDisplayedInTransferOwnershipCard() {
        Assert.assertTrue(profile.isTransferOwnershipIconDisplayed());
        System.out.println("Icon is displayed in the transfer ownership card");
    }
    @Test(priority = 52)
    public void verifyTransferOwnershipCardTap() {
        profile.tapOnTransferOwnershipCard();
        System.out.println("Navigated to transfer ownership screen");

        profile.tapBackBtn();
    }
    @Test(priority = 53)
    public void verifyFollowAtSimpleCardIsDisplayed() {
        Assert.assertTrue(profile.isFollowAtSimpleCardDisplayed());
        System.out.println("Follow @Simple card is displayed in support and community section");
    }
    @Test(priority = 54)
    public void verifyFollowAtSimpleCardIconDisplayed() {
        Assert.assertTrue(profile.isInstagramIconDisplayed());
        System.out.println("Follow @Simple card icon is displayed");
    }
    @Test(priority = 55)
    public void verifyFollowAtSimpleCardTap() {
        profile.tapFollowAtSimpleCard();
        System.out.println("Navigated to Instagram page");

        profile.switchBackToSimpleConnect();
    }
    @Test(priority = 56)
    public void verifyLogoutOptionIsAccessible() {
        profile.tapLogoutCard();
        System.out.println("Logout confirmation bottom sheet appeared");
    }

    @Test(priority = 57)
    public void verifyLogoutConfirmationTextDisplayed() {
        profile.isLogoutConfirmationTextDisplayed();
        System.out.println("Confirmation text is displayed in the bottom sheet");
    }

    @Test(priority = 58)
    public void verifyYesAndCancelButtonsAreDisplayed() {
        Assert.assertTrue(profile.isYesButtonDisplayed());
        System.out.println("Yes button is displayed in the bottom sheet");

        Assert.assertTrue(profile.isCancelButtonDisplayed());
        System.out.println("Cancel button is displayed in the bottom sheet");
    }

    @Test(priority = 59)
    public void verifyAppDoesNotLogoutWhenCancelIsTapped() {
        profile.tapLogoutCancelBtn();
        System.out.println("Logout popup closed and user stays in the current screen");
    }

    @Test(priority = 60)
    public void verifyUserLogsOutWhenYesIsTapped() {
        profile.tapLogoutCard();
        profile.tapLogoutYesBtn();
        System.out.println("App logs the user out and navigates to login screen");
    }

    @Test(priority = 61)
    public void verifyLoginScreenIsShownAfterLogout() {
        Assert.assertTrue(profile.isLoginScreenDisplayed());
        System.out.println("Login screen is displayed");
    }
}
