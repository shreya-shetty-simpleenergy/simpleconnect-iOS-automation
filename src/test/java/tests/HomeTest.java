package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomeTest extends LoggedInBaseTest {

    HomePage homePage;

//    private void openRideInsightsIfNeeded() {
//        homePage.scrollToRideInsightsSection();


    @BeforeMethod
    public void setUpHomePage() {
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isAnyHomeContentVisible(), "Home screen is not loaded");
    }

    @Test(priority = 1)
    public void verifyProfilePictureDisplayed() {
        Assert.assertTrue(homePage.isProfilePictureDisplayed());
        System.out.println("Profile picture is displayed");
    }

    @Test(priority = 2)
    public void verifyTapProfilePicture() {
        homePage.tapProfilePicture();
        System.out.println("Profile screen opened");

        driver.navigate().back();

        Assert.assertTrue(homePage.isLoaded(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 3)
    public void verifyScooterNameDisplayed() {
        Assert.assertTrue(homePage.isScooterNameDisplayed());
        System.out.println("Scooter name is displayed");
    }

    @Test(priority = 4)
    public void verifyBluetoothIconDisplayed() {
        Assert.assertTrue(homePage.isBluetoothIconDisplayed());
        System.out.println("Bluetooth icon is visible");
    }

    @Test(priority = 5)
    public void verifyTapBluetoothIcon() {
        homePage.tapBluetoothIcon();
        System.out.println("Bluetooth bottom sheet opened");

        Assert.assertTrue(homePage.isBluetoothBottomSheetDisplayed(), "Bluetooth bottom sheet is not displayed");

        homePage.tapBluetoothBottomSheetClose();
        System.out.println("Bluetooth bottom sheet closed");

        Assert.assertTrue(homePage.isLoaded(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 6)
    public void verifyBatteryIconDisplayed() {
        Assert.assertTrue(homePage.isBatteryIconDisplayed());
        System.out.println("Battery icon is visible");
    }

    @Test(priority = 7)
    public void verifyBatteryPercentageDisplayed() {
        Assert.assertTrue(homePage.isBatteryPercentageDisplayed());
        System.out.println("Battery percentage is visible");
    }

    @Test(priority = 8)
    public void verifyRightArrowIconDisplayed() {
        Assert.assertTrue(homePage.isRightArrowIconDisplayed());
        System.out.println("Right arrow icon next to battery % is visible");
    }

    @Test(priority = 9)
    public void verifyTapRightArrowIcon() {
        homePage.tapRightArrowIcon();
        System.out.println("Battery bottom sheet opened");

        homePage.tapBatteryBottomSheetClose();
        System.out.println("Battery bottom sheet closed");

        Assert.assertTrue(homePage.isLoaded(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 10)
    public void verifyRangeDisplayed() {
        Assert.assertTrue(homePage.isRangeDisplayed());
        System.out.println("Range is displayed");
    }

    @Test(priority = 11)
    public void verifyRangeUnitIsKm() {
        Assert.assertTrue(homePage.isRangeUnitKmDisplayed(), "Range unit is not displayed as km");
        System.out.println("Range unit is displayed as km");
    }

    @Test(priority = 12)
    public void verifyODOTextDisplayed() {
        Assert.assertTrue(homePage.isODOTextDisplayed());
        System.out.println("ODO text is displayed");
    }

    @Test(priority = 13)
    public void verifyODOValueDisplayed() {
        Assert.assertTrue(homePage.isODOValueDisplayed());
        System.out.println("ODO value is displayed");
    }

    @Test(priority = 14)
    public void verifyODOUnitIsKmDisplayed() {
        Assert.assertTrue(homePage.isODOUnitKmDisplayed());
        System.out.println("ODO unit is displayed as km");
    }

    @Test(priority = 15)
    public void verifyModeIconDisplayed() {
        Assert.assertTrue(homePage.isModeIconDisplayed());
        System.out.println("Mode Icon is displayed");
    }

    @Test(priority = 16)
    public void verifyModeIsDisplayed() {
        Assert.assertTrue(homePage.isModeDisplayed());
        System.out.println("Mode is displayed");
    }

    @Test(priority = 17)
    public void verifyScooterImageDisplayed() {
        Assert.assertTrue(homePage.isScooterImageDisplayed());
        System.out.println("Scooter Image is displayed");
    }

    @Test(priority = 18)
    public void verifySettingIconDisplayed() {
        Assert.assertTrue(homePage.isSettingIconDisplayed());
        System.out.println("Settings icon is displayed");
    }

    @Test(priority = 19)
    public void verifyTapSettingsIcon() {
        homePage.tapSettingsIcon();
        System.out.println("My garage screen opened");

        driver.navigate().back();

        Assert.assertTrue(homePage.isLoaded(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 20)
    public void verifyPingIconDisplayed() {
        Assert.assertTrue(homePage.isPingIconDisplayed());
        System.out.println("Ping Icon is displayed");
    }

    @Test(priority = 21)
    public void verifyTapPingIcon() {
        homePage.tapPingIcon();
        System.out.println("Ping My Scooter Bottom Sheet Opened");

        homePage.tapPingBottomSheetClose();
        System.out.println("Ping bottom sheet closed");

        Assert.assertTrue(homePage.isLoaded(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 22)
    public void verifyVehicleStateDisplayed() {
        Assert.assertTrue(homePage.isVehicleStatusDisplayed());
        System.out.println("Vehicle State is displayed");
    }

    @Test(priority = 23)
    public void verifyNavigationIconDisplayed() {
        Assert.assertTrue(homePage.isNavigationIconDisplayed());
        System.out.println("Navigation Icon is visible");
    }

    @Test(priority = 24)
    public void verifyTapNavigationIcon() {
        homePage.tapNavigationIcon();
        System.out.println("Find my scooter screen opened");

        driver.navigate().back();

        Assert.assertTrue(homePage.isLoaded(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 25)
    public void verifyVehicleLocationNotFoundToastMessage() {
        homePage.tapNavigationIcon();

        Assert.assertTrue(homePage.isVehicleLocationNotFoundToastDisplayed(),
                "Vehicle location not found toast is not displayed");

        String toastMessage = homePage.getVehicleLocationNotFoundToastMessage();
        System.out.println("Toast message: " + toastMessage);

        Assert.assertEquals(toastMessage, "Vehicle Location not found");

        driver.navigate().back();

        Assert.assertTrue(homePage.isLoaded(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 26)
    public void verifyRideInsightsCardDisplayed() {
        Assert.assertTrue(homePage.isRideInsightsCardDisplayed());
        System.out.println("Ride insights card is displayed");
    }

    @Test(priority = 27)
    public void  verifyRideStatsIconDisplayed(){
        Assert.assertTrue(homePage.isRideStatsIconDisplayed());
        System.out.println("Ride insights icon is displayed");
    }

    @Test(priority = 28)
    public void verifyRideStatsDisplayed(){
        Assert.assertTrue(homePage.isRideStatsDisplayed());
        System.out.println("Ride stats text is displayed");
    }

    @Test(priority = 29)
    public void verifyLast30DaysTextDisplayed(){
        Assert.assertTrue(homePage.isLast30DaysTextDisplayed());
        System.out.println("Last 30 days text is displayed");
    }


//    @Test
//    public void verifyBackArrowDisplayed(){
//        Assert.assertTrue(homePage.isRideInsightsArrowDisplayed());
//        System.out.println("Ride insights arrow is visible");
//    }

    @Test(priority = 30)
    public void verifyTapRideStats() {
        homePage.tapRideStats();
        System.out.println("Ride statistics screen opened");

        homePage.returnToHomeFromDetail();

        Assert.assertTrue(homePage.isAnyHomeContentVisible(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 31)
    public void verifyYouSavedTextDisplayed(){
        Assert.assertTrue(homePage.isYouSavedTextDisplayed());
        System.out.println("You saved text is displayed");
    }

    @Test(priority = 32)
    public void verifyYouSavedIconDisplayed(){
        Assert.assertTrue(homePage.isRupeeIconDisplayed());
        System.out.println("You saved icon is displayed");
    }

    @Test(priority = 33)
    public void verifyYouSavedValueDisplayed(){
        Assert.assertTrue(homePage.isYouSavedValueDisplayed());
        System.out.println("You saved value is displayed");
    }
    @Test(priority = 34)
    public void verifyTapYouSaved() {
        homePage.tapYouSaved();
        System.out.println("Your savings card screen opened");

        homePage.tapBackArrow();
        Assert.assertTrue(homePage.isAnyHomeContentVisible(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }
    @Test(priority = 35)
    public void verifyCO2SavedDisplayed(){

        Assert.assertTrue(homePage.isCO2SavedTextDisplayed());
        System.out.println("CO2 saved text is displayed");
    }
    @Test(priority = 36)
    public void verifyBatteryTextDisplayed(){

        Assert.assertTrue(homePage.isBatteryTextDisplayed());
        System.out.println("Battery text is displayed");
    }
    @Test(priority = 37)
    public void verifyLastChargedTextDisplayed(){

        Assert.assertTrue(homePage.isLastChargedTextDisplayed());
        System.out.println("Last charged to text is displayed");
    }
    @Test(priority = 38)
    public void verifyChargingPercentageDisplayed(){

        Assert.assertTrue(homePage.isChargingPercentageDisplayed());
        System.out.println("Charging percentage is displayed");
    }
    @Test(priority = 39)
    public void verifyChargingHistoryButtonDisplayed(){

        Assert.assertTrue(homePage.isChargingHistoryButtonDisplayed());
        System.out.println("Charging history button is displayed");
    }
    @Test(priority = 40)
    public void verifyTapChargingHistoryButton(){

        homePage.tapChargingHistory();
        System.out.println("Charging history screen opened");

        homePage.returnToHomeFromDetail();

        Assert.assertTrue(homePage.isAnyHomeContentVisible(), "User is not back on home screen");
        System.out.println("Returned to home screen");
    }

    @Test(priority = 41)
    public void verifyFooterTextDisplayed(){

        Assert.assertTrue(homePage.isFooterTextDisplayed());
        System.out.println("Simple by design text is displayed in the footer");

    }

    @Test(priority = 42)
    public void verifyFooterText2Displayed(){

        Assert.assertTrue(homePage.isFooterText2Displayed());
        System.out.println("Uncomplicated Intelligence text is displayed in the footer");

    }

    @Test(priority = 43)
    public void verifyFooterText3Displayed(){

        Assert.assertTrue(homePage.isFooterText3Displayed());
        System.out.println("Simpleenergy Private Limited text is displayed in the footer");

    }

    @Test(priority = 44)
    public void verifyFooterLogoDisplayed(){

        Assert.assertTrue(homePage.isFooterLogoDisplayed());
        System.out.println("Logo is displayed in the footer");

    }

}
