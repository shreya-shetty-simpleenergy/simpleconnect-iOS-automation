package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.WarrantyPage;

public class WarrantyTest extends LoggedInBaseTest {

    WarrantyPage warranty;


    @BeforeMethod
    public void setUpWarrantyPage() {
        warranty = new WarrantyPage(driver);
    }

    @Test(priority = 1)
    public void verifyWarrantyScreenIsDisplayed() {
        warranty.tapOnWarrantyCard();
        System.out.println("Navigated to Warranty screen");
    }

    @Test(priority = 2)
    public void verifyWarrantyTitleIsDisplayed() {
        Assert.assertTrue(warranty.isTitleTextDisplayed());
        System.out.println("Title text is displayed in the warranty screen header");
    }

    @Test(priority = 3)
    public void verifyBackButtonIsVisibleAndClickable() {
        Assert.assertTrue(warranty.isBackButtonDisplayed());
        System.out.println("Back button is displayed");

        warranty.tapBackButton();
        System.out.println("Navigated back to My Garage screen");
    }
    @Test(priority = 4)
    public void verifySupportIconIsVisibleAndClickable() {
        Assert.assertTrue(warranty.isSupportIconDisplayed());
        System.out.println("Support icon is displayed in the warranty screen");

        warranty.tapOnSupportIcon();
        System.out.println("Navigated to support tickets screen");
    }
    @Test(priority = 5)
    public void verifyNavigatingBackFromSupport() {
        warranty.tapSupportBackButton();
        System.out.println("Navigated back to Warranty screen");
    }
    @Test(priority = 6)
    public void verifyCTAToggleIsDisplayed() {
        Assert.assertTrue(warranty.isCTAToggleDisplayed());
        System.out.println("Battery & Motor toggle is displayed");
    }

    // TC_Warranty_010
    @Test(priority = 7)
    public void verifyBatteryAndMotorSelectedByDefault() {

        Assert.assertTrue(warranty.isBatteryAndMotorTabDisplayed());

        Assert.assertTrue(
                warranty.isWarrantyStatusDisplayed(),
                "Battery & Motor warranty should be displayed by default"
        );

        System.out.println("Battery & Motor is displayed by default");
    }

    // TC_Warranty_011
    @Test(priority = 8)
    public void verifyUserCanSwitchToVehicle() {

        warranty.tapVehicleTab();

        Assert.assertTrue(
                warranty.isVehicleTabDisplayed(),
                "Vehicle tab is not displayed"
        );

        System.out.println("User can switch to Vehicle");
    }

    // TC_Warranty_013
    @Test(priority = 10)
    public void verifyShieldIconIsDisplayed() {

        warranty.tapBatteryAndMotorTab();

        Assert.assertTrue(
                warranty.isWarrantyShieldIconDisplayed(),
                "Shield icon is not displayed"
        );

        System.out.println("Shield icon is displayed");
    }

    // TC_Warranty_014
    @Test(priority = 11)
    public void verifyWarrantyStatusIsDisplayed() {

        Assert.assertTrue(
                warranty.isWarrantyStatusDisplayed(),
                "Warranty status is not displayed"
        );

        Assert.assertEquals(
                warranty.getWarrantyStatus(),
                "Active"
        );

        System.out.println("Warranty status is displayed");
    }

    // TC_Warranty_015
    @Test(priority = 6)
    public void verifyStandardWarrantyTitleIsDisplayed() {

        Assert.assertTrue(
                warranty.getWarrantyTitle().contains("Warranty"),
                "Warranty title is not displayed correctly"
        );

        System.out.println("Standard Battery and Motor Warranty title is displayed");
    }

    // TC_Warranty_016
    @Test(priority = 7)
    public void verifyValidUntilDateAndDistanceAreDisplayed() {

        Assert.assertTrue(
                warranty.isValidUntilDateDisplayed(),
                "Valid until date is not displayed"
        );

        Assert.assertTrue(
                warranty.isWarrantyDistanceDisplayed(),
                "Warranty distance is not displayed"
        );

        System.out.println("Valid until date and distance are displayed");
    }

    // TC_Warranty_017
    @Test(priority = 8)
    public void verifyWarrantyDateFormat() {

        Assert.assertTrue(
                warranty.isWarrantyDateFormatCorrect(),
                "Warranty date format is incorrect"
        );

        System.out.println("Warranty date format is correct");
    }

    // TC_Warranty_018
    @Test(priority = 9)
    public void verifyWhicheverOccursFirstTextIsDisplayed() {

        Assert.assertTrue(
                warranty.isWhicheverOccursFirstDisplayed(),
                "Whichever occurs first text is not displayed"
        );

        System.out.println("Whichever occurs first text is displayed");
    }






}

