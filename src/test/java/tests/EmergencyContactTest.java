package tests;


import base.LoggedInBaseTest;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.EmergencyContactPage;

import java.time.Duration;


public class EmergencyContactTest extends LoggedInBaseTest {


    EmergencyContactPage emergency;


    @BeforeMethod
    public void setUpEmergencyPage() {
        emergency = new EmergencyContactPage(driver);
    }


    // ==================== Garage Entry & Main Screen (TC_001 - TC_008) ====================


    // TC_Emergency_001
    @Test(priority = 1)
    public void verifyNavigationIconIsVisibleAndClickable() {
        emergency.scrollToLiveLocationCardInGarage();
        Assert.assertTrue(emergency.isGarageNavigationIconVisibleAndClickable(),
                "Navigation icon in Live Location / Emergency card is not visible or clickable");
        System.out.println("TC_Emergency_001: Navigation icon is displayed and clickable");
    }


    // TC_Emergency_002
    @Test(priority = 2)
    public void verifyClickingNavigationIconRedirectsToLiveLocationScreen() {
        emergency.tapGarageNavigationIcon();
        Assert.assertTrue(emergency.isLiveLocationTitleDisplayed(),
                "Clicking navigation icon did not redirect to Live Location Sharing screen");
        System.out.println("TC_Emergency_002: Redirected to Live Location Sharing screen");
    }


    // TC_Emergency_003
    @Test(priority = 3)
    public void verifyEmergencyIconIsDisplayedNextToTextInGarage() {
        emergency.tapBackButton();
        Assert.assertTrue(emergency.isGarageEmergencyIconDisplayedNextToText(),
                "Live Location / Emergency icon is not displayed next to the text in Garage");
        System.out.println("TC_Emergency_003: Live Location / Emergency icon is displayed as per Figma");
    }


    // TC_Emergency_004
    @Test(priority = 4)
    public void verifyLiveLocationSharingTitleIsDisplayed() {
        emergency.tapGarageNavigationIcon();
        Assert.assertTrue(emergency.isLiveLocationTitleDisplayed(),
                "'LIVE LOCATION SHARING' title is not displayed");
        System.out.println("TC_Emergency_004: 'LIVE LOCATION SHARING' title is displayed");
    }


    // TC_Emergency_005
    @Test(priority = 5)
    public void verifyBackNavigationButtonIsVisibleAndClickable() {
        Assert.assertTrue(emergency.isBackButtonVisibleAndClickable(),
                "Back navigation button is not visible or clickable");
        System.out.println("TC_Emergency_005: Back icon is visible and clickable");
    }


    // TC_Emergency_006
    @Test(priority = 6)
    public void verifyClickingBackNavigationRedirectsToMyGarage() {
        emergency.tapBackButton();
        Assert.assertTrue(emergency.isMyGarageScreenDisplayed(),
                "Tapping Back icon did not navigate back to My Garage screen");
        System.out.println("TC_Emergency_006: Tapping on Back icon navigated to My Garage screen");
    }


    // TC_Emergency_007
    @Test(priority = 7)
    public void verifyNameAndMobileNumberFieldsAreVisible() {
        emergency.tapGarageNavigationIcon();
        Assert.assertTrue(emergency.areMainScreenNameAndMobileFieldsVisible(),
                "Name and Mobile Number fields are not visible on Live Location Sharing screen");
        System.out.println("TC_Emergency_007: Name and Mobile Number fields are visible");
    }


    // TC_Emergency_008
    @Test(priority = 8)
    public void verifyEditButtonIsVisibleAndClickable() {
        Assert.assertTrue(emergency.isEditButtonVisibleAndClickable(),
                "Edit button is not visible or clickable");
        System.out.println("TC_Emergency_008: Edit button is visible and clickable");
    }


    // ==================== Edit Contact & Contacts Picker Flow (TC_009 - TC_019) ====================


