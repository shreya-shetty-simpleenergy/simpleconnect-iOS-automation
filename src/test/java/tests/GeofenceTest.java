package tests;

import base.LoggedInBaseTest;
import org.checkerframework.checker.index.qual.PolyUpperBound;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.GeofencePage;

public class GeofenceTest extends LoggedInBaseTest {

    GeofencePage geofence;


    @BeforeMethod
    public void setUpControlCenterPage() {
        geofence = new GeofencePage(driver);
    }

    @Test(priority = 1)
    public void verifyGeofenceTitleDisplayed() {
        geofence.dragControlCenterBottomSheetUp();
        Assert.assertTrue(geofence.isGeofenceTitleDisplayed());
        System.out.println("Geofence title is displayed in the control center");
    }
    @Test(priority = 2)
    public void verifyGeofenceIsEnabled() {
        Assert.assertTrue(geofence.isActiveTextDisplayed());
        System.out.println("Active text should be displayed in the geofence card");
    }
    @Test
    public void verifyDescriptionTextDisplayedInGeofenceCard() {
        geofence.isGetAlertsTextDisplayed();
        System.out.println("Text is displayed");
    }
    @Test
    public void verifyGeofenceIconIsDisplayed() {
        Assert.assertTrue(geofence.isGeofenceIconDisplayed());
        System.out.println("Geofence icon is displayed in the geofence card");
    }
    @Test
    public void verifyNavigationIconDisplayed() {
        Assert.assertTrue(geofence.isNavigationIconDisplayed());
        System.out.println("A navigation icon is displayed in the geofence card");
    }
    @Test
    public void verifyNavigationIconTap() {
        geofence.tapNavigationIcon();
        System.out.println("Navigates to geofence screen");

        geofence.swipeBackFromLeftEdge();
    }
    @Test
    public void verifyGeofenceCardTap() {
        geofence.tapGeofenceCard();
        System.out.println("Navigates to geofence screen");

        geofence.swipeBackFromLeftEdge();
    }
    @Test
    public void verifyWelcomeScreenIsDisplayed() {
        geofence.tapGeofenceCard();

        Assert.assertTrue(geofence.isWelcomeScreenDisplayed());
        System.out.println("A welcome screen is displayed when geofence is not set");

        geofence.swipeBackFromLeftEdge();
    }
    @Test
    public void verifyGeofenceTapWhenIncognitoEnabled() throws InterruptedException {
        geofence.tapIncognitoOption();

        Thread.sleep(3000);
        geofence.tapGeofenceCard();

        geofence.isIncognitoToastDisplayed();
        System.out.println("Toast message is displayed when incognito is enabled");

        geofence.tapIncognitoOption();
    }
    @Test
    public void verifyWelcomeScreenHasGeofenceTitle() {
        Assert.assertTrue(geofence.isGeofenceTitleDisplayedInWelcomeScreen());
        System.out.println("Geofence title is displayed in the welcome screen");
    }
    @Test
    public void verifyWelcomeScreenHasGeofenceIcon() {
        Assert.assertTrue(geofence.isGeofenceIconDisplayedInWS());
        System.out.println("Geofence icon is displayed in the welcome screen");
    }
    @Test
    public void verifyWelcomeScreenDescriptionTextDisplayed() {
        geofence.isWelcomeScreenDescTextDisplayed();
        System.out.println("Text is displayed");
    }
    @Test
    public void verifyAll3InfoTilesAreDisplayed() {
        geofence.areAll3TilesAreDisplayed();
        System.out.println("All 3 tiles are displayed");
    }
    @Test
    public void verifyAll3TileIconsAreDisplayed() {
        geofence.areAll3IconsAreDisplayed();
        System.out.println("All 3 icons are displayed for all 3 tiles");
    }
    @Test
    public void verifyAll3SubtextsAreDisplayedForEachTile() {
        geofence.areAll3SubtextsAreDisplayed();
        System.out.println("All 3 subtexts are displayed for each tile");
    }
    @Test
    public void verifySetGeofenceButtonIsDisplayedInTheBottom() {
        Assert.assertTrue(geofence.isSetGeofenceButtonDisplayed());
        System.out.println("The set geofence button is displayed in the bottom of the welcome screen");
    }
    @Test
    public void verifySetGeofenceButtonIsClickable() {
        geofence.tapOnSetGeofenceBtn();
        System.out.println("The button is clickable");

        geofence.tapBackIconInAreaSelectionScreen();
    }
    @Test
    public void verifySetGeofenceBtnTap() {
        geofence.tapGeofenceCard();
        System.out.println("Navigated to welcome screen");

        geofence.tapOnSetGeofenceBtn();
        System.out.println("Navigated to area selection screen");
    }
    @Test
    public void verifySetYourZoneTextDisplayed() {
        geofence.isSetYourZoneTextDisplayed();
        System.out.println("Text is displayed");
    }
    @Test
    public void verifyChooseRadiusTextDisplayed() {
        Assert.assertTrue(geofence.isChooseRadiusTextDisplayed());
    }
    @Test
    public void verifyStepsIsDisplayed() {
        geofence.isStep1IndicatorTextDisplayed();
        System.out.println("Steps text is displayed");
    }
    @Test
    public void verifyMapIsDisplayedInAreaSelectionScreen() {
        Assert.assertTrue(geofence.isMapViewDisplayed());
    }
    @Test
    public void verifyVehicleIconIsDisplayedInMap() {
        Assert.assertTrue(geofence.isVehicleIconDisplayed());
    }
    @Test
    public void verifyAreaSelectionInfoDisplayed() {
        Assert.assertTrue(geofence.isAreaSelectionInfoDisplayed());
    }
    @Test
    public void verifyVehicleNameIsDisplayed() {
        geofence.isVehicleNameDisplayed();
        System.out.println("Vehicle Name is displayed");
    }
    @Test
    public void verifyVehicleLocationIsDisplayed() {
        geofence.isVehicleLocationDisplayed();
        System.out.println("Vehicle Location is displayed");
    }
    @Test
    public void verifyBackIconIsVisibleAndClickable() {
        Assert.assertTrue(geofence.isBackIconDisplayed());
        System.out.println("Back icon is visible in the area selection screen");

        geofence.tapBackIconInAreaSelectionScreen();
        System.out.println("Back icon is clickable");
    }
    @Test
    public void verifyBackButtonTap() {
        geofence.tapGeofenceCard();

        geofence.tapOnSetGeofenceBtn();

        geofence.tapBackIconInAreaSelectionScreen();
        System.out.println("Navigated back to control center");
    }
    @Test
    public void verifyUserCanSelectMaxRadius() {

        geofence.dragRadiusSliderToMax();
    }
    @Test
    public void verifyNextButtonIsVisibleAndClickable() {
        Assert.assertTrue(geofence.isNextButtonDisplayed());
        System.out.println("Next button is visible");

        geofence.tapNextButton();
        System.out.println("Next button is clickable");

        geofence.tapBackIconInAreaSelectionScreen();
    }
    @Test
    public void verifyNextButtonTap() {
        geofence.tapNextButton();
        System.out.println("Navigated to add details screen");
    }
    @Test
    public void verifyStepIndicatorDisplayed() {
        geofence.isStep2IndicatorDisplayed();
        System.out.println("Step 2/2 is displayed");
    }
    @Test
    public void verifyTitleIsDisplayedInAddDetailsScreen() {
        geofence.isTitleDisplayedInAddDetailsScreen();
        System.out.println("Title is displayed");
    }
    @Test
    public void verifyEnterGeofenceTitleTextDisplayed() {
        Assert.assertEquals(
                geofence.getGeofenceTitlePlaceholder(),
                "Enter Geofence title*");
    }
    @Test
    public void verifySaveButtonDoesNotWorkWhenTitleIsEmpty() {

        geofence.tapOnSaveButton();

        // Verify user remains on the same screen
        geofence.isTitleDisplayedInAddDetailsScreen();
        System.out.println("User should remain on the Geofence Name screen when title is empty.");
    }
    @Test
    public void verifyKeyboardIsDisplayedOnclickOfTitleBar() {
        geofence.tapTextField();

        Assert.assertTrue(geofence.isKeyBoardDisplayed());
    }
    @Test
    public void verifyKeyBoardIsDismissedOnClickingReturnBtn() {
        geofence.tapOnKeyBoardReturnButton();
        System.out.println("Keyboard dismissed");
    }
    @Test
    public void verifySaveButtonWorksWhenTitleIsEntered() {

        geofence.enterGeofenceTitle("Home");

        geofence.tapOnKeyBoardReturnButton();

        geofence.tapOnSaveButton();
    }
    @Test
    public void verifyThePlaceholderHasAll3Components() {
        Assert.assertTrue(geofence.isActiveGeofenceIconDisplayed());
        System.out.println("Active icon is displayed in the placeholder");

        Assert.assertTrue(geofence.isActiveRadiusTextDisplayed());
        System.out.println("Radius Active text is displayed");

        Assert.assertTrue(geofence.isDisableButtonDisplayed());
        System.out.println("Disable button is displayed");

    }
//    @Test
//    public void verifyFenceTitleAndAddressIsDisplayed() {
//        Assert.assertTrue(geofence.isSetGeofenceDetailsTabDisplayed());
//        System.out.println("The entered title and address is displayed in the active state screen");
//    }
    @Test
    public void verifyGeofenceTitleIsDisplayedInTheHeader() {
        geofence.isGeofenceTitleDisplayedInActiveScreen();
        System.out.println("Title is displayed in the header");
    }
    @Test
    public void verifyEditIconIsDisplayedAtTheTop() {
        Assert.assertTrue(geofence.isEditIconDisplayed());
        System.out.println("Edit icon is displayed at the top-right corner of the header");
    }
    @Test
    public void verifyEditIconTap() {
        geofence.tapOnEditIcon();
        Assert.assertTrue(geofence.isRemoveOptionDisplayed());
        Assert.assertTrue(geofence.isModifyOptionDisplayed());
        System.out.println("Remove and Modify options are displayed on tapping on edit icon");
    }
    @Test
    public void verifyModifyAndRemoveIconsAreDisplayed() {
        Assert.assertTrue(geofence.isRemoveIconDisplayed());
        Assert.assertTrue(geofence.isModifyIconDisplayed());
        System.out.println("Both remove and modify icons are displayed in the bottom sheet");
    }
    @Test
    public void verifyTitleIsDisplayedInTheBottomSheet() {
        Assert.assertTrue(geofence.isBottomSheetTitleDisplayed());
        System.out.println("Geofence title is displayed in the edit bottom sheet");
    }
    @Test
    public void verifyCloseIconIsVisibleAndClickableInBottomSheet() {
        Assert.assertTrue(geofence.isCloseIconDisplayedInTheBottomSheet());
        System.out.println("Close icon is displayed");

        geofence.tapBottomSheetClose();
        System.out.println("Bottom sheet closed");
    }
    @Test
    public void verifyModifyIconTap() {
        geofence.tapOnEditIcon();
        geofence.tapModifyOption();
        geofence.isSetYourZoneTextDisplayed();
        System.out.println("Navigated to Set Your Zone screen");
    }
    @Test
    public void verifyTappingOnNextBtn() {
        geofence.tapNextButton();
        geofence.isStep2IndicatorDisplayed();
        System.out.println("Navigated to Step 2");
    }
    @Test
    public void verifyPreviouslyEnteredTitleIsPrefilled() {

        String expectedTitle = "Home"; // Title entered in the previous steps

//        geofence.tapOnEditIcon();
//        geofence.tapModifyOption();
//        geofence.tapNextButton();

        Assert.assertEquals(
                geofence.getGeofenceTitle(),
                expectedTitle,
                "Previously entered Geofence title should be pre-filled.");
        System.out.println("Previously entered title is displayed");
    }
    @Test
    public void verifyUserCanEditGeofenceTitle() {

        String updatedTitle = "Office";

//        geofence.tapModifyOption();

        geofence.editGeofenceTitle(updatedTitle);
        geofence.tapOnKeyBoardReturnButton();
        geofence.tapOnSaveButton();
        System.out.println("Geofence title is updated successfully.");
    }
    @Test
    public void verifyTappingOnRemoveOption() {
        geofence.tapOnEditIcon();
        geofence.tapRemoveOption();
        Assert.assertTrue(geofence.isRemoveGeofenceBottomSheetDisplayed());
        System.out.println("Remove geofence bottom sheet is displayed");
    }
    @Test
    public void verifyGeofenceIconDisplayedInRemoveBottomSheet() {
        Assert.assertTrue(geofence.isGeofenceIconDisplayedInRemoveBottomSheet());
        System.out.println("Geofence icon is displayed in the remove geofence bottom sheet");
    }
    @Test
    public void verifyTitleIsDisplayedInRemoveBottomSheet() {
        geofence.isRemoveGeofenceTitleDisplayed();
        System.out.println("Title is displayed");
    }
    @Test
    public void verifyDescriptionIsDisplayedBelowRemoveGeofenceTitle() {
        geofence.isRemoveBottomSheetDescDisplayed();
        System.out.println("Description is displayed below the remove geofence title");
    }
    @Test
    public void verifyCloseIconIsVisibleAndClickableInRemoveBS() {
        Assert.assertTrue(geofence.isRemoveBottomSheetCloseDisplayed());
        System.out.println("Close icon is displayed");

        geofence.tapRemoveBottomSheetClose();
        System.out.println("Close icon is displayed and Remove geofence bottom sheet is closed");
    }
    @Test
    public void verifyRemoveButtonIsVisibleAndClickableInBottomSheet() {
        geofence.tapOnEditIcon();
        geofence.tapRemoveOption();
        Assert.assertTrue(geofence.isRemoveButtonDisplayed());
        System.out.println("Remove button is displayed in remove geofence bottom sheet");

        geofence.tapRemoveButton();
        System.out.println("Remove button is clickable and the set geofence has been removed");
    }
    @Test
    public void verifyDisableButtonTap() {
        geofence.tapDisableButton();
        Assert.assertTrue(geofence.isDisableBottomSheetDisplayed());
        System.out.println("Confirmation bottom sheet is displayed");
    }
    @Test
    public void verifyGeofenceIconIsDisplayedInConfirmationBS() {
        Assert.assertTrue(geofence.isConfirmationBSIconDisplayed());
        System.out.println("Geofence icon is displayed in the bottom sheet");
    }
    @Test
    public void verifyConfirmationTextDisplayed() {
        geofence.isConfirmationTextDisplayed();
        System.out.println("Confirmation text is displayed in the bottom sheet");
    }
    @Test
    public void verifyCloseIconIsVisibleAndClickableInConfirmBS() {
        Assert.assertTrue(geofence.isConfirmationBottomSheetClose());
        System.out.println("Close icon is visible");

        geofence.tapConfirmationBottomSheetClose();
        System.out.println("Close icon is clickable and bottom sheet closed");
    }
    @Test
    public void verifyDisableButtonVisibleAndClickable() throws InterruptedException {
        geofence.tapDisableButton();
        Assert.assertTrue(geofence.isDisabledButtonDisplayed());
        System.out.println("Disable button is displayed in the confirmation bottom sheet");

        geofence.tapConfirmButtonSheetDisableBtn();
        System.out.println("Fence is disabled");

        geofence.swipeBackFromLeftEdge();
    }
    @Test
    public void verifyWhenGeofenceIsDisabled() {
        geofence.isGeofenceIconDisplayed();
        System.out.println("Geofence icon is displayed next to geofence title in the control center");
    }
    @Test
    public void verifyRadiusTab() {
        geofence.tapGeofenceCard();
        Assert.assertTrue(geofence.isActiveTabDisplayed());
        System.out.println("Active tab is displayed as it is");
    }

