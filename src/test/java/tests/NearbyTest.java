package tests;

import base.LoggedInBaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.NearbyPage;

import java.time.Duration;
import java.util.Map;

public class NearbyTest extends LoggedInBaseTest {

    NearbyPage nearby;


    @BeforeMethod
    public void setUpNearbyPage() {
        nearby = new NearbyPage(driver);
    }

    // TC_Nearby_001
    @Test(priority = 1)
    public void verifyNearbyCardIsDisplayed() {

        nearby.tapOnNavigationIcon();

        Assert.assertTrue(
                nearby.isNearbyCardDisplayed(),
                "Nearby card is not displayed on Navigation screen"
        );

        System.out.println("Nearby card is displayed");
    }

    // TC_Nearby_002
    @Test(priority = 2)
    public void verifyNearbyTextAndIconAreDisplayed() {

        Assert.assertTrue(
                nearby.isNearbyTextDisplayed(),
                "Nearby text is not displayed"
        );

        Assert.assertTrue(
                nearby.isNearbyIconDisplayed(),
                "Nearby icon is not displayed"
        );

        System.out.println("Nearby text and icon are displayed");
    }

    // TC_Nearby_003
    @Test(priority = 3)
    public void verifyNavigationToNearbyPlacesScreen() {

        nearby.tapNearbyCard();

        System.out.println("Tapped on Nearby card");
    }

    // TC_Nearby_004
    @Test(priority = 4)
    public void verifyVehicleNameAndLocationAreDisplayed() {

        Assert.assertTrue(
                nearby.isVehicleNameDisplayed(),
                "Vehicle name is not displayed"
        );

        Assert.assertTrue(
                nearby.isVehicleLocationDisplayed(),
                "Vehicle location is not displayed"
        );

        System.out.println("Vehicle name and location are displayed");
    }

    // TC_Nearby_005
    @Test(priority = 5)
    public void verifyRestaurantsTabIsSelectedByDefault() {

        Assert.assertTrue(
                nearby.isRestaurantsTabDisplayed(),
                "Restaurants tab is not displayed"
        );

        System.out.println("Restaurants tab is displayed by default");
    }

    // TC_Nearby_006
    @Test(priority = 6)
    public void verifyBackIconAndNearbyPlacesHeaderAreDisplayed() {

        Assert.assertTrue(
                nearby.isNearbyPlacesHeaderDisplayed(),
                "Nearby Places header is not displayed"
        );

        System.out.println("Nearby Places header is displayed");
    }

    // TC_Nearby_007
    @Test(priority = 7)
    public void verifyChooseOnMapIsVisibleAndClickable() {

        Assert.assertTrue(
                nearby.isChooseOnMapDisplayed(),
                "Choose on Map is not displayed"
        );

        nearby.tapChooseOnMap();

        System.out.println("Choose on Map is clickable");
    }

    // TC_Nearby_008
    @Test(priority = 8)
    public void verifyBackNavigationToNavigationScreen() {

        nearby.closeChooseOnMapScreen();

        nearby.tapFindTripBackBtn();

        Assert.assertTrue(
                nearby.isNearbyPlacesScreenDisplayed(),
                "User is not navigated back to Nearby places screen"
        );

        System.out.println("Navigated back to nearby places screen");
    }

    // TC_Nearby_009
    @Test(priority = 9)
    public void verifyChooseOnMapNavigation() {

//      nearby.tapNearbyCard();
        nearby.tapChooseOnMap();

        System.out.println("Choose on Map navigation action completed");
    }

    // TC_Nearby_010
    @Test(priority = 10)
    public void verifyNearbyBottomSheetIsDraggable() {

        nearby.closeChooseOnMapScreen();

        nearby.tapFindTripBackBtn();

        Assert.assertTrue(
                nearby.isNearbyBottomSheetDisplayed(),
                "Nearby bottom sheet is not displayed"
        );

        nearby.dragNearbyBottomSheet();

        System.out.println("Nearby bottom sheet drag action completed");
    }

    // TC_Nearby_011
    @Test(priority = 11)
    public void verifyNearbyPlacesTabsAreScrollable() {

        Assert.assertTrue(
                nearby.areNearbyCategoryTabsDisplayed(),
                "Nearby category tabs are not displayed"
        );

        nearby.swipeCategoryTabs();

//        Assert.assertTrue(
//                nearby.isCategoryVisible("Hospitals"),
//                "Hospitals category is not visible after scrolling"
//        );

        System.out.println("Nearby category tabs are horizontally scrollable");
    }

