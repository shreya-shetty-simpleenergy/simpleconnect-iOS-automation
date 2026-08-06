package tests;

import base.LoggedInBaseTest;
import com.beust.ah.A;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.MyScooterPage;

public class MyScooterTest extends LoggedInBaseTest {

    MyScooterPage myScooter;

    @BeforeMethod
    public void setUpMyScooterPage() {
        myScooter = new MyScooterPage(driver);
    }

    @Test(priority = 1)
    public void verifyMyScootersCardIsDisplayed() {
        Assert.assertTrue(myScooter.isMyScootersCardDisplayed());
        System.out.println("My scooter card is displayed in the profile screen");

    }

    @Test(priority = 2)
    public void verifyScooterIconIsDisplayed() {
        Assert.assertTrue(myScooter.isScooterIconDisplayed());
        System.out.println("Scooter icon is displayed in my scooter card");
    }

    @Test(priority = 3)
    public void verifyIsNavigationIconVisibleAndClickable() {
        Assert.assertTrue(myScooter.isNavigationIconDisplayed());
        System.out.println("Navigation icon is visible in my scooters card");

        myScooter.tapNavigationIcon();
        System.out.println("Navigation icon is clickabled");

        myScooter.tapOnMyScooterBSClose();
    }
    @Test(priority = 4)
    public void verifyWhenOneHasBasePackAndOtherHasSimplePack() {
        Assert.assertTrue(myScooter.isBasePackBadgeDisplayed());
        System.out.println("Base pack badge is displayed for the vehicle");

        Assert.assertTrue(myScooter.isSimpleSuperPackBadgeDisplayed());
        System.out.println("Simple SuperPack badge is displayed for the vehicle");
    }
    @Test(priority = 5)
    public void verifyWhenThereAreMoreThan3Vehicles() {
        Assert.assertTrue(myScooter.areMultipleVehiclesPresent());
        System.out.println("First 2 subscription badges are displayed and remaining with +number is displayed as per the design");
    }

    @Test(priority = 6)
    public void verifyTappingOnMyScootersCard() {
        myScooter.tapMyScootersCard();
        System.out.println("My scooter bottom sheet opened");
    }

    @Test(priority = 7)
    public void verifyMyScootersTitleIsDisplayed() {
        Assert.assertTrue(myScooter.isBottomSheetTitleDisplayed());
        System.out.println("My scooters title is displayed in the bottom sheet");
    }

    @Test(priority = 8)
    public void verifyCloseIconIsVisibleAndClickable() {
        Assert.assertTrue(myScooter.isCloseIconDisplayed());
        System.out.println("Close icon is displayed in my scooter bottom sheet");

        myScooter.tapOnMyScooterBSClose();
        System.out.println("Close icon is clickable");
    }

    @Test(priority = 9)
    public void verifyCarouselCardsAreDisplayed() {

        myScooter.tapMyScootersCard();

        Assert.assertTrue(
                myScooter.isScooterCardDisplayed(),
                "Scooter carousel should be displayed.");

        System.out.println("Scooter carousel is displayed successfully.");
    }
    @Test(priority = 10)
    public void verifyUserCanSwipeCarouselCards() throws InterruptedException {

        String firstScooter = myScooter.getActiveScooterName();

        System.out.println("Before Swipe : " + firstScooter);

        myScooter.swipeCarouselLeft();

        Thread.sleep(1000);

        String secondScooter = myScooter.getActiveScooterName();

        System.out.println("After Swipe : " + secondScooter);

        Assert.assertNotEquals(
                secondScooter,
                firstScooter,
                "Carousel should move to the next scooter.");

        System.out.println("User can successfully swipe between scooter cards.");
    }

    @Test(priority = 11)
    public void verifyVehicleNameIsDisplayed() {
        myScooter.isFirstVehicleNameDisplayed();
        System.out.println("Scooter name is displayed");
    }

    @Test(priority = 12)
    public void verifyModelAndVariantNameIsDisplayed() {
        myScooter.isModelNameDisplayed();
        System.out.println("Model name is displayed");

        myScooter.isVariantNameDisplayed();
        System.out.println("Variant name is displayed");

    }

    @Test(priority = 13)
    public void verifySubscriptionBadgeIsDisplayed() {
        Assert.assertTrue(myScooter.isSubscriptionBadgeDisplayed());
        System.out.println("Simple SuperPack badge is displayed ");
    }

    @Test(priority = 14)
    public void verifyDetailsButtonIsDisplayed() {
        Assert.assertTrue(myScooter.isDetailsButtonDisplayed());
        System.out.println("Details button is displayed");
    }
    @Test(priority = 15)
    public void verifyEditNameButtonIsDisplayed() {
        Assert.assertTrue(myScooter.isEditNameButtonDisplayed());
        System.out.println("Edit name button is displayed");
    }
    @Test(priority = 16)
    public void verifyDetailsButtonTap() {
        myScooter.tapOnDetailsButton();
        System.out.println("Navigated to My Scooters screen");
    }

    @Test(priority = 17)
    public void verifyEditButtonTap() {
        myScooter.tapOnEditNameButton();
        System.out.println("Customise scooter name bottom sheet opened");
    }
    @Test(priority = 18)
    public void verifyMyScooterScreenTitleIsDisplayed() {
        Assert.assertTrue(myScooter.isMyScooterScreenTitleDisplayed());
        System.out.println("My scooter title is displayed in the my scooter screen");
    }
    @Test(priority = 19)
    public void verifyMyScootersBackBtnIsVisibleAndTappable() {
        Assert.assertTrue(myScooter.isMyScooterBackButtonDisplayed());
        System.out.println("Back button is displayed");

        myScooter.tapOnMyScootersBackButton();
        System.out.println("Back button is clickable");
    }

    @Test(priority = 20)
    public void verifyScooterNameIsDisplayed() {
        Assert.assertTrue(myScooter.isScooterNameDisplayed());
        System.out.println("Scooter name is displayed");
    }

    @Test(priority = 21)
    public void verifyScooterModelAndVariantIsDisplayed() {
        Assert.assertTrue(myScooter.isScooterModelDisplayed());
        System.out.println("Scooter model is displayed");

        Assert.assertTrue(myScooter.isScooterVariantDisplayed());
        System.out.println("Scooter Variant is displayed");
    }

    @Test(priority = 22)
    public void verifyBasePackBadgeIsDisplayed() {
        Assert.assertTrue(myScooter.isBasePackBadgeSubscriptionDisplayed());
        System.out.println("Base pack badge is displayed");
    }

    @Test(priority = 23)
    public void verifyEditNameBtnIsDisplayed() {
        Assert.assertTrue(myScooter.isEditNameButtonDisplayedInMyScootersScreen());
        System.out.println("Edit name button is displayed in my scooters screen");
    }

}