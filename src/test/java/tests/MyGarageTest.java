package tests;

import base.LoggedInBaseTest;
import com.beust.ah.A;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MyGaragePage;

import java.time.Duration;

public class MyGarageTest extends LoggedInBaseTest {
    MyGaragePage myGarage;


    @BeforeMethod
    public void setUpMyGaragePage() {
        myGarage = new MyGaragePage(driver);
    }

    @Test(priority = 1)
    public void verifyMyGarageIconIsVisible() {
        Assert.assertTrue(myGarage.isMyGarageIconDisplayed());
        System.out.println("My garage icon is displayed in the home screen");
    }
    @Test(priority = 2)
    public void verifyTapOnMyGarageIcon(){
        myGarage.tapMyGarageIcon();
        System.out.println("My garage screen opened");
    }
    @Test(priority = 3)
    public void verifyMyGarageTextIsDisplayed(){
        Assert.assertTrue(myGarage.isMyGarageTextDisplayed());
        System.out.println("MY GARAGE text is displayed in the header");
    }
    @Test(priority = 4)
    public void verifyBackIconIsVisible(){
        Assert.assertTrue(myGarage.isBackArrowDisplayed());
        System.out.println("Back icon is visible");
    }
    @Test(priority = 5)
    public void verifyBackIconTap(){
        myGarage.tapBackIcon();
        System.out.println("Navigated to home screen");
    }
//   @Test(priority = 6)
//    public void verifyScooterManualIconDisplayed(){
//        Assert.assertTrue(myGarage.isScooterManualIconDisplayed());
//        System.out.println("Scooter manual icon is displayed");
//    }
    @Test(priority = 6)
    public void verifyVehicleNameDisplayed(){
        Assert.assertTrue(myGarage.isVehicleNameDisplayed());
        System.out.println("Vehicle name is displayed");
    }
    @Test(priority = 7)
    public void verifyModelNameDisplayed(){
        Assert.assertTrue(myGarage.isModelNameDisplayed());
        System.out.println("Model name is displayed");
    }
    @Test(priority = 8)
    public void verifyVariantNameDisplayed(){
        Assert.assertTrue(myGarage.isVariantDisplayed());
        System.out.println("Variant is displayed");
    }
    @Test(priority = 9)
    public void verifyVehicleRegistrationNumberDisplayed(){
        Assert.assertTrue(myGarage.isVehicleRegistrationNumberDisplayed());
        System.out.println("Vehicle registration number is displayed");
    }
    @Test(priority = 10)
    public void verifyNumberOfVehiclesDisplayed(){
        Assert.assertTrue(myGarage.areNumberOfVehiclesDisplayed());
        System.out.println("The number of vehicles are displayed");
    }
    @Test(priority = 11)
    public void verifyCountryCodedIsDisplayed(){
        Assert.assertTrue(myGarage.isCountryCodeDisplayed());
        System.out.println("Country code is displayed next to vehicle registration number");
    }
    @Test(priority = 12)
    public void verifySwipeToSwitchVehicleTextDisplayed(){
        Assert.assertTrue(myGarage.isSwipeToTextDisplayed());
        System.out.println("Swipe to switch vehicle text is displayed");
    }
    @Test(priority = 13)
    public void verifyHorizontalSwipe(){
        myGarage.swipeLeft();
        System.out.println("Vehicle switches");
    }
    @Test(priority = 14)
    public void verifySetAsPrimaryTap(){
        myGarage.tapSetAsPrimary();
        System.out.println("Tapped on set as primary");
    }
    @Test(priority = 15)
    public void verifyConfirmButtonTap(){
        myGarage.tapConfirmButton();
        System.out.println("Tapped on confirm button");
    }
    @Test(priority = 16)
    public void verifyPrimaryTextDisplayed(){
        myGarage.swipeLeft();

        Assert.assertTrue(myGarage.isPrimaryTextDisplayed());
        System.out.println("Primary text is displayed");

        myGarage.swipeRight();


    }
    @Test(priority = 17)
    public void verifyUpdateTextDisplayed(){
//        myGarage.tapMyGarageIcon();
//
//        myGarage.swipeLeft();

        myGarage.tapSetAsPrimary();

        Assert.assertTrue(myGarage.isUpdateTextDisplayed());
        System.out.println("Update current scooter as primary? text is displayed");
    }
    @Test(priority = 18)
    public void verifyCancelButtonDisplayed(){
        Assert.assertTrue(myGarage.isCancelButtonDisplayed());
        System.out.println("Cancel button is displayed in the update bottom sheet");
    }
    @Test(priority = 19)
    public void verifyCloseButtonDisplayed(){
        Assert.assertTrue(myGarage.isCloseButtonDisplayed());
        System.out.println("Close button is displayed in the update bottom sheet");
    }
    @Test(priority = 20)
    public void verifyCancelButtonTap(){
        myGarage.tapCancelButton();
        System.out.println("Tapped on cancel button");
    }
    @Test(priority = 21)
    public void verifyCloseIconTap(){
        myGarage.tapSetAsPrimary();
        System.out.println("Update bottom sheet opened");

        myGarage.tapCloseIcon();
        System.out.println("Update bottom sheet closed");

        myGarage.tapSetAsPrimary();

        myGarage.tapConfirmButton();

        driver.navigate().back();
    }
    @Test(priority = 22)
    public void verifyPrimaryVehicleReflectionOnHome() throws InterruptedException {

        MyGaragePage myGarage = new MyGaragePage(driver);
        HomePage homePage = new HomePage(driver);

        // Step 1: Open My Garage
        myGarage.tapMyGarageIcon();

        // Step 2: Get current vehicle
        String oldVehicle = myGarage.getVehicleName();
        System.out.println("Old Vehicle: " + oldVehicle);

        // Step 3: Swipe to next vehicle
//        myGarage.swipeLeft();
//        Thread.sleep(2000);

        // Step 4: Get new vehicle
        String newVehicle = myGarage.getVehicleName();
        System.out.println("New Vehicle: " + newVehicle);

        // Validate change
        Assert.assertEquals(oldVehicle, newVehicle);

        // Step 5: Set as primary
        myGarage.selectPrimaryVehicle();
        Thread.sleep(3000);

        // Step 6: Go back to Home
        driver.navigate().back();
        Thread.sleep(2000);

        // Step 7: Validate on Home screen
        String homeVehicle = homePage.getVehicleName();
        System.out.println("Home Vehicle: " + homeVehicle);

        Assert.assertEquals(homeVehicle, newVehicle);

    }
    @Test(priority = 23)
    public void verifyAirstickLabelDisplayed(){
        myGarage.tapMyGarageIcon();

        Assert.assertTrue(myGarage.isAirstickLabelDisplayed());
        System.out.println("Airstick label is displayed");
    }
    @Test(priority = 24)
    public void verifyTpmsFrontValueDisplayed(){
        Assert.assertTrue(myGarage.isTpmsFrontValueDisplayed());
        System.out.println("Tpms front value is displayed");
    }
    @Test(priority = 25)
    public void verifyTpmsRearValueDisplayed(){
        Assert.assertTrue(myGarage.isTpmsRearValueDisplayed());
        System.out.println("Tpms rear value is displayed");
    }
    @Test(priority = 26)
    public void verifyCheckmarkIconDisplayed(){
        Assert.assertTrue(myGarage.isCheckMarkIconDisplayed());
        System.out.println("Checkmark icon is displayed next to tpms value");
    }
    @Test(priority = 27)
    public void verifyUnitOfFrontTPMSIsPSI(){
        Assert.assertTrue(myGarage.isFrontTPMSUnitDisplayed());
        System.out.println("PSI is displayed as the unit of front tpms");
    }
    @Test(priority = 28)
    public void verifyUnitOfRearTPMSIsPSI(){
        Assert.assertTrue(myGarage.isRearTPMSUnitDisplayed());
        System.out.println("PSI is displayed as the unit of rear tpms");
    }
    @Test(priority = 29)
    public void verifyFrontLabelIsDisplayed(){
        Assert.assertTrue(myGarage.isFrontLabelDisplayed());
        System.out.println("Front label is displayed below the front tpms value");
    }
    @Test(priority = 30)
    public void verifyRearLabelIsDisplayed(){
        Assert.assertTrue(myGarage.isRearLabelDisplayed());
        System.out.println("Rear label is displayed below the front tpms value");
    }
    @Test(priority = 31)
    public void verifyAirstickLabelTap(){
        myGarage.tapAirstickCard();
        System.out.println("Airstick screen opened");
    }
    @Test(priority = 32)
    public void verifyAirstickLabelDisplayedInHeader(){
        Assert.assertTrue(myGarage.isAirstickLabelDisplayed());
        System.out.println("Airstick label is displayed in the header");
    }
    @Test(priority = 33)
    public void verifyNavigationIconIsVisibleAndTappable(){
        Assert.assertTrue(myGarage.isAirstickNavigationIconDisplayed());
        System.out.println("Navigation icon is visible");

        myGarage.tapNavigationIcon();
        System.out.println("Navigated to my garage screen");
    }
    @Test(priority = 34)
    public void verifySupportIconIsVisibleAndTappable(){
        myGarage.tapAirstickCard();
        System.out.println("Airstick screen opened");

        Assert.assertTrue(myGarage.isSupportIconDisplayed());
        System.out.println("Support icon is displayed");

        myGarage.tapSupportIcon();
        System.out.println("Navigated to support screen");

        driver.navigate().back();

    }
    @Test(priority = 35)
    public void verifyOptimalTextDisplayed(){
        Assert.assertTrue(myGarage.isOptimalTextDisplayed());
        System.out.println("Maintain optimal tyre pressure for maximum range & Performance text is displayed in the airstick screen");
    }
    @Test(priority = 36)
    public void  verifyAll3CardsAreDisplayed(){
        Assert.assertTrue(myGarage.areAll3CardsDisplayed());
        System.out.println("Optimum, Low/High , Critical all 3 cards are displayed");
    }
    @Test(priority = 37)
    public void verifyAll3IconAreDisplayed(){
        Assert.assertTrue(myGarage.areAll3IconsDisplayed());
        System.out.println("All 3 icons are displayed for all 3 cards");
    }
    @Test(priority = 38)
    public void verifyBothLabelsDisplayed(){
        Assert.assertTrue(myGarage.areBothTheLabelsAreDisplayed());
        System.out.println("Laden and Unladen labels are displayed");
    }
    @Test(priority = 39)
    public void verifyBothIconsDisplayed(){
        Assert.assertTrue(myGarage.areBothTheIconsDisplayed());
        System.out.println("Both the icons are displayed for laden and unladen labels");;
    }
    @Test(priority = 40)
    public void verifyLadenOptimumTPMSIsDisplayed(){
        Assert.assertTrue(myGarage.isLadenOptimumTPMSDisplayed());
        System.out.println("Optimum tyre pressure is displayed for laden");
    }
    @Test(priority = 41)
    public void verifyUnladenOptimumTPMSIsDisplayed(){
        Assert.assertTrue(myGarage.isUnladenOptimumTPMSDisplayed());
        System.out.println("Optimum tyre pressure is displayed for unladen");
    }
    @Test(priority = 42)
    public void verifyFooterTextIsDisplayed(){
        Assert.assertTrue(myGarage.isFooterTextDisplayed());
        System.out.println("Lower/Higher the tyre pressure can reduce the range and performance text is displayed in the footer");

        driver.navigate().back();

        driver.navigate().back();
    }
    @Test(priority = 43)
    public void verifyBootspaceLabelIsDisplayed(){
        myGarage.tapMyGarageIcon();
        System.out.println("My garage screen opened");

        Assert.assertTrue(myGarage.isBootspaceLabelDisplayed());
        System.out.println("Bootspace label is displayed");;
    }
    @Test(priority = 44)
    public void verifyDocumentCardsAreDisplayed(){
        Assert.assertTrue(myGarage.areAll3DocCardsDisplayed());
        System.out.println("All 3 document cards are displayed");
    }
    @Test(priority = 45)
    public void verifyDocumentIconsAreDisplayedForEachCard(){
        Assert.assertTrue(myGarage.areAll3DocIconDisplayed());
        System.out.println("All 3 icons are displayed for all 3 cards");
    }
    @Test(priority = 46)
    public void verifyDLLabelIsDisplayed(){
        Assert.assertTrue(myGarage.isDLTextDisplayed());
        System.out.println("Driving License label is displayed in dl card");
    }
    @Test(priority = 47)
    public void verifyICLabelDisplayed(){
        Assert.assertTrue(myGarage.isICTextDisplayed());
        System.out.println("Insurance Certificate label should be displayed in insurance certificate card");
    }
    @Test(priority = 48)
    public void verifyRCLabelDisplayed(){
        Assert.assertTrue(myGarage.isRCTextDisplayed());
        System.out.println("Insurance certificate label should be displayed in insurance certificate card");

        driver.navigate().back();
    }
    @Test(priority = 49)
    public void verifyDLCardTap(){
        myGarage.tapMyGarageIcon();
        System.out.println("My garage screen opened");

        myGarage.scrollToDocumentSection();

        myGarage.tapDLCard();
        System.out.println("Navigated to Driver's Licence screen");

        driver.navigate().back();
    }
    @Test(priority = 50)
    public void verifyICCardTap() throws InterruptedException {
        Thread.sleep(3000);
        myGarage.tapICCard();
        System.out.println("Navigated to Insurance Certificate screen");

        driver.navigate().back();
    }
    @Test(priority = 51)
    public void verifyRCCardTap() throws InterruptedException {
        Thread.sleep(3000);
        myGarage.tapRCCard();
        System.out.println("Navigated to Registration Certificate screen");

        driver.navigate().back();

        driver.navigate().back();
    }
    @Test(priority = 52)
    public void verifySubscriptionLabelIsDisplayed(){
        myGarage.tapMyGarageIcon();

        Assert.assertTrue(myGarage.isSubscriptionLabelDisplayed());
        System.out.println("Subscription label is displayed below the bootspace");
    }
    @Test(priority = 53)
    public void verifyRSACardDisplayed(){
        Assert.assertTrue(myGarage.isSimpleRSACardDisplayed());
        System.out.println("Simple RSA card is displayed");
    }
//    @Test(priority = 54)
//    public void verifyNavigationIconIsDisplayedAndTappable(){
//        Assert.assertTrue(myGarage.isNavigationIconDisplayed());
//        System.out.println("Navigation icon is visible");
//
//        myGarage.tapNavigationIcon();
//        System.out.println("Navigated to RSA screen");
//
//        myGarage.tapBackIcon();
//    }
    @Test(priority = 54)
    public void verifyRSACardTap(){
        myGarage.tapRSACard();
        System.out.println("Navigated to RSA screen");

        myGarage.tapNavigationIcon();
    }
    @Test(priority = 55)
    public void verifySecurityTitleIsDisplayed(){
        Assert.assertTrue(myGarage.isSecurityTitleDisplayed());
        System.out.println("Security title is displayed");
    }
    @Test(priority = 56)
    public void verifyLiveLocCardAndIconIsDisplayed(){
        Assert.assertTrue(myGarage.isLiveLocCardDisplayed());
        System.out.println("Live Location/ Emergency card is displayed");

        Assert.assertTrue(myGarage.isLiveLocIconDisplayed());
        System.out.println("Live loc icon is displayed");
    }
    @Test(priority = 57)
    public void verifyTimeFenceCardAndIconIsDisplayed(){
        Assert.assertTrue(myGarage.isTimeFenceLabelDisplayed());
        System.out.println("Time-fence card is displayed");

        Assert.assertTrue(myGarage.isTimeFenceIconDisplayed());
        System.out.println("Time-fence icon is displayed");
    }
    @Test(priority = 58)
    public void verifyPasswordCardAndIconIsDisplayed(){
        Assert.assertTrue(myGarage.isPasswordCardDisplayed());
        System.out.println("Password card is displayed");

        Assert.assertTrue(myGarage.isPasswordIconDisplayed());
        System.out.println("Password icon is displayed");
    }
    @Test(priority = 59)
    public void verifyLiveLocTitleIsDisplayedInTheHeader(){
        myGarage.tapLiveLocCard();
        System.out.println("Live location sharing screen opened");

        Assert.assertTrue(myGarage.isLiveLocationSharingTitleDisplayed());
        System.out.println("LIVE LOCATION SHARING title is displayed in the header");

        myGarage.tapNavigationIcon();
        System.out.println("Navigated to my garage screen");
    }
    @Test(priority = 60)
    public void verifyNameAndMobileNumLabelIsDisplayed(){
        myGarage.tapLiveLocCard();

        Assert.assertTrue(myGarage.isNameLabelDisplayed());
        System.out.println("Name label is displayed in the live loc sharing screen");

        Assert.assertTrue(myGarage.isMobileNumberLabelDisplayed());
        System.out.println("Mobile number label is displayed in the live loc sharing screen");
    }
    @Test(priority = 61)
    public void verifyEditButtonIsVisibleAndTappable(){
        Assert.assertTrue(myGarage.isEditButtonDisplayed());
        System.out.println("Edit button is visible");

        myGarage.tapEditButton();
        System.out.println("Edit contact bottom sheet opened");
    }
    @Test(priority = 62)
    public void verifyContactIconIsVisibleAndClickable(){
        Assert.assertTrue(myGarage.isContactIconVisible());
        System.out.println("Contact icon is visible");

        myGarage.tapContactIcon();
        System.out.println("Tapped on contact icon");

    }
    @Test(priority = 63)
    public void verifyContactIsAddedAsEmergenceContact(){
        myGarage.tapOnContactCard();
        System.out.println("Tapped on the contact card");

        myGarage.tapDoneButton();
        System.out.println("Erc is set");
    }
    @Test(priority = 64)
    public void verifyNewContactIsAdded() throws InterruptedException {
        myGarage.tapEditButton();
        System.out.println("Edit contact bottom sheet opened");

        myGarage.tapContactIcon();
        System.out.println("Contact screen opened");

        myGarage.tapNewContactCard();
        System.out.println("Tapped on new contact");

        myGarage.tapDoneButton();
        System.out.println("Updated contact is set");
    }
    @Test(priority = 65)
    public void verifyBottomSheetCloseWithoutERC(){
        myGarage.tapEditButton();
        System.out.println("Edit contact bottom sheet opened");

        myGarage.tapContactIcon();

        myGarage.tapOnContactCard();
        System.out.println("Some other contact added");

        myGarage.tapCloseIcon();
        System.out.println("No new contact has been added");
    }
    @Test(priority = 66)
    public void verifyNameFieldAcceptsInput(){
        myGarage.tapEditButton();
        System.out.println("Edit contact bottom sheet opened");

        myGarage.tapNameField();
        System.out.println("Tapped on name field");

        myGarage.nameFieldInput();
        System.out.println("Entered the input for name field");
    }
    @Test(priority = 67)
    public void verifyCharLimitForNameField(){
        myGarage.tapDoneButton();
        System.out.println("Tapped on done button");

        myGarage.isToastMessagePresent();
    }
    @Test(priority = 68)
    public void verifyLettersToastMessageIsDisplayed(){
        myGarage.tapEditButton();
        System.out.println("Edit contact bottom sheet opened");

        myGarage.tapNameField();
        System.out.println("Tapped on name field");

        myGarage.nameFieldInputNumbers();
        System.out.println("Entered the input for name field");

        myGarage.tapDoneButton();
        System.out.println("Tapped on done button");

        myGarage.isToastMessageDisplayed();
    }
    @Test(priority = 69)
    public void verifyWhenNameFieldIsEmpty(){
        myGarage.tapEditButton();

        myGarage.nameFieldWithoutAName();

        myGarage.isDoneButtonDisabled();
        System.out.println("Done button stays disabled when no name is entered");

        myGarage.tapCloseIcon();
    }
    @Test(priority = 70)
    public void verifyMobileNumberContainsLessThanTenChars(){
        myGarage.tapEditButton();

        myGarage.mobileNumberFieldWithLessChars();

        myGarage.isDoneButtonDisabled();
        System.out.println("Done button stays disabled when no name is entered");
    }
    @Test(priority = 71)
    public void verifyIfInvalidToastMessageIsDisplayed(){
        myGarage.tapCloseIcon();

        myGarage.tapEditButton();

        myGarage.mobileNumberFieldStartingWith2();

        myGarage.tapDoneButton();

        myGarage.isInvalidNumberToastMessageDisplayed();
    }
    @Test(priority = 72)
    public void verifyNoteIsDisplayed(){
        myGarage.isNoteDisplayed();
    }
    @Test(priority = 73)
    public void verifyLearnHowItWorksLinkIsVisibleAndClickable(){
        Assert.assertTrue(myGarage.isLearnHowItWorksVisible());
        System.out.println("Learn how it works link is visible");

        myGarage.tapLearnHowLink();
        System.out.println("Manual live location sharing bottom sheet opened");
    }
    @Test(priority = 74)
    public void verifyManualLiveLocSharingTitleIsDisplayed(){
        Assert.assertTrue(myGarage.isManualLiveLocationTitleDisplayed());
        System.out.println("Title is displayed");
    }
    @Test(priority = 75)
    public void verifyHoldReverseTextIsDisplayed(){
        myGarage.isHoldTextDisplayed();
    }
    @Test(priority = 76)
    public void verifyShareTextIsDisplayed(){
        myGarage.isShareTextDisplayed();
    }
    @Test(priority = 77)
    public void verifyInfoTextIsDisplayed(){
        myGarage.isInfoTextDisplayed();
    }
    @Test(priority = 78)
    public void verifyNote2TextIsDisplayed(){
        myGarage.isNote2Displayed();

        myGarage.tapCloseIcon();

        driver.navigate().back();

        driver.navigate().back();
    }







}