    // TC_Emergency_009
    @Test(priority = 9)
    public void verifyEditContactBottomSheetIsDisplayedOnClickingEdit() {
        emergency.tapEditButton();
        Assert.assertTrue(emergency.isEditContactBottomSheetDisplayed(),
                "Edit Contact bottom sheet did not open on clicking Edit button");
        System.out.println("TC_Emergency_009: Edit Contact bottom sheet opened after tapping Edit button");
    }


    // TC_Emergency_010
    @Test(priority = 10)
    public void verifyNameAndMobileFieldsAreVisibleAndClickableInBottomSheet() {
        Assert.assertTrue(emergency.areSheetNameAndMobileFieldsVisibleAndClickable(),
                "Name and Mobile Number fields are not visible or clickable in Edit Contact bottom sheet");
        System.out.println("TC_Emergency_010: Name and Mobile Number fields are visible and clickable in bottom sheet");
    }


    // TC_Emergency_011
    @Test(priority = 11)
    public void verifyAddContactsIconIsVisibleAndClickable() {

        Assert.assertTrue(emergency.isAddContactsIconVisibleAndClickable(),
                "Add Contacts icon is not visible or clickable inside Mobile Number field");
        System.out.println("TC_Emergency_011: Add Contacts icon is visible and clickable");
    }


    // TC_Emergency_012
    @Test(priority = 12)
    public void verifyClickingAddContactIconRedirectsToContactsScreen() {
        emergency.tapAddContactsIcon();
        Assert.assertTrue(emergency.isContactsScreenDisplayed(),
                "Clicking Add Contacts icon did not redirect to Contacts screen");
        emergency.tapCancelOnContactsScreen();
        System.out.println("TC_Emergency_012: Redirected to Contacts screen");
    }


    // TC_Emergency_013
    @Test(priority = 13)
    public void verifyClickingCancelWithoutChoosingContactDoesNotChangeContact() {

        String originalName = emergency.getSheetNameField().getText();

        emergency.tapAddContactsIcon();
        emergency.tapCancelOnContactsScreen();


        Assert.assertEquals(emergency.getSheetNameField().getText(), originalName,
                "Contact changed unexpectedly after tapping Cancel in Contacts picker");
        System.out.println("TC_Emergency_013: No contact selected after tapping Cancel");
    }


    @Test(priority = 14)
    public void verifyClickingAnyContactPopulatesNameAndMobileFields() {

        emergency.tapAddContactsIcon();
        emergency.selectContactByIndex(0);

        String populatedName = emergency.getSheetNameField().getText().trim();
        String populatedPhone = emergency.getSheetMobileField().getText().trim();
        Assert.assertFalse(populatedName.isEmpty() || populatedPhone.isEmpty(),
                "Selected contact was not populated into Name and Mobile Number fields");
        System.out.println("TC_Emergency_014: Selected contact populated in Name (" + populatedName + ") and Mobile (" + populatedPhone + ") fields");
    }

    // TC_Emergency_015
    @Test(priority = 15)
    public void verifyClickingDoneSavesSelectedEmergencyContact() {

        String expectedName = emergency.getSheetNameField().getText().trim();

        emergency.tapDoneButton();
        Assert.assertTrue(emergency.isLiveLocationTitleDisplayed(),
                "Edit Contact bottom sheet did not close after clicking Done");
        Assert.assertEquals(emergency.getDisplayedContactNameOnMainScreen(), expectedName,
                "Saved contact name does not match on Live Location Sharing screen");
        System.out.println("TC_Emergency_015: Selected contact saved as emergency contact (" + expectedName + ")");
    }


    // TC_Emergency_016
    @Test(priority = 16)
    public void verifyClickingDoneWithoutSelectingNewContactKeepsExistingContact() {
        String previousName = emergency.getDisplayedContactNameOnMainScreen();

        emergency.tapEditButton();
        emergency.tapAddContactsIcon();
        emergency.tapCancelOnContactsScreen();
        emergency.tapDoneButton();


        Assert.assertEquals(emergency.getDisplayedContactNameOnMainScreen(), previousName,
                "Existing emergency contact changed unexpectedly when no new contact was selected");
        System.out.println("TC_Emergency_016: Previously added contact remained unchanged");
    }


