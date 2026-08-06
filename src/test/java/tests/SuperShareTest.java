package tests;

import base.LoggedInBaseTest;
import com.beust.ah.A;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.checkerframework.checker.index.qual.PolyUpperBound;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ChargingHistoryPage;
import pages.SuperSharePage;

import java.awt.*;
import java.util.SortedMap;

public class SuperShareTest extends LoggedInBaseTest {
    SuperSharePage superShare;


    @BeforeMethod
    public void setUpSuperSharePage() {
        superShare = new SuperSharePage(driver);
    }

    @Test(priority = 1)
    public void verifyControlsCanBeDraggedUp() {
        superShare.dragControlCenterBottomSheetUp();
        System.out.println("Controls section dragged upward");
    }
    @Test(priority = 2)
    public void verifySuperShareCard() {
        superShare.isSuperShareCardDisplayed();
        System.out.println("Super share card is displayed in the control center");
    }
    @Test(priority = 3)
    public void verifySubtitleTextDisplayed(){
        superShare.isSubtitleDisplayed();
        System.out.println("Real-time location tracking is displayed");
    }
    @Test(priority = 4)
    public void verifySuperShareIconDisplayed(){
        superShare.isSuperShareIconDisplayed();
        System.out.println("Super share icon is displayed");
    }
    @Test(priority = 5)
    public void verifyNavigationIconVisibleAndClickable(){
        Assert.assertTrue(superShare.isNavigationIconDisplayed());
        System.out.println("Navigation icon is visible in the super share card");

        superShare.tapNavigationIcon();
        System.out.println("Navigation icon is clickable");

        superShare.swipeBackFromLeftEdge();
    }