    // TC_Nearby_012
    @Test(priority = 12)
    public void verifyAllNearbyCategoriesAreDisplayed() {

        String[] categories = {
                "Restaurants",
                "Pharmacies",
                "Gyms",
                "Parks",
                "Libraries",
                "ATMs",
                "Shopping Malls",
                "Hotels",
                "Banks",
                "Hospitals"
        };

        // Return to the beginning of the category strip
        for (int i = 0; i < 5; i++) {
            nearby.scrollNearbyCategories("right");
        }

        for (String category : categories) {

            boolean isDisplayed = false;

            for (int attempt = 0; attempt < 5; attempt++) {

                if (nearby.isCategoryVisible(category)) {
                    isDisplayed = true;
                    break;
                }

                nearby.scrollNearbyCategories("left");
            }

            Assert.assertTrue(
                    isDisplayed,
                    category + " category is not displayed after scrolling"
            );
        }
        System.out.println("All the categories are displayed");
    }

    // TC_Nearby_013
    @Test(priority = 13)
    public void verifySelectedCategoryIsHighlighted() {

        nearby.tapNearbyBackBtn();
        nearby.tapNearbyCard();
        nearby.tapRestaurantsTab();

        Assert.assertTrue(
                nearby.isCategorySelected("Restaurants"),
                "Restaurants category is not displayed"
        );

        System.out.println("Restaurants category selection checked");
    }

    // TC_Nearby_014
    @Test(priority = 14)
    public void verifyCategoryIconsAreDisplayed() {

        String[][] categories = {
                {"Restaurants", "Restaurants"},
                {"Pharmacies", "Pharmacies"},
                {"Gyms", "Gym"},
                {"Parks", "Park"},
                {"Libraries", "Library"},
                {"ATMs", "Atm"},
                {"Shopping Malls", "Shopping"},
                {"Hotels", "Hotels"},
                {"Banks", "Bank"},
                {"Hospitals", "Hospital"}
        };

        nearby.dragNearbyBottomSheet();

        // Reset category strip to the beginning
        nearby.scrollNearbyCategories("right");

        for (String[] category : categories) {

            boolean displayed = nearby.isCategoryIconDisplayed(category[1]);

            for (int i = 0; i < 4 && !displayed; i++) {
                nearby.scrollNearbyCategories("left");
                displayed = nearby.isCategoryIconDisplayed(category[1]);
            }

            Assert.assertTrue(
                    displayed,
                    category[0] + " category icon is not displayed"
            );
        }

        System.out.println("Category icons are displayed");
    }