    // TC_Emergency_017
    @Test(priority = 17)
    public void verifyAddingAnotherContactReplacesPreviousEmergencyContact() {
        emergency.tapEditButton();
        emergency.tapAddContactsIcon();
        emergency.selectContactByIndex(1);
        String newContactName = emergency.getSheetNameField().getText().trim();


        emergency.tapDoneButton();
        Assert.assertEquals(emergency.getDisplayedContactNameOnMainScreen(), newContactName,
                "Previous contact was not replaced by the newly selected contact");
        System.out.println("TC_Emergency_017: Previous emergency contact replaced with new contact (" + newContactName + ")");
    }


    // TC_Emergency_018
    @Test(priority = 18)
    public void verifyUpdatingNameOnlySavesUpdatedName() {
        emergency.tapEditButton();
        emergency.enterNameInSheet("Rohan Sharma");
        emergency.tapDoneButton();


        Assert.assertEquals(emergency.getDisplayedContactNameOnMainScreen(), "Rohan Sharma",
                "Updated name was not saved on Live Location Sharing screen");
        System.out.println("TC_Emergency_018: Updated name 'Rohan Sharma' is displayed");
    }


    // TC_Emergency_019
    @Test(priority = 19)
    public void verifyClickingCloseIconAfterEditingDoesNotSaveNewContact() {
        String beforeName = emergency.getDisplayedContactNameOnMainScreen();


        emergency.tapEditButton();
        emergency.enterNameInSheet("Temporary Name");
        emergency.tapCloseOnEditSheet();


        Assert.assertEquals(emergency.getDisplayedContactNameOnMainScreen(), beforeName,
                "Contact was unexpectedly updated after clicking Close (X) on bottom sheet");
        System.out.println("TC_Emergency_019: Contact was not updated after clicking Close icon");
    }


    // ==================== Input Validation Tests via Edit Contact Sheet (TC_025 - TC_031) ====================


    // TC_Emergency_025
    @Test(priority = 20)
    public void verifyNameFieldAcceptsValidInput() {
        emergency.tapEditButton();
        emergency.enterNameInSheet("Aameer");


        Assert.assertEquals(emergency.getSheetNameField().getText().trim(), "Aameer",
                "Name field did not accept valid alphabetic input");
        emergency.tapCloseOnEditSheet();
        System.out.println("TC_Emergency_025: Name field accepts valid input");
    }


    // TC_Emergency_026
    @Test(priority = 21)
    public void verifyEnteringLessThanThreeCharactersInNameShowsError() {
        emergency.tapEditButton();
        emergency.enterNameInSheet("Ab");
        emergency.tapDoneButton();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        Assert.assertTrue(
                wait.until(d -> emergency.isNameLengthValidationTriggered()),
                "Validation error was not triggered for Name with fewer than 3 characters");
//        emergency.tapCloseOnEditSheet();
        System.out.println("TC_Emergency_026: Validation error triggered for Name < 3 characters");
    }