    @Test(priority = 6)
    public void verifyNavigationIconTap() {
        superShare.tapNavigationIcon();
        System.out.println("Redirected to Super Share screen");

        superShare.swipeBackFromLeftEdge();
    }
    @Test(priority = 7)
    public void verifySuperShareCardTap(){
        superShare.tapSuperShareCard();
        System.out.println("Tapped on super share card");
    }
    @Test(priority = 8)
    public void verifyIsActiveTextDisplayed(){
//        superShare.tapSuperShareCard();
//        System.out.println("Super share screen opened");
//
//        superShare.tapIAgreeCheckbox();
//        System.out.println("Tapped on I agree checkbox");
//
//        superShare.tapShareButton();
//        System.out.println("Super share is active");
//
//        superShare.tapCloseInShare();
//        System.out.println("Closed the share screen");

        superShare.setSuperShare();

        superShare.swipeBackFromLeftEdge();

        Assert.assertTrue(superShare.isActiveTextDisplayed());
        System.out.println("Active text is displayed");
    }
    @Test(priority = 9)
    public void verifySuperShareCardWhenIncognitoIsOn() {
        superShare.tapIncognitoOption();
        System.out.println("Incognito Enabled");

        superShare.tapSuperShareCard();
        superShare.isIncognitoToastMessageDisplayedForSuperShare();
        System.out.println("Toast message is displayed");

        superShare.tapIncognitoOption();
        System.out.println("Incognito Disabled");
    }
    @Test (priority = 10)
    public void verifyMapViewIsDisplayedInSuperShareScreen() {
        superShare.tapSuperShareCard();

        superShare.tapStopSharingButton();
        Assert.assertTrue(superShare.isMapViewDisplayed());
        System.out.println("Map view is displayed in the super share screen");
    }
    @Test (priority = 11)
    public void verifyVehicleIconIsDisplayed() {
        Assert.assertTrue(superShare.isVehicleIconDisplayed());
        System.out.println("A scooter icon is displayed in the map");
    }
    @Test (priority = 12)
    public void verifyScooterNameIsDisplayed() {
        superShare.isVehicleNameDisplayed();
        System.out.println("Vehicle Name is displayed");
    }
    @Test (priority = 13)
    public void verifyScooterLocationIsDisplayed() {
        superShare.isVehicleLocationDisplayed();
        System.out.println("Vehicle location is displayed");
    }
    @Test (priority = 14)
    public void verifySuperShareTitleAndSuperShareIconDisplayedInBS() {
        Assert.assertTrue(superShare.isSuperShareTitleDisplayed());
        System.out.println("Super Share title is displayed in the super share bottom sheet");

        Assert.assertTrue(superShare.isSuperShareIconDisplayedInBS());
        System.out.println("Super share icon is displayed in the super sheet bottom sheet");
    }
    @Test (priority = 15)
    public void verifyDescIsDisplayedInTheBottomSheet() {
        superShare.isDescTextDisplayedInBottomSheet();
        System.out.println("Description is displayed");
    }
    @Test (priority = 16)
    public void verifySelectDurationFieldIsDisplayed() {
        Assert.assertTrue(superShare.isDurationFieldDisplayed());
        System.out.println("Select Duration field is displayed");
    }
    @Test (priority = 17)
    public void verifyDefaultDurationIsThirtyMinutes() {

        Assert.assertEquals(
                superShare.getSelectedDuration(),
                "30 minutes",
                "Default selected duration should be 30 minutes.");
        System.out.println("By default 30 minutes is displayed");
    }
    @Test (priority = 18)
    public void verifyDropDownIconIsVisibleAndClickable() {
        Assert.assertTrue(superShare.isDropDownIconDisplayed());
        System.out.println("Dropdown icon is displayed");

        superShare.tapDropDownIcon();
        System.out.println("Dropdown icon is clickable");

        superShare.tapSelectDurationBottomSheetClose();
    }
    @Test (priority = 19)
    public void verifyClickingOnSelectDurationField() {
        superShare.tapSelectDuration();
        Assert.assertTrue(superShare.isSelectDurationBottomSheetDisplayed());
        System.out.println("Select duration bottom sheet is displayed");
    }
    @Test (priority = 20)
    public void verifyTheOptionsDisplayedInSelectDuration() {
        superShare.areAll3OptionsDisplayed();
        System.out.println("All 3 options are displayed");
    }
    @Test (priority = 21)
    public void verifyDurationIsDisplayedInMinutesAndHours() {
        Assert.assertTrue(superShare.isDurationInMinutesDisplayed());
        System.out.println("Duration is displayed in minutes");

        Assert.assertTrue(superShare.isDurationInHoursDisplayed());
        System.out.println("Duration is displayed in hours");

        superShare.tapSelectDurationBottomSheetClose();
    }
    @Test (priority = 22)
    public void verifyDefaultSelectedDurationIsThirtyMinutes() {

        Assert.assertEquals(
                superShare.getByDefaultSelectedDuration(),
                "30 minutes",
                "Default selected duration should be 30 minutes.");
        System.out.println("By default 30 minutes is selected");
    }

    @Test (priority = 23)
    public void verifyDurationCanBeSelectedInTheBottomSheet() {
        superShare.selectOption2InSelectDuration();
        Assert.assertTrue(superShare.isTickMarkDisplayed());
        System.out.println("A tick mark is displayed next to the selected duration");
    }

    @Test (priority = 24)
    public void verifyCloseIconIsVisibleAndClickableInBS() {
        Assert.assertTrue(superShare.isSelectDurationBottomSheetCloseDisplayed());
        System.out.println("Close icon is visible");

        superShare.tapSelectDurationBottomSheetClose();
        System.out.println("Close icon is clickable and the bottom sheet is closed");
    }