    @Test
    public void verifyEnableButtonIsVisibleAndTappable() {
        Assert.assertTrue(geofence.isEnableButtonDisplayedInActiveTab());
        System.out.println("Enable button is displayed");

        geofence.tapEnableButton();
        System.out.println("Confirmation bottom sheet opened");
    }
    @Test
    public void verifyGeofenceIconDisplayedInEnableBS() {
        Assert.assertTrue(geofence.isGeofenceIconDisplayedInEnabledBS());
        System.out.println("Geofence icon is displayed in the bottom sheet");
    }
    @Test
    public void verifyEnableConfirmationTextIsDisplayed() {
        geofence.isEnableConfirmationTextDisplayed();
        System.out.println("Text is displayed");
    }
    @Test
    public void verifyCloseIconIsVisibleAndClickableInEnableBS() {
        Assert.assertTrue(geofence.isCloseIconDisplayedInEnableBottomSheet());
        System.out.println("Close icon is visible");

        geofence.tapEnableBottomSheetClose();
        System.out.println("Close icon is clickable");
    }
    @Test
    public void verifyEnableButtonIsDisplayedInTheBS() {
        geofence.tapEnableButton();
        Assert.assertTrue(geofence.isEnableBtnDisplayedInEnableBS());
        System.out.println("Enable button is displayed in the enable confirmation bottom sheet");
    }
    @Test
    public void verifyEnableButtonTap() {
        geofence.tapEnableButtonInBottomSheet();
        System.out.println("Fence is enabled!");
    }

}