    // TC_Emergency_027
    @Test(priority = 22)
    public void verifyEnteringInvalidCharactersInNameShowsError() {
        emergency.tapEditButton();
        emergency.enterNameInSheet("@#$%^&*345");
        emergency.tapDoneButton();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(d -> emergency.isInvalidAlphabetNameValidationTriggered()),
                "Validation error was not triggered for invalid special/numeric characters in Name");
        System.out.println("TC_Emergency_027: Validation error triggered for invalid Name '@#$%^&*345'");
    }


    // TC_Emergency_028
    @Test(priority = 23)
    public void verifyDoneButtonIsDisabledWithoutEnteringName() {
        emergency.tapEditButton();
        emergency.enterNameInSheet("");


        Assert.assertTrue(emergency.isDoneButtonDisabled(),
                "Done button should be disabled when Name field is empty");
        emergency.tapCloseOnEditSheet();
        System.out.println("TC_Emergency_028: Done button is disabled when Name is empty");
    }


    // TC_Emergency_029
    @Test(priority = 24)
    public void verifyDoneButtonIsDisabledWithLessThanTenDigitsInMobile() {
        emergency.tapEditButton();
        emergency.enterNameInSheet("Rohan");
        emergency.enterMobileInSheet("98765");


        Assert.assertTrue(emergency.isDoneButtonDisabled(),
                "Done button should remain disabled when Mobile Number has fewer than 10 digits");
        emergency.tapCloseOnEditSheet();
        System.out.println("TC_Emergency_029: Done button is disabled for < 10 digits in Mobile Number");
    }


    // TC_Emergency_030
    @Test(priority = 25)
    public void verifyEnteringMobileNumberStartingWithTwoOrThreeShowsValidation() {
        emergency.tapEditButton();
        emergency.enterNameInSheet("Rohan");
        emergency.enterMobileInSheet("2345678901");
        if (!emergency.isDoneButtonDisabled()) {
            emergency.tapDoneButton();
        }


        Assert.assertTrue(emergency.isInvalidPhoneValidationTriggered(),
                "Invalid phone number starting with 2 or 3 was not rejected");
        emergency.tapCloseOnEditSheet();
        System.out.println("TC_Emergency_030: Phone number starting with 2 or 3 rejected as expected");
    }


    // TC_Emergency_031
    @Test(priority = 26)
    public void verifyEnteringElevenDigitMobileNumberIsRestrictedOrRejected() {
        emergency.tapEditButton();
        emergency.enterNameInSheet("Rohan");
        emergency.enterMobileInSheet("98765432109");


        String actualValue = emergency.getSheetMobileField().getText().replaceAll("[^0-9]", "");
        boolean restrictedTo10 = actualValue.length() == 10;
        if (!restrictedTo10 && !emergency.isDoneButtonDisabled()) {
            emergency.tapDoneButton();
        }


        Assert.assertTrue(restrictedTo10 || emergency.isInvalidPhoneValidationTriggered(),
                "11-digit mobile number was neither restricted to 10 digits nor rejected");
        emergency.tapCloseOnEditSheet();
        System.out.println("TC_Emergency_031: 11-digit mobile number restricted/rejected as expected");
    }


    // ==================== Note & "Learn how it works" Bottom Sheet (TC_032 - TC_039) ====================


    // TC_Emergency_032
    @Test(priority = 27)
    public void verifyNoteIsDisplayedBelowMobileNumberField() {
        Assert.assertTrue(emergency.isEmergencyNoteDisplayedBelowMobileField(),
                "'Note: This contact will be used for sending emergency updates...' is not displayed below Mobile Number");
        System.out.println("TC_Emergency_032: Emergency contact Note text is displayed below Mobile Number field");
    }


    // TC_Emergency_033
    @Test(priority = 28)
    public void verifyLearnHowItWorksLinkIsVisibleAndOpensSheet() {
        Assert.assertTrue(emergency.isLearnHowItWorksLinkVisibleAndClickable(),
                "'Learn how it works' link is not visible or clickable");


        emergency.tapLearnHowItWorksLink();
        Assert.assertTrue(emergency.isManualLiveLocationSheetDisplayed(),
                "Manual Live location sharing bottom sheet did not open after clicking 'Learn how it works'");
        System.out.println("TC_Emergency_033: 'Learn how it works' link opened Manual Live location sharing bottom sheet");
    }


    // TC_Emergency_034
    @Test(priority = 29)
    public void verifyScooterImageIsDisplayedInLearnHowItWorksSheet() {
        Assert.assertTrue(emergency.isScooterBackgroundImageDisplayed(),
                "Scooter handlebar background image is not displayed in 'Learn how it works' sheet");
        System.out.println("TC_Emergency_034: Scooter image is displayed in the background");
    }


    // TC_Emergency_035
    @Test(priority = 30)
    public void verifyManualLiveLocationSharingTextIsDisplayed() {

        Assert.assertTrue(emergency.isManualLiveLocationSheetDisplayed(),
                "'Manual Live location sharing' text is not displayed");
        System.out.println("TC_Emergency_035: 'Manual Live location sharing' text is displayed");
    }


    // TC_Emergency_036
    @Test(priority = 31)
    public void verifyHoldReverseForThreeSecToShareTextIsDisplayed() {

        Assert.assertTrue(emergency.isHoldReverseOrTapPowerTextDisplayed(),
                "'Hold Reverse (R) for 3 sec to share' text is not displayed");
        System.out.println("TC_Emergency_036: 'Hold Reverse (R) for 3 seconds to share' text is displayed");
    }


    // TC_Emergency_037
    @Test(priority = 32)
    public void verifyYouCanAlsoShareFromScooterSettingsTextIsDisplayed() {

        Assert.assertTrue(emergency.isShareFromScooterSettingsDisplayedBelowTriggerText(),
                "'You can also share from scooter settings' text is not displayed below trigger text");
        System.out.println("TC_Emergency_037: 'You can also share from scooter settings' text is displayed");
    }


    // TC_Emergency_038
    @Test(priority = 33)
    public void verifyShareLiveLocationForOneHourTextIsDisplayed() {

        Assert.assertTrue(emergency.isShareForOneHourTextDisplayed(),
                "'Share your scooter's live location with your emergency contact for 1 hour...' text is not displayed");
        System.out.println("TC_Emergency_038: 1-hour live location sharing description text is displayed");
    }


    // TC_Emergency_039
    @Test(priority = 34)
    public void verifyNotAvailableInIncognitoModeNoteIsDisplayed() {

        Assert.assertTrue(emergency.isNotAvailableInIncognitoNoteDisplayed(),
                "'Note: Not available in Incognito mode' text is not displayed");
        System.out.println("TC_Emergency_039: 'Note: Not available in Incognito mode' text is displayed");
    }

    // TC_Emergency_040: Verify mobile number can be changed once an emergency contact is added
    @Test(priority = 35)
    public void verifyNumberCanBeChangedOnceAdded() {
        String updatedNumber = "9123456780";

        emergency.closeManualLiveLocationSheetIfOpen();
        emergency.tapEditButton();
        emergency.editMobileNumberField(updatedNumber);
        emergency.tapDoneButton();

        Assert.assertTrue(
                emergency.isLiveLocationTitleDisplayed(),
                "Edit Contact bottom sheet did not close after updating the mobile number");

        String displayedMobile = emergency.getDisplayedMobileNumberOnMainScreen();
        Assert.assertTrue(
                displayedMobile.contains(updatedNumber),
                "Updated mobile number was not reflected on screen. Actual: " + displayedMobile);

        System.out.println("TC_Emergency_040: Emergency contact mobile number updated successfully to " + displayedMobile);
    }
    // TC_Emergency_044
    @Test(priority = 36)
    public void verifyLiveLocScreenInLandscapeOrientation() {
        try {
            driver.rotate(ScreenOrientation.LANDSCAPE);
        } catch (Exception ignored) {
            // Portrait lock enforced by iOS app
        }

        try {
            emergency.openLiveLocationSharingScreen();
            Assert.assertTrue(emergency.isLiveLocationTitleDisplayed(),
                    "The ERC screen layout broke in landscape orientation");
            System.out.println("TC_Emergency_044: The ERC screen does not change in landscape orientation");
        } finally {
            try {
                driver.rotate(ScreenOrientation.PORTRAIT);
            } catch (Exception ignored) {
            }
        }
    }
}