    @Test (priority = 25)
    public void verifyTermsAndConditionsIsVisibleAndClickable() {
        Assert.assertTrue(superShare.isTermsAndConditionsDisplayed());
        System.out.println("Terms and Conditions is visible");

        superShare.tapTermsAndConditions();
        System.out.println("Navigated to terms and conditions page in browser");

        superShare.switchBackToSimpleConnect();
    }
    @Test (priority = 26)
    public void verifyShareButtonIsVisibleAndClickable() {
        Assert.assertTrue(superShare.isShareButtonDisplayed());
        System.out.println("Share button is visible");

        superShare.tapOnTnCRadioButton();
        superShare.tapOnShareButton();
        System.out.println("Share button is clickable and it navigates to a bottom sheet with all the apps");

        superShare.tapCloseInShare();
    }
    @Test (priority = 27)
    public void verifyBySharingTheLink() {
        superShare.linkSharing();
        System.out.println("A link is shared to the selected contact");
    }
    @Test (priority = 28)
    public void verifySuperShareIsSet() {
        Assert.assertTrue(superShare.isStopSharingButtonDisplayed());
        System.out.println("Super share is set");

        superShare.swipeBackFromLeftEdge();
    }
    @Test (priority = 29)
    public void verifySuperShareIsActive() {
        Assert.assertTrue(superShare.isActiveTextDisplayed());
        System.out.println("Active text is displayed and the Super Share icon along with the active is displayed in green color in the feature card");
    }
    @Test (priority = 30)
    public void verifyStopSharingButtonIsVisibleAndClickable() {
        superShare.tapSuperShareCard();

        Assert.assertTrue(superShare.isStopSharingButtonDisplayed());
        System.out.println("Stop sharing button should be visible");

        superShare.tapStopSharingButton();
        System.out.println("Stop sharing button is clickable");

        Assert.assertTrue(superShare.isStopSharingBottomSheetDisplayed());
        System.out.println("A cancel confirmation bottom sheet is displayed");
    }
    @Test (priority = 31)
    public void verifyTheTextInTheStopSharingBottomSheet() {
        superShare.tapStopSharingButton();
        superShare.isConfirmationTextDisplayed();
        System.out.println("Confirmation text is displayed");
    }
    @Test (priority = 32)
    public void verifyCancelButtonIsVisibleAndClickable() {
        superShare.tapStopSharingButton();
        Assert.assertTrue(superShare.isCancelButtonDisplayed());
        System.out.println("Cancel button is visible");

        superShare.tapCancelButton();
        System.out.println("Cancel button is clickable");
    }
    @Test (priority = 33)
    public void verifyCloseIconIsVisibleAndClickableInStopSharingBS() {
        superShare.tapStopSharingButton();
        Assert.assertTrue(superShare.isCloseIconDisplayedInStopSharingBS());
        System.out.println("Close icon is visible");

        superShare.tapStopSharingBottomSheetClose();
        System.out.println("Close icon is clickable and bottom sheet closed");
    }
    @Test (priority = 34)
    public void verifyByClickingOnShareIconWhenSuperShareIsSet() {
        superShare.tapShareIcon();
        Assert.assertTrue(superShare.isShareScreenDisplayed());
        System.out.println("Share screen is opened and the link can be shared");

        superShare.tapStopSharingBottomSheetClose();
    }
    @Test (priority = 35)
    public void verifyByOpeningTheLinkInTheBrowser() {
        superShare.tapShareIcon();

        superShare.openChrome();

        superShare.tapOnOpenInChrome();

        superShare.enterInputsIntoUserNameAndPwdInBrowserView();

        superShare.tapSignInWebView();
        System.out.println("Super Share Webview is displayed");

        System.out.println("Super share web view is displayed");

        superShare.switchBackToSimpleConnect();
    }
    @Test (priority = 36)
    public void verifyVehicleIconAndLocationDisplayedInWebView() {

        superShare.navigateToSuperShareWebView();

        Assert.assertTrue(superShare.isVehLocationDisplayedInWebView());
        System.out.println("Vehicle location is displayed");

        Assert.assertTrue(superShare.isVehIconDisplayedInWebView());
        System.out.println("Vehicle icon is displayed in the map screen");

        superShare.switchBackToSimpleConnect();
    }
    @Test (priority = 37)
    public void verifySuperShareTitleDisplayedInWebPage() {
        superShare.navigateToSuperShareWebView();

        Assert.assertTrue(superShare.isSuperShareTextDisplayedInWebPage());
        System.out.println("Super Share title is displayed in the webpage");

        superShare.switchBackToSimpleConnect();
    }
    @Test (priority = 38)
    public void verifyLiveUntilTextAndIconDisplayedInWebPage() {
        superShare.navigateToSuperShareWebView();

        Assert.assertTrue(superShare.isLiveUntilTextDisplayedInWebPage());
        System.out.println("Live until text is displayed in the web view");

        Assert.assertTrue(superShare.isLiveUntilIconDisplayedInWebPage());
        System.out.println("Live until icon is displayed in the web view");

        superShare.switchBackToSimpleConnect();
    }




}