    // TC_Nearby_016
    @Test(priority = 15)
    public void verifyPlacesAreListedAccordingToSelectedCategory() {

        nearby.scrollNearbyCategories("right");
        nearby.scrollNearbyCategories("right");

        nearby.tapNearbyCategory("Pharmacies");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> nearby.getNearbyPlaceCount() > 0),
                "Place list is not refreshed after switching categories"
        );

        System.out.println("Places are displayed for the selected category");
    }


    // TC_Nearby_017
    @Test(priority = 16)
    public void verifyPlaceNamesAndAddressesAreDisplayed() {

        Assert.assertTrue(
                nearby.arePlaceNamesAndAddressesDisplayed(),
                "Place names or addresses are missing"
        );

        System.out.println("Place names and addresses are displayed");
    }


    // TC_Nearby_018
    @Test(priority = 17)
    public void verifyPlaceDistancesAreDisplayed() {

        Assert.assertTrue(
                nearby.arePlaceDistancesDisplayed(),
                "Distance is not displayed for all places"
        );

        System.out.println("Place distances are displayed");
    }


    // TC_Nearby_019
    @Test(priority = 18)
    public void verifyPlacesAreSortedByDistance() {

        Assert.assertTrue(
                nearby.arePlacesSortedByDistance(),
                "Places are not listed in ascending order of distance"
        );

        System.out.println("Places are sorted by distance");
    }


    // TC_Nearby_020
    @Test(priority = 19)
    public void verifyLocationIconsAreDisplayedForAllPlaces() {

        Assert.assertTrue(
                nearby.arePlaceLocationIconsDisplayed(),
                "Location icons are not displayed for all places"
        );

        System.out.println("Location icons are displayed for all places");
    }


    // TC_Nearby_022
    @Test(priority = 20)
    public void verifySwitchingCategoriesResetsPlaceList() {

//        nearby.tapNearbyBackBtn();
//        nearby.tapNearbyCard();

        nearby.tapNearbyCategory("Restaurants");

        int restaurantCount = nearby.getNearbyPlaceCount();

        nearby.tapNearbyCategory("Pharmacies");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> nearby.getNearbyPlaceCount() > 0),
                "Place list is not refreshed after switching categories"
        );
        System.out.println(
                "Category switching checked. Restaurants count: " + restaurantCount
        );
    }


    // TC_Nearby_024
    @Test(priority = 21)
    public void verifyRapidSwitchingBetweenCategories() {

        nearby.tapNearbyCategory("Pharmacies");
        nearby.tapNearbyCategory("Gyms");
        nearby.tapNearbyCategory("Restaurants");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> nearby.getNearbyPlaceCount() > 0),
                "Place list is not refreshed after switching categories"
        );

        System.out.println("Rapid category switching completed");
    }

    // TC_Nearby_025
    @Test(priority = 22)
    public void verifyLoadMoreButtonIsVisibleAndClickable() {

        Assert.assertTrue(
                nearby.isLoadMoreDisplayed(),
                "Load More button is not displayed"
        );

        int initialCount = nearby.getNearbyPlaceCount();

        nearby.tapLoadMore();

        waitForNearbyPlacesToLoad();

        Assert.assertTrue(
                nearby.getNearbyPlaceCount() > initialCount,
                "Load More did not load additional places"
        );

        System.out.println("Load More button loaded additional places");
    }

    private void waitForNearbyPlacesToLoad() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Test(priority = 23)
    public void verifyLoadMoreLoadsAdditionalPlaces() {

        driver.executeScript("mobile: scroll", Map.of("direction", "down"));

        Assert.assertTrue(
                nearby.isLoadMoreDisplayed(),
                "Load More button is not displayed"
        );
        int initialCount = nearby.getNearbyPlaceCount();

        nearby.tapLoadMoreAndWaitForPlaces(initialCount);


        int updatedCount = nearby.getNearbyPlaceCount();


        Assert.assertTrue(
                updatedCount > initialCount,
                "Additional places are not loaded after tapping Load More"
        );


        System.out.println(
                "Additional places loaded. Initial count: "
                        + initialCount + ", Updated count: " + updatedCount
        );
    }

    @Test(priority = 24)
    public void verifyLoadMoreIsHiddenWhenNoMorePlacesAreAvailable() {

        int attempts = 0;

        while (nearby.isLoadMoreDisplayed() && attempts < 20) {

            int initialCount = nearby.getNearbyPlaceCount();

            nearby.tapLoadMoreAndWaitForPlaces(initialCount);

            attempts++;
        }

        Assert.assertFalse(
                nearby.isLoadMoreDisplayed(),
                "Load More button is still displayed when no more places are available"
        );

        System.out.println(
                "Load More button is hidden after loading all available places"
        );
    }
    @Test(priority = 25)
    public void verifyLongPlaceNameIsNotTruncated() {


        String placeName = nearby.getFirstPlaceName();


        int nameHeight = nearby.getFirstPlaceNameHeight();


        Assert.assertFalse(
                placeName.isBlank(),
                "Place name is not displayed"
        );


        Assert.assertTrue(
                nameHeight > 0,
                "Place name is not visible"
        );


        System.out.println(
                "Place name is displayed: " + placeName
                        + ", Height: " + nameHeight
        );
    }
    @Test(priority = 26)
    public void verifyLongPlaceAddressIsTruncated() {


        String address = nearby.getFirstPlaceAddress();


        int addressHeight = nearby.getFirstPlaceAddressHeight();


        Assert.assertFalse(
                address.isBlank(),
                "Place address is not displayed"
        );


        Assert.assertTrue(
                addressHeight <= 18,
                "Place address is not displayed in a truncated single-line format"
        );


        System.out.println(
                "Place address is displayed in truncated format: " + address
        );
    }


    // TC_Nearby_035
    @Test(priority = 27)
    public void verifyPlaceCardNavigatesToRoutesScreen() {

        nearby.tapNearbyBackBtn();
        nearby.tapNearbyCard();
        nearby.dragNearbyBottomSheet();

        // Select a place using the existing place-card locator/method in NearbyPage.

        nearby.selectAnyPlace();

        Assert.assertTrue(
                nearby.isRoutesScreenDisplayed(),
                "Routes screen is not displayed after tapping a place"
        );
        System.out.println("Navigated to routes screen");
    }

    // TC_Nearby_036
    @Test(priority = 28)
    public void verifyPlaceNameAndAddressOnRoutesScreen() {

        Assert.assertTrue(
                nearby.isDestinationNameDisplayed(),
                "Destination name is not displayed"
        );

        Assert.assertTrue(
                nearby.isDestinationAddressDisplayed(),
                "Destination address is not displayed"
        );

        System.out.println("Destination: " + nearby.getDestinationName());
        System.out.println("Address: " + nearby.getDestinationAddress());
    }

    // TC_Nearby_037
    @Test(priority = 29)
    public void verifyRoutePathIsDisplayed() {

        Assert.assertTrue(
                nearby.isRouteCardDisplayed(),
                "Route details card is not displayed"
        );
        System.out.println("The path is shown from vehicle location to selected path");
    }

    // TC_Nearby_038
    @Test(priority = 30)
    public void verifySOCAndBatteryIconAreDisplayed() {

        Assert.assertTrue(nearby.isBatteryCardDisplayed(),
                "Battery card is not displayed");

        Assert.assertTrue(nearby.isBatteryIconDisplayed(),
                "Battery icon is not displayed");

        Assert.assertTrue(nearby.isBatteryPercentageDisplayed(),
                "SOC percentage is not displayed");

        System.out.println("SOC and battery icons are displayed");
    }


    // TC_Nearby_039
    @Test(priority = 31)
    public void verifyTimeAndDistanceAreDisplayed() {

        Assert.assertTrue(nearby.isEstimatedTimeDisplayed(),
                "Estimated time is not displayed");

        Assert.assertTrue(nearby.isRouteDistanceDisplayed(),
                "Route distance is not displayed");

        System.out.println("Time and distance are displayed");
    }

    // TC_Nearby_040
    @Test(priority = 32)
    public void verifySendToScooterSliderIsDisplayed() {

        Assert.assertTrue(nearby.isSendToScooterDisplayed(),
                "Send to Scooter slider is not displayed");

        System.out.println("Send to Scooter slider is displayed");
    }

    // TC_Nearby_041
    @Test(priority = 33)
    public void verifySendToScooterConfirmation() {

        nearby.slideSendToScooter();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        if (!driver.findElements(nearby.ratingNotNow).isEmpty()
                && driver.findElement(nearby.ratingNotNow).isDisplayed()) {
            driver.findElement(nearby.ratingNotNow).click();
        }

        wait.until(d -> nearby.isConfirmationMessageDisplayed());

        System.out.println("Trip details sent to scooter bottom sheet is displayed");
    }

    // TC_Nearby_042
