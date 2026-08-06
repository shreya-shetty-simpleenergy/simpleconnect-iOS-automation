package tests;

import base.LoggedInBaseTest;
import net.bytebuddy.implementation.auxiliary.MethodCallProxy;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ControlCenterPage;

public class ControlCenterTest extends LoggedInBaseTest {

    ControlCenterPage control;


    @BeforeMethod
    public void setUpControlCenterPage() {
        control = new ControlCenterPage(driver);
    }

    @Test(priority = 1)
    public void verifyControlsTextDisplayed() {
        Assert.assertTrue(control.isControlsTextDisplayedInTheBottomSheet(),"Battery bottom sheet opened");
    }

    @Test(priority = 2)
    public void verifyNotificationsIconIsDisplayed() {
        Assert.assertTrue(control.isNavigationIconDisplayed(),"Navigation Icon is displayed in the control center");
    }
    @Test(priority = 3)
    public void verifyControlCenterBottomSheetDragUp() {
        control.dragControlCenterBottomSheetUp();
    }
    @Test(priority = 4)
    public void verifyNotificationsIconTap() {
        control.tapOnNavigationIcon();
        control.backButtonTap();
    }
    @Test(priority = 5)
    public void verifyMuteSoundsControlsDisplayed() {
        Assert.assertTrue(control.isMuteSoundsOptionDisplayed(),"Mute sounds controls is displayed in the control center");
    }
    @Test(priority = 6)
    public void verifyMuteSoundsToggleOn() {
//        control.dragControlCenterBottomSheetUp();
        control.tapOnMuteSounds();
        System.out.println("Mute sounds button turned on");
    }
    @Test(priority = 7)
    public void verifyMuteSoundsToggleOff() {
        control.tapOnMuteSounds();
        System.out.println("Mute sounds button turned off");
    }
    @Test(priority = 8)
    public void verifyMuteSoundsToastMessageIsDisplayedForOnState() {
        control.tapOnMuteSounds();
        control.isMuteSoundsToastMessageDisplayed();
    }
    @Test(priority = 9)
    public void verifyMuteSoundsToastMessageIsDisplayedForOffState() {
        control.tapOnMuteSounds();
        control.isMuteSoundsToastMessageDisplayed();
    }
    @Test(priority = 10)
    public void verifyIncognitoControlsDisplayed() {
        Assert.assertTrue(control.isIncognitoOptionDisplayed(),"Incognito option displayed in the control center");
    }
    @Test(priority = 11)
    public void verifyIncognitoToggleOn() {
        control.tapIncognitoOption();
    }
    @Test(priority = 12)
    public void verifyIncognitoToggleOff() {
        control.tapIncognitoOption();
    }
    @Test(priority = 13)
    public void verifyIncognitoToastMessageDisplayedForOnState() {
        control.tapIncognitoOption();
        control.isIncognitoToastMessageDisplayed();
    }
    @Test(priority = 14)
    public void verifyIncognitoToastMessageDisplayedForOffState() {
        control.tapIncognitoOption();
        control.isIncognitoToastMessageDisplayed();
    }
    @Test(priority = 15)
    public void verifyDnDOptionIsDisplayed() {
        Assert.assertTrue(control.isDnDOptionDisplayed(),"DND option is displayed in the control center");
    }
    @Test(priority = 16)
    public void verifyDnDToggleOn() {
        control.tapDnDOption();
    }
    @Test(priority = 17)
    public void verifyDnDToggleOff() {
        control.tapDnDOption();
    }
    @Test(priority = 18)
    public void verifyDnDToastMessageDisplayedForOnState() {
        control.tapDnDOption();
        control.isDnDToastMessageDisplayed();
    }
    @Test(priority = 19)
    public void verifyDnDToastMessageDisplayedForOffState() {
        control.tapDnDOption();
        control.isDnDToastMessageDisplayed();
    }
    @Test(priority = 20)
    public void verifyWelcomeLightsOptionIsDisplayed() {
        Assert.assertTrue(control.isWelcomeLightsOptionDisplayed(),"Welcome lights option is displayed in the control center");
    }
    @Test(priority = 21)
    public void verifyWelcomeLightsLabelIsDisplayed() {
        control.isWelcomeLightsLabelDisplayed();
    }
    @Test(priority = 22)
    public void verifyWelcomeLightsIconIsDisplayed() {
        Assert.assertTrue(control.isWelcomeLightsIconDisplayed(),"Welcome lights icon is displayed");
    }
    @Test(priority = 23)
    public void verifyWelcomeLightsToggleOn() {
        control.tapWelcomeLightsBtn();
    }
    @Test(priority = 24)
    public void verifyWelcomeLightsToggleOff() {
        control.tapWelcomeLightsBtn();
    }
    @Test(priority = 25)
    public void verifyWelcomeLightsToastMessageDisplayedForOnState() {
        control.tapWelcomeLightsBtn();
        control.isWelcomeLightsToastMessageDisplayed();
    }
    @Test(priority = 26)
    public void verifyWelcomeLightsToastMessageDisplayedForOffState() {
        control.tapWelcomeLightsBtn();
        control.isWelcomeLightsToastMessageDisplayed();
    }
    @Test(priority = 27)
    public void verifyExitLightsOptionIsDisplayed() {
        Assert.assertTrue(control.isExitLightsOptionDisplayed(),"Exit lights option is displayed in the control center");
    }
    @Test(priority = 28)
    public void verifyExitLightsLabelIsDisplayed() {
        control.isExitLightsLabelDisplayed();
    }
    @Test(priority = 29)
    public void verifyExitLightsIconIsDisplayed() {
        Assert.assertTrue(control.isExitLightsIconDisplayed(),"Exit lights icon is displayed");
    }
    @Test(priority = 30)
    public void verifyExitLightsToggleOn() {
        control.tapExitLightsBtn();
    }
    @Test(priority = 31)
    public void verifyExitLightsToggleOff() {
        control.tapExitLightsBtn();
    }
    @Test(priority = 32)
    public void verifyExitLightsToastMessageDisplayedForOnState() {
        control.tapExitLightsBtn();
        control.isExitLightsToastMessageDisplayed();
    }
    @Test(priority = 33)
    public void verifyExitLightsToastMessageDisplayedForOffState() {
        control.tapExitLightsBtn();
        control.isExitLightsToastMessageDisplayed();
    }
    @Test(priority = 34)
    public void verifyWelcomeLightsBottomSheetOpens() {
        control.longPressWelcomeLightsCard();
        System.out.println("Welcome lights bottom sheet displayed");
    }
    @Test(priority = 35)
    public void verifyWelcomeLightsIconIsDisplayedInBottomSheet() {
        Assert.assertTrue(control.isWelcomeLightsIconDisplayedInBottomSheet(),"Welcome lights icon is displayed in the welcome lights bottom sheet");
    }
    @Test(priority = 36)
    public void verifyWelcomeLightsTitleDisplayedInBottomSheet() {
        control.isWelcomeLightsTitleDisplayedInBottomSheet();
    }
    @Test(priority = 37)
    public void verifyWelcomeLightsSubtitleDisplayedInBottomSheet() {
        control.isWelcomeLightsSubtitleDisplayedInBottomSheet();
    }
    @Test(priority = 38)
    public void verifyEnabledTextDisplayedInBottomSheet() {
        control.isEnabledTextDisplayed();
    }
    @Test(priority = 39)
    public void verifyWelcomeLightsToggleTurnedOnAndOff() {
        control.enableWelcomeLightToggle();
        System.out.println("Toggle turned on");

        control.disableWelcomeLightToggle();
        System.out.println("Toggle turned off");
    }
    @Test(priority = 40)
    public void verifyWelcomeLightsBottomSheetClose() {
        control.tapWelcomeLightsBottomSheetClose();
        System.out.println("Bottom sheet closed");
    }
    @Test(priority = 41)
    public void verifyInfoTextDisplayedInWelcomeLightsBSheet() {
        control.longPressWelcomeLightsCard();
        control.isInfoTextDisplayed();
    }
    @Test(priority = 42)
    public void verifyInfoIconDisplayedInWelcomeLightsBSheet() {
        Assert.assertTrue(control.isInfoIconDisplayed(),"Info icon is displayed in the bottom sheet");
        control.tapWelcomeLightsBottomSheetClose();
    }
    @Test(priority = 43)
    public void verifyGeofenceCardIsDisplayedInControlCenter() {
        Assert.assertTrue(control.isGeofenceCardDisplayed());
        System.out.println("Geofence card is displayed in the control center");
    }
    @Test(priority = 44)
    public void verifyGeofenceWhenVehicleLocationUnavailable() {
        control.tapGeofenceCard();
        control.isLocUnavailableToastMessageDisplayed();
    }
    @Test(priority = 45)
    public void verifyGeofenceWhenIncognitoEnabled() {
        control.tapIncognitoOption();
        control.tapGeofenceCard();
        control.isIncognitoEnabledToastMessageDisplayed();
    }
    @Test(priority = 46)
    public void verifyGeofenceActiveState(){
        Assert.assertTrue(control.isGeofenceActiveTextDisplayed());
        System.out.println("Active text is displayed");
    }
    @Test(priority = 47)
    public void verifyGeofenceCardWhenActive() {
        control.tapIncognitoOption();
        control.tapGeofenceCard();
        System.out.println("Navigated to geofence active screen");
        //add tap back button step
    }
    @Test(priority = 48)
    public void verifyGeofenceCardHasDescriptionText() {
        control.isGeofenceDescriptionTextDisplayed();
    }
    @Test(priority = 49)
    public void verifySuperShareCardIsDisplayed() {
        Assert.assertTrue(control.isSuperShareCardDisplayed());
        System.out.println("Super share card is displayed");
        control.isSuperShareDescDisplayed();
    }
    @Test(priority = 50)
    public void verifyTapOnSuperShareCard() {
        control.tapOnSuperShareCard();
        System.out.println("Navigated to super share screen");

        control.swipeBackFromLeftEdge();
        System.out.println("Returned to control center");
    }
    @Test(priority = 51)
    public void verifySuperShareIsSet() {
        control.tapOnSuperShareCard();
        System.out.println("Navigated to super share screen");

        control.setSuperShare();
        System.out.println("Super share is active");

        control.tapSharingScreenClose();
        System.out.println("Returned to super share active screen");

        control.swipeBackFromLeftEdge();
        System.out.println("Returned to control center");
    }
    @Test(priority = 52)
    public void verifySuperShareIsActive() {
        Assert.assertTrue(control.isSuperShareActive());
        System.out.println("Active text is displayed");
    }
    @Test(priority = 53)
    public void verifySuperShareCardTapInActiveState() {
        control.tapOnSuperShareCard();
        System.out.println("Navigated to super share active screen");

        control.swipeBackFromLeftEdge();
    }
    @Test(priority = 54)
    public void verifySuperShareCardTapWhenIncognitoEnabled() throws InterruptedException {
        control.tapIncognitoOption();
        System.out.println("Incognito mode is enabled");

        Thread.sleep(3000);
        control.tapOnSuperShareCard();

        control.isIncognitoToastMessageDisplayedForSuperShare();
        System.out.println("Toast message is displayed");
    }
    @Test(priority = 55)
    public void verifyLocUnavailableToastForSuperShare() {
        control.tapOnSuperShareCard();

        control.isLocUnavailableToastMessageDisplayed();
        System.out.println("Toast message is displayed");
    }
    @Test(priority = 56)
    public void verifyWhenNotificationsArePresent() {
        control.isNeedAttentionTextDisplayed();
        System.out.println("Needs attention text is displayed when notifications are present");
    }
    @Test(priority = 57)
    public void verifyTappingOnNotification() {
        control.tapOnNotifications();
        System.out.println("Navigated to notification screen");
    }
    @Test(priority = 58)
    public void verifyMuteSoundsTapWhenVehicleIsNotActive() {
        control.tapOnMuteSounds();

        control.isVehicleNotActiveToastDisplayed();
        System.out.println("Vehicle not active toast message is displayed");
    }
    @Test(priority = 59)
    public void verifyIncognitoTapWhenVehicleIsNotActive() {
        control.tapIncognitoOption();

        control.isVehicleNotActiveToastDisplayed();
        System.out.println("Vehicle not active toast message is displayed");
    }
    @Test(priority = 60)
    public void verifyDnDTapWhenVehicleIsNotActive() {
        control.tapDnDOption();

        control.isVehicleNotActiveToastDisplayed();
        System.out.println("Vehicle not active toast message is displayed");
    }
    @Test(priority = 61)
    public void verifyWelcomeLightsTapWhenVehicleIsNotActive() {
        control.tapWelcomeLightsBtn();

        control.isVehicleNotActiveToastDisplayed();
        System.out.println("Vehicle not active toast message is displayed");
    }
    @Test(priority = 62)
    public void verifyExitLightsTapWhenVehicleIsNotActive() {
        control.tapExitLightsBtn();

        control.isVehicleNotActiveToastDisplayed();
        System.out.println("Vehicle not active toast message is displayed");
    }
    @Test(priority = 63)
    public void verifyControlsBottomSheetClose() {
        control.dragBottomSheetDown();
        System.out.println("Bottom sheet closed");
    }
    @Test(priority = 64)
    public void verifyLongPressOnExitLights() {
        control.dragControlCenterBottomSheetUp();
        control.longPressExitLightsCard();
        System.out.println("Navigated to exit lights screen");
    }
    @Test(priority = 65)
    public void verifyExitLightsScreenTitle() {
//        control.tapExitLightsBtn();
//        System.out.println("Navigated to Exit Lights Screen");

        Assert.assertTrue(control.isExitLightsTitleDisplayed());
        System.out.println("Exit lights title is displayed");
    }
    @Test(priority = 66)
    public void verifyExitLightsDescriptionTextDisplayed() {
        control.isExitLightsDescTextDisplayed();
        System.out.println("Text is displayed");
    }
    @Test(priority = 67)
    public void verifyKeepHeadlightToggleDisplayed() {
        Assert.assertTrue(control.isToggleDisplayed());
    }
    @Test(priority = 68)
    public void verifyExitLightToggleOn() {
        control.enableKeepHeadlight();
        System.out.println("Exit lights enabled");
    }
    @Test(priority = 69)
    public void verifyExitLightToggleOff() {
        control.disableKeepHeadlight();
        System.out.println("Exit lights disabled");

        control.swipeBackFromLeftEdge();
    }
    @Test(priority = 70)
    public void verifyTappingOnControlsUpArrow() {
        control.tapOnNotifications();
        control.tapOnControlsUpArrow();
        System.out.println("Notifications are collapsed and returned to control center");
    }
    @Test(priority = 71)
    public void verifyExitLightsInfoIconAndTextIsDisplayed() {
        control.longPressExitLightsCard();

        Assert.assertTrue(control.isExitLightsInfoIconDisplayed());
        System.out.println("Info icon is displayed");

        control.isExitLightInfoTextDisplayed();
        System.out.println("Info text is displayed");

        control.swipeBackFromLeftEdge();
    }
    @Test(priority = 72)
    public void verifyExitLightBackAction() {
        control.longPressExitLightsCard();
        System.out.println("Navigated to exit lights screen");

        control.tapExitLightsBackButton();
        System.out.println("Returned to control center");
    }
    @Test(priority = 73)
    public void verifyTimePeriodSliderDrag() throws InterruptedException {
        control.longPressExitLightsCard();

        control.enableKeepHeadlight();

        control.setExitLightsTimePeriod(10);

        control.tapSaveButton();
    }
    @Test(priority = 73)
    public void verifyExitLightsVideoIsDisplayed() {
        Assert.assertTrue(control.isExitLightsVideoDisplayed());
        System.out.println("Exit lights video is displayed");
    }





}
