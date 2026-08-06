package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BatteryPage;

import java.awt.*;

public class BatteryTest extends LoggedInBaseTest {
    BatteryPage battery;



    @BeforeMethod
    public void setUpBatteryPage() {
        battery = new BatteryPage(driver);
        Assert.assertTrue(battery.isSocValueDisplayed(), "Soc value is displayed");
    }

    @Test(priority = 1)
    public void verifyTapSocValue(){
        battery.tapSocValue();
        System.out.println("Battery bottom sheet opened");


    }
    @Test(priority = 2)
    public void verifyTapCloseIcon(){
        battery.tapCloseIcon();
        System.out.println("Battery bottom sheet closed");

    }
    @Test(priority = 3)
    public void verifyScooterImageIsDisplayed(){
        battery.tapSocValue();
        System.out.println("Battery screen opened");

        Assert.assertTrue(battery.isScooterImageDisplayed());
        System.out.println("Scooter Image is displayed");
    }
    @Test(priority = 4)
    public void verifyBatteryTextDisplayed(){
        Assert.assertTrue(battery.isBatteryTextDisplayed());
        System.out.println("Battery text is displayed");
    }
    @Test(priority = 5)
    public void verifyBatteryPercentageDisplayed(){
        Assert.assertTrue(battery.isBatteryPercentageDisplayed());
        System.out.println("Battery percentage is displayed");
    }
    @Test(priority = 6)
    public void verifySubtitleDisplayed(){
        Assert.assertTrue(battery.isSubtitleTextDisplayed());
        System.out.println("Current charge and estimated range synced with your scooter text is displayed");
    }
    @Test(priority = 7)
    public void verifyModeDisplayed(){
        Assert.assertTrue(battery.isModeDisplayed());
        System.out.println("Mode is displayed");
    }
    @Test(priority = 8)
    public void verifyModeIconDisplayed() {
        Assert.assertTrue(battery.isModeIconDisplayed());
        System.out.println("Mode Icon is displayed");
    }
    @Test(priority = 9)
    public void verifyRangeDisplayed(){
        Assert.assertTrue(battery.isRangeDisplayed());
        System.out.println("Range is displayed");
    }
    @Test(priority = 10)
    public void verifyRangeUnitIsKm() {
        Assert.assertTrue(battery.isRangeUnitKmDisplayed(), "Range unit is not displayed as km");
        System.out.println("Range unit is displayed as km");
    }
    @Test(priority = 11)
    public void verifyChargingHistoryButtonDisplayed(){
        Assert.assertTrue(battery.isChargingHistoryButtonDisplayed());
        System.out.println("Charging history button is visible");
    }
    @Test(priority = 12)
    public void tapChargingHistory(){
        battery.tapChargingHistory();
        System.out.println("Charging history screen opened");

        driver.navigate().back();
    }




}