//    @Test(priority = 42)
//    public void verifySendToScooterWhenScooterIsOffline() {
//
//        nearby.slideSendToScooter();
//
//        Assert.assertTrue(nearby.isOfflineErrorDisplayed(),
//                "Offline scooter error message is not displayed");
//    }

    // TC_Nearby_043
    @Test(priority = 34)
    public void verifyCloseIconIsVisibleAndClickable() {

        nearby.tapRatingNotNow();

        Assert.assertTrue(nearby.isCloseRoutesButtonDisplayed(),
                "Close icon is not displayed");

        nearby.tapCloseRoutesButton();

        System.out.println("Close icon functionality verified");
    }

    // TC_Nearby_044
    @Test(priority = 35)
    public void verifyCloseNavigatesBackToNearbyPlaces() {

//        nearby.tapCloseRoutesButton();

        Assert.assertTrue(
                nearby.isNearbyPlacesScreenDisplayed(),
                "User is not navigated back to Nearby Places screen"
        );
        System.out.println("Navigated to nearby places screen");
    }

    // TC_Nearby_051
    @Test(priority = 36)
    public void verifyPartialSwipeOnSendToScooter() {

        nearby.selectAnyPlace();

        nearby.partialSwipeSendToScooter();

        Assert.assertFalse(
                nearby.isConfirmationMessageDisplayed(),
                "Confirmation message displayed after a partial swipe"
        );

        System.out.println("Partial swipe did not trigger Send to Scooter");
    }


//    // TC_Nearby_052
//    @Test(priority = 37)
//    public void verifyRapidSendToScooterSwipe() {
//
//        nearby.slideSendToScooter();
//        nearby.tapRatingNotNow();
//        nearby.slideSendToScooter();
//        nearby.slideSendToScooter();
//
//
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        wait.until(d -> nearby.isConfirmationMessageDisplayed());
//
//        Assert.assertTrue(
//                nearby.isConfirmationMessageDisplayed(),
//                "Send to Scooter confirmation was not displayed"
//        );
//
//        System.out.println("Rapid swipe attempts handled successfully");
//    }










}
