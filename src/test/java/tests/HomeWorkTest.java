
package tests;

import base.LoggedInBaseTest;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.appmanagement.ApplicationState;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomeWorkPage;

import java.time.Duration;

public class HomeWorkTest extends LoggedInBaseTest {

    private HomeWorkPage homeWork;

    @BeforeMethod
    public void initializeHomeWorkPage() {
        homeWork = new HomeWorkPage(driver);
    }

    // TC_Home_Work_001
    @Test(priority = 1)
    public void verifyHomeAndWorkTabsAreDisplayed() {

        homeWork.tapBottomNavigation();
        homeWork.tapFavouritesCard();

        Assert.assertTrue(
                homeWork.isFavouritesScreenDisplayed(),
                "Favourites screen is not displayed"
        );

        Assert.assertTrue(
                homeWork.isHomeCardDisplayed(),
                "Home card is not displayed"
        );

        Assert.assertTrue(
                homeWork.isWorkCardDisplayed(),
                "Work card is not displayed"
        );
        System.out.println("Home and Work cards are displayed");
    }

    // TC_Home_Work_002
    @Test(priority = 2)
    public void verifySetNowButtonIsDisplayedForHomeAndWork() {

        Assert.assertTrue(
                homeWork.isSetNowDisplayed(),
                "Set Now button is not displayed"
        );
        System.out.println("Set Now button is displayed for home and work");
    }

    // TC_Home_Work_003
    @Test(priority = 7)
    public void verifySetNowButtonIsNotDisplayedAfterAddressIsAdded() {

        Assert.assertFalse(
                homeWork.isSetNowDisplayed(),
                "Set Now button is displayed even though the address is already added"
        );
        System.out.println("Set now button is not displayed after the home or work address is added");
    }

