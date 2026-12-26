package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.PingMyScooter;

public class PingTest extends LoggedInBaseTest {

    PingMyScooter ping;


    @BeforeMethod
    public void setUpPingMyScooter() {
        ping = new PingMyScooter(driver);
        Assert.assertTrue(ping.isPingIconDisplayed(), "Ping icon is displayed");
    }

    @Test(priority = 1)
    public void verifyPingIconDisplayed() {
        Assert.assertTrue(ping.isPingIconDisplayed());
        System.out.println("Ping Icon is displayed");
    }

    @Test(priority = 2)
    public void verifyTapPingIcon() {
        ping.tapPingIcon();
        System.out.println("Ping My Scooter Bottom Sheet Opened");

    }

    @Test(priority = 3)
    public void verifyPingTitleTextDisplayed(){
        Assert.assertTrue(ping.isPingTitleTextDisplayed());
        System.out.println("Ping My Scooter title text is displayed");

    }

    @Test(priority = 4)
    public void verifyScooterImageDisplayed(){
        Assert.assertTrue(ping.isScooterIconDisplayed());
        System.out.println("Scooter image is displayed");

    }

    @Test(priority = 5)
    public void verifySignalTypeLabelDisplayed(){
        Assert.assertTrue(ping.isSignalTypeLabelDisplayed());
        System.out.println("Select signal type label is displayed");

//        ping.tapPingBottomSheetClose();
//        System.out.println("Ping bottom sheet closed");
//
//        Assert.assertTrue(ping.isLoaded(), "User is not back on home screen");
//        System.out.println("Returned to home screen");
    }

    @Test (priority = 6)
    public void verifyTapSignalTypeOptions(){
        ping.openSignalTypeDropdown();
        System.out.println("Dropdown is opened");
    }


    @Test(priority = 7)
    public void verifySignalOptionsDisplayed() {
        ping.openSignalTypeDropdown();

        Assert.assertTrue(ping.arePingSignalOptionsDisplayed(),
                "Lights, Horn, and Both options are not displayed");
        System.out.println("Lights, Horn, and Both options are displayed");

    }

    @Test(priority = 8)
    public void verifyLightsOptionDisplayed() {

        Assert.assertTrue(ping.isLightsOptionDisplayed(),
                "Lights option is not displayed");
        System.out.println("Lights option is displayed");

    }

    @Test(priority = 9)
    public void verifyHornOptionDisplayed() {

        Assert.assertTrue(ping.isHornOptionDisplayed(),
                "Horn option is not displayed");
        System.out.println("Horn option is displayed");


    }

    @Test(priority = 10)
    public void verifyBothOptionDisplayed() {

        Assert.assertTrue(ping.isBothOptionDisplayed(),
                "Both option is not displayed");
        System.out.println("Both option is displayed");

        ping.tapPingBottomSheetClose();
        System.out.println("Ping bottom sheet closed");


    }
    @Test(priority = 11)
    public void verifyTapAnyOption(){
        ping.tapPingIcon();
        System.out.println("Ping bottom sheet is opened");

        ping.openSignalTypeDropdown();
        System.out.println("Dropdown is opened");

        ping.tapHornOption();
        System.out.println("Horn option is selected");

        ping.tapPingBottomSheetClose();
        System.out.println("Ping bottom sheet closed");

    }
    @Test(priority = 13)
    public void verifyTapPingMyScooterChangesLabelToPinging() {
    ping.tapPingIcon();
    System.out.println("Ping My Scooter Bottom Sheet Opened");

    ping.tapPingMyScooterButton();

    Assert.assertTrue(ping.isPingingLabelDisplayed(),
            "Button label did not change to Pinging...");

    System.out.println("Button label changed to Pinging...");
}

    @Test(priority = 12)
    public void verifyHornOptionIsSelected() throws InterruptedException {
        ping.tapPingIcon();
        System.out.println("Ping My Scooter Bottom Sheet Opened");

       ping.openSignalTypeDropdown();
        ping.tapHornOption();
        System.out.println("Horn option is selected");

        ping.tapPingBottomSheetClose();

//        Assert.assertTrue(ping.isHornOptionHighlighted(),
//                "Horn option is not highlighted");
//        System.out.println("Horn option is highlighted");
    }
//    @Test(priority = 12)
//    public void verifyHornOptionIsHighlightedWhenSelected() {
//        ping.tapPingIcon();
//        System.out.println("Ping My Scooter Bottom Sheet Opened");
//
//        ping.openSignalType2Dropdown();
//        System.out.println("Dropdown is opened");
//
//        ping.tapHornOption();
//        System.out.println("Horn option is selected");
//
//        ping.tapPingBottomSheetClose();
//        System.out.println("Ping bottom sheet closed");
//    }




    @Test(priority = 14)
    public void verifyFindMyScooterDisplayed(){
        ping.tapPingIcon();
        System.out.println("Ping My Scooter Bottom Sheet Opened");

        Assert.assertTrue(ping.isFindMyScooterTextDisplayed());
        System.out.println("Find my scooter is displayed");
    }
    @Test(priority = 15)
    public void verifyTapFindMyScooter(){
        ping.tapFindMyScooter();
        System.out.println("Find my scooter button tapped");

//        ping.tapPingIcon();
//
//        ping.openSignalTypeDropdown();

    }







}