    // TC_Home_Work_004
    @Test(priority = 8)
    public void verifyHomeCardNavigationWhenAddressIsAdded() {

        homeWork.tapHomeCard();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> homeWork.isNavigateRouteScreenDisplayed()),
                "User is not navigated to the Navigate Route screen after tapping Home"
        );
        System.out.println("Navigated to route screen");
    }

    // TC_Home_Work_005
    @Test(priority = 9)
    public void verifyWorkCardNavigationWhenAddressIsAdded() throws InterruptedException {

        homeWork.tapRouteScreenClose();

        Thread.sleep(3000);
        homeWork.tapWorkCard();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        Assert.assertTrue(
                wait.until(d -> homeWork.isNavigateRouteScreenDisplayed()),
                "User is not navigated to the Navigate Route screen after tapping Home"
        );
        System.out.println("Navigated to route screen");
    }

    // TC_Home_Work_006
    @Test(priority = 3)
    public void verifySetNowButtonNavigationForHome() {

        homeWork.tapHomeSetNow();

        Assert.assertTrue(
                homeWork.isHomeSearchScreenDisplayed(),
                "User is not navigated to the Search screen after tapping Home Set Now"
        );
        System.out.println("Navigated to search screen after tapping on home set now ");
    }

    // TC_Home_Work_007
    @Test(priority = 4)
    public void verifySetNowButtonNavigationForWork() {

        driver.navigate().back();

        homeWork.tapWorkSetNow();

        Assert.assertTrue(
                homeWork.isWorkSearchScreenDisplayed(),
                "User is not navigated to the Search screen after tapping Work Set Now"
        );
        System.out.println("Navigated to search screen after tapping on work set now ");

    }

    // TC_Home_Work_008
    @Test(priority = 5)
    public void verifyUserCanSetHomeAddress() {

        driver.navigate().back();
        homeWork.tapHomeSetNow();

        homeWork.searchLocation("Goa");
        homeWork.selectLocationResult("Goa");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> homeWork.isHomeCardDisplayed()),
                "Home card is not displayed after setting the Home address"
        );

        Assert.assertTrue(
                wait.until(d -> !homeWork.isSetNowDisplayed()),
                "Set Now button is still displayed after setting the Home address"
        );

        System.out.println("Home address is set successfully");
    }
    // TC_Home_Work_009
    @Test(priority = 6)
    public void verifyUserCanSetWorkAddress() {

        homeWork.tapWorkSetNow();
        homeWork.searchLocation("Udupi");
        homeWork.selectLocationResult("Udupi");

        Assert.assertTrue(
                homeWork.isWorkCardDisplayed(),
                "Work card is not displayed after setting the Work address"
        );
        System.out.println("Work address is set");
    }

    // TC_Home_Work_010
    @Test(priority = 10)
    public void verifyDeletingSavedHomeWorkAddress() {

        homeWork.removeHomeAddress();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> homeWork.isHomeSetNowDisplayedAfterRemoval()),
                "Set Now button is not displayed after removing the saved address"
        );
        System.out.println("Saved home address is deleted");
    }

    // TC_Home_Work_011
    @Test(priority = 11)
    public void verifyEditIconIsDisplayedOnWorkCard() {

        homeWork.tapMainEditButton();

        Assert.assertTrue(
                homeWork.isWorkEditIconDisplayed(),
                "Work card edit icon is not displayed"
        );
        System.out.println("Edit icon is displayed in the work card");
    }

    // TC_Home_Work_012
    @Test(priority = 12)
    public void verifyWorkCardEditOptions() {

        homeWork.tapWorkEditButton();

        Assert.assertTrue(
                homeWork.isRemoveOptionDisplayed(),
                "Remove option is not displayed"
        );

        Assert.assertTrue(
                homeWork.isModifyLocationOptionDisplayed(),
                "Modify Location option is not displayed"
        );
        System.out.println("Remove and Modify options are displayed");
    }

    // TC_Home_Work_013
    @Test(priority = 13)
    public void verifyRemoveOptionDeletesWorkLocation() {

        homeWork.tapRemoveLocation();
        homeWork.tapConfirmBtnInRemoveBS();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(d -> homeWork.isWorkSetNowDisplayedAfterRemoval()),
                "Work location was not removed or Set Now was not displayed"
        );
        System.out.println("Work location removed");
    }

    // TC_Home_Work_014
    @Test(priority = 14)
    public void verifyModifyLocationUpdatesWorkAddress() throws InterruptedException {


        String newAddress = "Bengaluru";

        Thread.sleep(5000);
        homeWork.tapWorkSetNow();
        homeWork.searchLocation("Mumbai");
        homeWork.selectLocationResult("Mumbai");

        homeWork.tapMainEditButton();
        homeWork.tapWorkEditButton();
        homeWork.tapModifyLocation();
        homeWork.enterLocation(newAddress);
        homeWork.selectLocationResult(newAddress);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String updatedAddress = "Karnataka";

        Assert.assertTrue(
                wait.until(d -> homeWork.isLocationDisplayed(updatedAddress)),
                "Work card was not updated with the newly saved address"
        );
        System.out.println("Work card updated with the newly saved location");
    }


    // TC_Home_Work_015
    @Test(priority = 15)
    public void verifyModifyLocationScreenAppearsForHome() {

        homeWork.tapHomeSetNow();
        homeWork.searchLocation("Udupi");
        homeWork.selectLocationResult("Udupi");

        homeWork.tapMainEditButton();
        homeWork.tapHomeEditButton();
        homeWork.tapModifyLocation();


        Assert.assertTrue(
                homeWork.isHomeModifyScreenDisplayed(),
                "Modify Location screen did not display the Choose Home Address placeholder"
        );
        System.out.println("Modify location screen is displayed for home");
    }


    // TC_Home_Work_016
    @Test(priority = 16)
    public void verifyUserCanSearchAndSetHomeLocation() {

        String newAddress = "Goa";


//        homeWork.tapHomeEditButton();
//        homeWork.tapModifyLocation();
        homeWork.enterLocation(newAddress);
        homeWork.selectLocationResult(newAddress);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(d -> homeWork.isLocationDisplayed(newAddress)),
                "Home card does not display the newly saved Home address"
        );
        System.out.println("Home Card updated with newly added location");
    }

    // TC_Home_Work_024
    @Test(priority = 17)
    public void verifyPersistenceOfModifiedHomeAfterRelaunch() throws InterruptedException {


        String newAddress = "Udupi";

        homeWork.tapMainEditButton();
        homeWork.tapHomeEditButton();
        homeWork.tapModifyLocation();
        homeWork.enterLocation(newAddress);
        homeWork.selectLocationResult(newAddress);

        homeWork.relaunchApplication();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        wait.until(d ->
                driver.queryAppState("com.sepl.ios") == ApplicationState.RUNNING_IN_FOREGROUND
        );
        Thread.sleep(3000);

        // Navigate to Navigation screen
        homeWork.tapBottomNavigation();

        // Open Favourites
        homeWork.tapFavouritesCard();

        String updatedAddress = "Karnataka";

        Assert.assertTrue(
                wait.until(d -> homeWork.isLocationDisplayed(updatedAddress)),
                "home card was not updated with the newly saved address"
        );
        System.out.println("Home card displayed updated address after relaunch");
    }



    // TC_Home_Work_020
    @Test(priority = 18)
    public void verifyModifyLocationScreenAppearsForWork() {

        homeWork.tapMainEditButton();
        homeWork.tapWorkEditButton();
        homeWork.tapModifyLocation();


        Assert.assertTrue(
                homeWork.isWorkModifyScreenDisplayed(),
                "Modify Location screen did not display the Choose Work Address placeholder"
        );
        System.out.println("Modify location screen is displayed for work");

    }


    // TC_Home_Work_021
    @Test(priority = 19)
    public void verifyUserCanSearchAndSetWorkLocation() {


        String newAddress = "Udupi";


        homeWork.enterLocation(newAddress);
        homeWork.selectLocationResult(newAddress);


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String updatedAddress = "Karnataka";

        Assert.assertTrue(
                wait.until(d -> homeWork.isLocationDisplayed(updatedAddress)),
                "Work card was not updated with the newly saved address"
        );
        System.out.println("Work Card updated with newly added location");

    }


    // TC_Home_Work_024
    @Test(priority = 20)
    public void verifyPersistenceOfModifiedWorkAfterRelaunch() throws InterruptedException {


        String newAddress = "Simple Energy Headquarters";

        homeWork.tapMainEditButton();
        homeWork.tapWorkEditButton();
        homeWork.tapModifyLocation();
        homeWork.enterLocation(newAddress);
        homeWork.selectLocationResult(newAddress);

        homeWork.relaunchApplication();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        wait.until(d ->
                driver.queryAppState("com.sepl.ios") == ApplicationState.RUNNING_IN_FOREGROUND
        );
        Thread.sleep(3000);

        // Navigate to Navigation screen
        homeWork.tapBottomNavigation();

        // Open Favourites
        homeWork.tapFavouritesCard();

        String updatedAddress = "2/2, 9th Floor, Wing A, North Gate Phase 2, Venkatala, Yelahanka, Bengaluru, Karnataka, 560064";

        Assert.assertTrue(
                wait.until(d -> homeWork.isLocationDisplayed(updatedAddress)),
                "Work card was not updated with the newly saved address"
        );
        System.out.println("Work card displayed updated address after relaunch");
    }

}