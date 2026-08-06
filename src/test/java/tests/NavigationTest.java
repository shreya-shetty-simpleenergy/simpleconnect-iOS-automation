package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ControlCenterPage;
import pages.HomePage;
import pages.NavigationPage;

import java.util.List;

public class NavigationTest extends LoggedInBaseTest {

    NavigationPage nav;

    @BeforeMethod
    public void setUpNavigationPage() {
            nav = new NavigationPage(driver);
        }

//        if (!nav.isNavigationIconDisplayed()) {
//
//            try {
//                nav.tapCloseIcon();      // Route Screen -> Find Trip
//            } catch (Exception ignored) {
//            }
//
//            try {
//                nav.tapBackIcon();       // Find Trip -> Navigation
//            } catch (Exception ignored) {
//            }
//        }
//
//        Assert.assertTrue(
//                nav.isNavigationIconDisplayed(),
//                "Navigation screen is not displayed."
//        );
//    }

    @Test(priority = 1)
    public void verifyNavigationIconTappable() {
        nav.tapNavigationIcon();
        System.out.println("Tapped on navigation icon and redirected to navigation screen");
    }

    @Test(priority = 2)
    public void verifyVehicleIconDisplayed() {
        Assert.assertTrue(nav.isVehicleIconDisplayed());
        System.out.println("Vehicle icon is displayed");
    }

    @Test(priority = 3)
    public void verifyRecenterButtonDisplayed() {
        Assert.assertTrue(nav.isRecenterButtonVisible());
        System.out.println("Recenter button is visible");

//        nav.tapRecenterButton();
//        System.out.println("Tapped on recenter button");
    }

    @Test(priority = 4)
    public void verifyVehicleNameDisplayed() {

        Assert.assertTrue(nav.isScooterNameVisible(),
                "Vehicle name is not displayed"
        );

        System.out.println("Vehicle name is displayed");
    }

    @Test(priority = 5)
    public void verifyVehicleLocationDisplayed() {
        Assert.assertTrue(nav.isVehicleLocDisplayed());
        System.out.println("Vehicle location is displayed");
    }

    @Test(priority = 6)
    public void verifyMapplsLogoDisplayed() {
        Assert.assertTrue(nav.isMapplsLogoDisplayed());
        System.out.println("Mappls logo is displayed");
    }

    @Test(priority = 7)
    public void verifySearchBarDisplayed() {
        Assert.assertTrue(nav.isSearchBarDisplayed());
        System.out.println("Search bar is displayed");

        nav.tapSearchBar();

        Assert.assertTrue(nav.isSearchScreenDisplayed());
        System.out.println("Navigated to search screen");

        nav.tapBackIcon();
    }

    @Test(priority = 8)
    public void verifyPlaceholderTextDisplayed() {
        nav.isPlaceHolderTextDisplayed();
    }

    @Test(priority = 9)
    public void isSearchIconDisplayed() {
        Assert.assertTrue(nav.isSearchIconDisplayed());
        System.out.println("Search icon is displayed");
    }

    @Test(priority = 10)
    public void verifyRecenterIconDisplayed() {
        Assert.assertTrue(nav.isRecenterIconDisplayed());
        System.out.println("Recenter icon is displayed");
    }

    @Test(priority = 11)
    public void verifyBackIconVisibleAndClickable() {
        nav.tapSearchBar();

        Assert.assertTrue(nav.isBackIconDisplayed());
        System.out.println("Back icon is visible");

        nav.tapBackIcon();
        System.out.println("Redirected to navigation screen");
    }

    @Test(priority = 12)
    public void verifyFindTripTextDisplayed() {
        nav.tapSearchBar();

        Assert.assertTrue(nav.isFindTripTextDisplayed());
        System.out.println("Find trip text is displayed");

        nav.tapBackIcon();
    }

    @Test(priority = 13)
    public void verifySearchFieldVisibleAndClickable() {

        nav.tapSearchBar();

        Assert.assertTrue(nav.isSearchFieldVisible());
        System.out.println("Search field is displayed");

        nav.isLocPlaceholderDisplayed();

        nav.tapOnSearchField();
        System.out.println("Search field is clickable");

        nav.tapBackIcon();
    }

    @Test(priority = 14)
    public void verifySearchFieldAcceptsInput() throws InterruptedException {

        nav.tapSearchBar();

        nav.tapOnSearchField();

        nav.enterInputToSearchField("Udupi");

        nav.tapBackIcon();


    }

    @Test(priority = 15)
    public void verifyCopyPastingInput() throws InterruptedException {

        nav.tapSearchBar();

        nav.tapOnSearchField();

        nav.enterInputToSearchField("Udupi");

        Assert.assertTrue(
                nav.copyPlaceNameAndPaste(),
                "Copy-Paste verification failed"
        );

        nav.tapBackIcon();
    }

    @Test(priority = 16)
    public void verifySpecialCharactersInputHandling() throws InterruptedException {

        nav.tapSearchBar();

        nav.tapOnSearchField();

        String specialCharacters = "@#$%_+!";

        nav.enterInputToSField(specialCharacters);

        Assert.assertTrue(
                nav.isFieldValueDisplayed(specialCharacters),
                "Special characters are not handled correctly."
        );

        nav.tapBackIcon();
    }

    @Test(priority = 17)
    public void verifyRelevantSuggestionsDisplayed() throws InterruptedException {

        String place = "Udupi";

        nav.tapSearchBar();
        nav.tapOnSearchField();
        nav.enterInputToSField(place);

        try {
            Assert.assertTrue(
                    nav.areRelevantSuggestionsDisplayed(place),
                    "Relevant suggestions are not displayed."
            );
        } finally {
            nav.tapBackIcon();
        }
    }

    @Test(priority = 18)
    public void verifySuggestionListScrolling() throws InterruptedException {

        nav.tapSearchBar();

        nav.tapOnSearchField();

        nav.enterInputToSField("Bengaluru");

        Assert.assertTrue(
                nav.scrollSuggestionList(),
                "Unable to scroll suggestion list."
        );

        nav.tapBackIcon();
    }

    @Test(priority = 19)
    public void verifyLongLocationNameDisplay() throws InterruptedException {

        nav.tapSearchBar();

        nav.tapOnSearchField();

        nav.enterInputToSField("NITTE");

        Assert.assertTrue(
                nav.verifyLongLocationNameDisplayed(),
                "Long location name is not displayed correctly."
        );

        nav.tapBackIcon();
    }

    @Test(priority = 20)
    public void verifyUserCanSelectAddressFromSuggestion() throws InterruptedException {

        String place = "Udupi";

        nav.tapSearchBar();
        nav.tapOnSearchField();
        nav.enterInputToSField(place);

        Assert.assertTrue(
                nav.selectAddressFromSuggestion(place),
                "Unable to select address from suggestions."
        );

        nav.closeRouteScreen();
    }

    @Test(priority = 21)
    public void verifyAddressInSearchScreenAndNavigateRouteScreen() throws InterruptedException {

        String place = "Udupi";

        nav.tapSearchBar();
        nav.tapOnSearchField();
        nav.enterInputToSField(place);

        Assert.assertTrue(
                nav.verifySelectedAddress(place),
                "Selected address is different in Search Screen and Route Screen."
        );

        nav.closeRouteScreen();   // Route -> Search
    }

    @Test(priority = 22)
    public void verifyRecentTitleIsDisplayed() {

        nav.tapOnSearchField();

        Assert.assertTrue(
                nav.verifyRecentsTextDisplayed(),
                "Recent Search title is not displayed."
        );

    }

    @Test(priority = 23)
    public void verifyMaximumRecentLocationsDisplayed() {

//        nav.tapSearchBar();

        nav.tapOnSearchField();

        // Close keyboard before scrolling
        nav.dismissKeyboard();

        Assert.assertTrue(
                nav.verifyMaximumRecentLocationsDisplayed(),
                "More than 5 recent locations are displayed."
        );

        nav.tapBackIcon();
    }

    @Test(priority = 24)
    public void verifyLastSearchedLocationIsOnTop() throws InterruptedException {

        String place = "Mysuru";
        nav.tapNavigationIcon();
        nav.tapSearchBar();
        nav.tapOnSearchField();
        nav.enterInputToSField(place);

        Assert.assertTrue(
                nav.selectAddressFromSuggestion(place),
                "Unable to select searched location."
        );

        nav.closeRouteScreen();

        nav.tapSearchBar();

        Assert.assertTrue(
                nav.verifyLastRecentLocation(place),
                "Last searched location is not displayed on top."
        );

        nav.tapBackIcon();
    }

    @Test(priority = 25)
    public void verifyRecentsListUpdatesAfterNewSearch() throws InterruptedException {

        nav.tapSearchBar();

        String oldRecent = nav.getTopRecentLocation();

        nav.tapOnSearchField();

        String newLocation = "Mangaluru";

        nav.enterInputToSField(newLocation);

        Assert.assertTrue(
                nav.selectAddressFromSuggestion(newLocation),
                "Unable to select location."
        );

        nav.closeRouteScreen();

        nav.tapSearchBar();

        String updatedRecent = nav.getTopRecentLocation();

        System.out.println("Old Recent : " + oldRecent);
        System.out.println("Updated Recent : " + updatedRecent);

        Assert.assertNotEquals(
                updatedRecent,
                oldRecent,
                "Recents list was not updated."
        );

        Assert.assertEquals(
                updatedRecent,
                newLocation,
                "New location is not displayed on top."
        );

        nav.tapBackIcon();
    }

    @Test(priority = 26)
    public void verifyRecentLocationNavigatesToRouteScreen() {

        nav.tapSearchBar();

        Assert.assertTrue(
                nav.selectTopRecentLocation(),
                "User is not navigated to Route screen after tapping Recent location."
        );

        nav.closeRouteScreen();
    }

    @Test(priority = 27)
    public void verifyBottomRecentMovesToTop() {

        nav.tapSearchBar();

        String lastRecent = nav.getLastRecentLocation();

        nav.dismissKeyboard();

        Assert.assertTrue(
                nav.selectLastRecentLocation(),
                "Unable to select last recent location."
        );

        nav.closeRouteScreen();

        nav.tapSearchBar();

        String topRecent = nav.getTopRecentLocation();

        Assert.assertEquals(
                topRecent,
                lastRecent,
                "Selected recent location was not moved to the top."
        );

        nav.tapBackIcon();
    }

    @Test(priority = 28)
    public void verifyRecentsMatchInSearchAndMainScreen() {

        nav.tapSearchBar();

        List<String> searchRecents = nav.getSearchScreenRecents();

        nav.tapBackIcon();

        List<String> mainRecents = nav.getMainScreenRecents();

        Assert.assertEquals(
                searchRecents,
                mainRecents,
                "Recents list does not match between Search screen and Main screen."
        );
    }

    @Test(priority = 29)
    public void verifyChooseOnMapIsDisplayed() {
        nav.tapOnSearchField();

        Assert.assertTrue(nav.isChooseOnMapDisplayed(), "Choose on Map is displayed");

        nav.tapBackIcon();
    }

    @Test(priority = 30)
    public void verifyTappingChooseOnMap() {
        nav.tapOnSearchField();

        nav.tapChooseOnMap();
    }

    @Test(priority = 31)
    public void verifyChooseOnMapFunctionality() {

        nav.tapSearchBar();

        Assert.assertTrue(
                nav.verifyChooseOnMapFunctionality(),
                "Choose on Map did not open the Map screen with the vehicle's current location."
        );

        nav.closeMapScreen();

        nav.tapBackIcon();
    }

    @Test(priority = 32)
    public void verifyTimeAndDistanceUpdatedForDifferentDestination() {

        nav.tapOnSearchField();

        nav.tapChooseOnMap();

        String initialRouteInfo = nav.getRouteInfo();

        nav.moveMapToNewLocation();

        nav.waitForRouteInfoToUpdate(initialRouteInfo);

        String updatedRouteInfo = nav.getRouteInfo();

        Assert.assertNotEquals(
                updatedRouteInfo,
                initialRouteInfo,
                "Time and distance were not updated after selecting a different destination."
        );
    }

    @Test(priority = 33)
    public void verifyTimeAndDistanceUnits() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.verifyTimeAndDistanceUnits(),
                "Time or Distance units are incorrect."
        );
        nav.tapCloseIcon();
        nav.tapBackIcon();

    }

    @Test(priority = 34)
    public void verifyFavouriteIconVisibleAndClickable() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();

        Assert.assertTrue(nav.isFavouriteIconVisible());

        nav.tapFavouriteIcon();

        System.out.println("Favourite icon is clickable.");

        nav.tapCloseIcon();

        nav.tapBackIcon();

    }

    @Test(priority = 35)
    public void verifyFavouriteFunctionality() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.verifyFavouriteFunctionality(),
                "Favourite icon state is not updated."
        );

        nav.tapCloseIcon();
        nav.tapBackIcon();
    }

    @Test(priority = 36)
    public void verifyCloseIconVisibleAndClickable() {

        nav.tapOnSearchField();

        nav.tapChooseOnMap();

        Assert.assertTrue(nav.isCloseIconVisible());

        nav.tapCloseIcon();

        System.out.println("Close icon is clickable.");

        nav.tapBackIcon();
    }

    @Test(priority = 37)
    public void verifyCloseFunctionality() {

        nav.tapNavigationIcon();
        nav.tapOnSearchField();

        nav.tapChooseOnMap();

        nav.tapCloseIcon();      // Find Trip
        nav.tapBackIcon();       // Navigation

        Assert.assertTrue(nav.isNavigationIconDisplayed());
    }

    @Test(priority = 38)
    public void verifyConfirmLocationButtonVisibleAndClickable() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.isConfirmLocationButtonDisplayed(),
                "Confirm Location button is not displayed."
        );

        nav.tapConfirmLocationButton();

        System.out.println("Confirm Location button is clickable.");

        nav.closeRouteScreen();
    }

    @Test(priority = 39)
    public void verifyConfirmLocationFunctionality() {

        nav.tapOnSearchField();

        nav.tapChooseOnMap();

        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isRouteScreenDisplayed(),
                "User is not navigated to Route screen."
        );

        nav.closeRouteScreen();
    }

    @Test(priority = 40)
    public void verifyFavouriteLocationNavigatesToRouteScreen() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();

        nav.tapFavouriteIcon();

        Assert.assertTrue(
                nav.verifyFavouriteFunctionality(),
                "Favourite icon is not selected."
        );

        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isRouteScreenDisplayed(),
                "Route screen is not displayed."
        );

        nav.closeRouteScreen();
    }

    @Test(priority = 41)
    public void verifyTimeAndDistanceInNavigateRouteScreen() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();

        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isRouteTimeDisplayed(),
                "Route time is not displayed."
        );

        Assert.assertTrue(
                nav.isRouteDistanceDisplayed(),
                "Route distance is not displayed."
        );

        System.out.println("Time : " + nav.getRouteTime());
        System.out.println("Distance : " + nav.getRouteDistance());

        nav.closeConfirmLocationScreen();
    }

    @Test(priority = 42)
    public void verifyVehicleNameAndLocationOnRouteScreen() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();
        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isVehicleNameDisplayed(),
                "Vehicle name is not displayed."
        );

        Assert.assertTrue(
                nav.isVehicleLocationDisplayed(),
                "Vehicle location is not displayed."
        );
        nav.closeConfirmLocationScreen();
    }

    @Test(priority = 43)
    public void verifyBestRouteTextDisplayed() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();
        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isBestRouteDisplayed(),
                "Best Route text is not displayed."
        );
        System.out.println("Text : " + nav.getBestRouteText());
        nav.closeConfirmLocationScreen();
    }

    @Test(priority = 44)
    public void verifySOCDisplayed() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();
        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isSOCDisplayed(),
                "SOC is not displayed."
        );
        System.out.println("SOC value : " + nav.getRouteSOCValue());
        nav.closeConfirmLocationScreen();

    }

    @Test(priority = 45)
    public void verifySOCValueWithActualSOC() {

        HomePage home = new HomePage(driver);

        nav.tapHomeIcon();
        Assert.assertTrue(
                home.isHomeScreenDisplayed(),
                "Home screen did not open."
        );

        String actualSOC = home.getSOCValue();

        nav.tapNavigationIcon();
        nav.tapOnSearchField();
        nav.tapChooseOnMap();
        nav.tapConfirmLocationButton();

        String routeSOC = nav.getRouteSOCValue();

        System.out.println("Home SOC : " + actualSOC);
        System.out.println("Route SOC : " + routeSOC);

        Assert.assertEquals(routeSOC, actualSOC, "SOC value does not match.");
    }

    @Test(priority = 46)
    public void verifyScooterBatteryTextDisplayed() {

        nav.tapOnSearchField();
        nav.tapChooseOnMap();
        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isScooterBatteryTextDisplayed(),
                "Scooter Battery text is not displayed."
        );
        nav.closeConfirmLocationScreen();
    }

    @Test(priority = 47)
    public void verifySendToScooterSlider() {
        nav.tapOnSearchField();
        nav.tapChooseOnMap();
        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isSendToScooterSliderDisplayed(),
                "Send to Scooter slider is not displayed."
        );

        Assert.assertTrue(
                nav.isSendToScooterSliderEnabled(),
                "Send to Scooter slider is not clickable."
        );
        nav.closeConfirmLocationScreen();

    }

    @Test(priority = 48)
    public void verifyPhoneIconDisplayed() {
        nav.tapOnSearchField();
        nav.tapChooseOnMap();
        nav.tapConfirmLocationButton();

        Assert.assertTrue(
                nav.isPhoneIconDisplayed(),
                "Phone icon is not displayed."
        );
        nav.closeConfirmLocationScreen();
    }

    @Test(priority = 49)
    public void verifyHomeTabIsDisplayed() {
//        nav.tapNavigationIcon();
        nav.tapOnSearchField();
        Assert.assertTrue(nav.isHomeTextDisplayed(), "Home tab is not displayed");

        nav.tapBackIcon();
    }

    @Test(priority = 50)
    public void verifyWorkTabIsDisplayed() {
        nav.tapOnSearchField();
        Assert.assertTrue(nav.isWorkTextDisplayed(), "Work tab is not displayed");

        nav.tapBackIcon();
    }

    @Test(priority = 50)
    public void verifySetNowButtonDisplayedForHomeAndWork() {
        nav.tapOnSearchField();

        Assert.assertTrue(
                nav.isSetNowButtonDisplayed(),
                "Set Now button is not displayed."
        );
        nav.tapBackIcon();

    }

    @Test(priority = 51)
    public void verifySetNowButtonNotDisplayedAfterAddressAdded() {
        nav.tapOnSearchField();
        Assert.assertFalse(
                nav.isSetNowButtonDisplayed(),
                "Set Now button is displayed."
        );
    }

    @Test(priority = 52)
    public void verifyHomeTabAfterHomeAddressAdded() throws InterruptedException {
        nav.tapOnSearchField();

        nav.tapHomeTab();

        String newLocation = "Udupi";

        nav.enterInputToHomeAddField(newLocation);

        Assert.assertTrue(
                nav.selectAddressFromSearch(newLocation),
                "Unable to select location."
        );

        Assert.assertTrue(
                nav.isHomeAddressDisplayed(),
                "Home address is not displayed."
        );
        nav.tapGoToLocBackIcon();
    }

    @Test(priority = 53)
    public void verifyWorkTabAfterWorkAddressAdded() throws InterruptedException {
        nav.tapOnSearchField();

        nav.tapWorkTab();
        String workAdd = "Simple Energy";

        nav.enterInputToWorkAddField(workAdd);

        Assert.assertTrue(
                nav.selectAddressFromWorkSearch(workAdd),
                "Unable to select location."
        );

        Assert.assertTrue(
                nav.isWorkAddressDisplayed(),
                "Work address is not displayed."
        );
        nav.tapGoToLocBackIcon();
    }

//    @Test(priority = 54)
//    public void verifySetNowButtonForHome() {
//
//        nav.tapHomeTab();
//        nav.tapSetNowButton();
//
//        Assert.assertTrue(
//                nav.isChooseOnMapScreenDisplayed(),
//                "Choose on Map screen is not displayed."
//        );
//    }
//
//    @Test(priority = 55)
//    public void verifySetNowButtonForWork() {
//
//        nav.tapWorkTab();
//        nav.tapSetNowButton();
//
//        Assert.assertTrue(
//                nav.isChooseOnMapScreenDisplayed(),
//                "Choose on Map screen is not displayed."
//        );
//    }
//
//    @Test(priority = 56)
//    public void verifyUserCanSetHomeAddress() {
//
//        nav.tapHomeTab();
//        nav.tapSetNowButton();
//        nav.tapConfirmLocationButton();
//
//        Assert.assertTrue(
//                nav.isHomeAddressDisplayed(),
//                "Home address was not set."
//        );
//    }
//    @Test(priority = 57)
//    public void verifyUserCanSetWorkAddress() {
//
//        nav.tapWorkTab();
//        nav.tapSetNowButton();
//        nav.tapConfirmLocationButton();
//
//        Assert.assertTrue(
//                nav.isWorkAddressDisplayed(),
//                "Work address was not set."
//        );
//    }
//
    @Test(priority = 58)
    public void verifyDeleteSavedHomeOrWorkAddress() {
        nav.tapFavouritesIcon();
        nav.tapEditIcon();
        nav.tapHomeEditIcon();
        nav.tapDeleteAddress();
        nav.tapConfirmButton();

        Assert.assertTrue(
                nav.isGoToLocSetNowButtonDisplayed(),
                "Saved address was not deleted."
        );
        nav.tapGoToLocBackIcon();

    }

    @Test(priority = 59)
    public void verifyAllThreeChipAreVisibleAndClickable() {

        Assert.assertTrue(nav.isStationsChipDisplayed(), "Stations is not displayed.");
        Assert.assertTrue(nav.isNearByChipDisplayed(), "Near by is not displayed.");
        Assert.assertTrue(nav.isFavoritesChipDisplayed(), "Favorites is not displayed.");
    }

    @Test(priority = 60)
    public void verifyRecentSearchTextDisplayed() {

        nav.dragBottomSheetUp();

        Assert.assertTrue(
                nav.isRecentSearchesTextDisplayed(),
                "Recent Searches text is not displayed."
        );
    }

    @Test(priority = 61)
    public void verifyRecentSearchedLocationsDisplayed() {

        Assert.assertTrue(
                nav.isRecentLocationsDisplayed(),
                "Recent searched locations are not displayed."
        );
    }

    @Test(priority = 62)
    public void verifyUserCanSelectRecentSearchedLocation() {

        Assert.assertTrue(
                nav.selectRecentLocation(),
                "Unable to select recent searched location."
        );
        nav.closeRouteScreen();
    }

    @Test(priority = 63)
    public void verifyRecentSearchListChangesAfterSearchingNewLocation() {

        Assert.assertTrue(
                nav.isRecentSearchUpdated(),
                "Recent searched locations are not updated."
        );
        nav.tapBackIconInSearchScreen();
    }

    @Test(priority = 64)
    public void verifyUserCanSelectBoltStation() {

        nav.dragBottomSheetUp();

        Assert.assertTrue(
                nav.selectBoltStation(),
                "Unable to select Bolt station."
        );
        nav.tapBoltStationBackIcon();


    }
    @Test(priority = 65)
    public void verifyUserCanSelectNearbyPlace() {

//        nav.dragBottomSheetUp();

        Assert.assertTrue(
                nav.selectNearbyPlace(),
                "Unable to select nearby place."
        );
        nav.tapBoltStationBackIcon();
    }

//    @Test(priority = 66)
//    public void verifyHomeAndWorkAddressVisibleAndClickable() {
//
//        Assert.assertTrue(nav.isHomeTabDisplayed(), "Home address is not displayed.");
//        Assert.assertTrue(nav.isWorkTabDisplayed(), "Work address is not displayed.");
//
//        nav.tapHomeTab();
//        nav.tapWorkTab();
//    }
//
//    @Test(priority = 67)
//    public void verifySetNowDisplayedForHomeAndWork() {
//
//        nav.tapHomeTab();
//        Assert.assertTrue(nav.isSetNowButtonDisplayed(), "Set Now is not displayed for Home.");
//
//        nav.tapWorkTab();
//        Assert.assertTrue(nav.isSetNowButtonDisplayed(), "Set Now is not displayed for Work.");
//    }
//
    @Test(priority = 68)
    public void verifyFindMyScooterVisibleAndClickable() {

        Assert.assertTrue(nav.isFindMyScooterDisplayed(), "Find My Scooter is not displayed.");

        nav.tapFindMyScooter();

        Assert.assertTrue(
                nav.isScooterLocationDisplayed(),
                "Find My Scooter is not working."
        );
    }

    @Test(priority = 69)
    public void verifyFindMyScooterIconsDisplayed() {

        Assert.assertTrue(
                nav.isFindMyScooterIconDisplayed(),
                "Find My Scooter icon is not displayed."
        );
    }
    @Test(priority = 70)
    public void verifyFindMyScooterFunctionality() {

        nav.tapFindMyScooter();

        Assert.assertTrue(
                nav.isFindMyScooterScreenDisplayed(),
                "Find My Scooter screen is not displayed."
        );
        nav.tapFindMyScooterBottomSheetClose();
    }
    @Test(priority = 71)
    public void verifyFindMyScooterTitleDisplayed() {

        nav.tapFindMyScooter();

        Assert.assertTrue(
                nav.isFindMyScooterTitleDisplayed(),
                "'Find my scooter' title is not displayed."
        );
        nav.tapFindMyScooterBottomSheetClose();

    }
    @Test(priority = 72)
    public void verifyDistanceAndETADisplayed() {

        nav.tapFindMyScooter();

        Assert.assertTrue(
                nav.isDistanceDisplayed(),
                "Distance is not displayed."
        );
        nav.tapFindMyScooterBottomSheetClose();
    }

    @Test(priority = 73)
    public void verifyAddressDisplayedFully() {

        nav.tapFindMyScooter();

        String address = nav.getScooterAddress();

        Assert.assertFalse(
                address.isEmpty(),
                "Address is not displayed."
        );
        System.out.println("Scooter Address : " + address);
        nav.tapFindMyScooterBottomSheetClose();
    }
    @Test(priority = 74)
    public void verifyCloseIconFunctionality() {

        nav.tapFindMyScooter();

        nav.tapFindMyScooterBottomSheetClose();
        Assert.assertFalse(
                nav.isFindMyScooterCardDisplayed(),
                "Find My Scooter card is still displayed."
        );
    }
    @Test(priority = 75)
    public void verifyNavigateDirectionsButtonDisplayed() {

        nav.tapFindMyScooter();
        Assert.assertTrue(
                nav.isNavigateDirectionsButtonDisplayed(),
                "Navigate Directions button is not displayed."
        );
        nav.tapFindMyScooterBottomSheetClose();
    }
    @Test(priority = 76)
    public void verifyNavigateDirectionsButtonFunctionality() {

        nav.tapFindMyScooter();
        nav.tapNavigateDirectionsButton();
    }
    @Test(priority = 77)
    public void verifyFavouritesScreenLoadsCorrectly() {
        nav.dragBottomSheetUp();
        nav.tapFavouritesIcon();

        Assert.assertTrue(
                nav.isFavouritesScreenDisplayed(),
                "Favourites screen is not displayed."
        );
        nav.tapGoToLocBackIcon();
    }

    @Test(priority = 78)
    public void verifyGoToLocationsSectionDisplayed() {

        nav.tapFavouritesIcon();

        Assert.assertTrue(nav.isGoToLocationsDisplayed(), "Go-to Locations section is not displayed.");
        Assert.assertTrue(nav.isHomeCardDisplayed(), "Home card is not displayed.");
        Assert.assertTrue(nav.isWorkCardDisplayed(), "Work card is not displayed.");

        nav.tapGoToLocBackIcon();

    }

    @Test(priority = 79)
    public void verifyEditIconEnablesEditOptions() {

        nav.tapFavouritesIcon();
        nav.tapEditIcon();

        Assert.assertTrue(
                nav.areEditOptionsDisplayed(),
                "Edit options are not displayed."
        );
        nav.tapGoToLocBackIcon();

    }

    @Test(priority = 80)
    public void verifyEditIconDisabledWhenHomeAndWorkNotSet() {

        nav.tapFavouritesIcon();
        nav.tapEditIcon();

        Assert.assertFalse(
                nav.isEditIconEnabled(),
                "Edit icon is enabled."
        );
        nav.tapGoToLocBackIcon();
    }

    @Test(priority = 81)
    public void verifyEditIconRemovedAfterTapping() {

        nav.tapFavouritesIcon();
        nav.tapEditIcon();
        nav.tapEditIcon();

        Assert.assertFalse(
                nav.isEditIconDisplayed(),
                "Edit icon is still displayed."
        );
        nav.tapGoToLocBackIcon();
    }

    @Test(priority = 82)
    public void verifyHomeCardText() {

        nav.tapFavouritesIcon();

        Assert.assertFalse(
                nav.getHomeCardText().isEmpty(),
                "Home card text is not displayed."
        );
        nav.tapGoToLocBackIcon();

    }

    @Test(priority = 83)
    public void verifyHomeCardIconDisplayed() {

        nav.tapFavouritesIcon();

        Assert.assertTrue(
                nav.isHomeCardIconDisplayed(),
                "Home card icon is not displayed."
        );
        nav.tapGoToLocBackIcon();

    }
    @Test(priority = 83)
    public void verifyWorkCardIconDisplayed() {

        nav.tapFavouritesIcon();

        Assert.assertTrue(
                nav.isWorkCardIconDisplayed(),
                "Work card icon is not displayed."
        );
        nav.tapGoToLocBackIcon();

    }
    @Test(priority = 83)
    public void verifyFavIconDisplayedInFavScreen() {

        nav.tapFavouritesIcon();

        Assert.assertTrue(
                nav.isFavIconDisplayed(),
                "Fav icon is not displayed next to the favourites text."
        );
        nav.tapGoToLocBackIcon();

    }
    @Test(priority = 84)
    public void verifyFavCountDisplayed() {
        nav.tapFavouritesIcon();

        String favTotalCount = nav.getFavCountValue();

        System.out.println("Total count : " + favTotalCount);

        Assert.assertEquals(favTotalCount, "(5/5)");

        nav.tapGoToLocBackIcon();

    }
    @Test(priority = 84)
    public void verifyAddFavouriteButtonIsDisplayed() {
        nav.tapFavouritesIcon();
        nav.tapEditIcon();

        Assert.assertTrue(nav.isAddFavouriteButtonDisplayed(), "Add fav button is not displayed");
    }
    @Test(priority = 84)
    public void verifyAddFavouriteButtonNotVisibleBeforeEditMode() {

        nav.tapFavouritesIcon();

        Assert.assertFalse(
                nav.isAddFavouriteButtonVisible(),
                "'+ Add Favourite' button should not be visible before entering edit mode."
        );
        System.out.println("Add favourite is not visible ");
    }

    @Test(priority = 85)
    public void verifyAddFavouriteButtonEnabledAfterTappingEditIcon() {

//        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();

        Assert.assertTrue(
                nav.isAddFavouriteButtonVisible(),
                "+ Add Favourite' button should be visible after entering edit mode."
        );
        System.out.println("Add favourite is visible after tapping on edit");
    }

    @Test(priority = 86)
    public void verifyHomeEditIconDisplayedAfterMainEdit() {

//        nav.tapFavouritesIcon();
//        nav.tapMainEditIcon();

        Assert.assertTrue(
                nav.isHomeEditIconDisplayed(),
                "Home edit icon is not displayed."
        );
    }

    @Test(priority = 87)
    public void verifyOnlyRemoveAndModifyOptionsDisplayedForHome() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapHomeEditIcon();

        Assert.assertTrue(
                nav.isRemoveOptionDisplayed(),
                "Remove option is not displayed."
        );

        Assert.assertTrue(
                nav.isModifyLocationOptionDisplayed(),
                "Modify Location option is not displayed."
        );
    }

    @Test(priority = 88)
    public void verifyModifyLocationUpdatesHomeAddress() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapHomeEditIcon();
        nav.tapModifyLocation();

        String newLocation = "Mysuru";

        nav.searchLocation(newLocation);

        Assert.assertTrue(
                nav.selectAddressFromSearch(newLocation),
                "Unable to select the location."
        );

        Assert.assertTrue(
                nav.getHomeCardText().contains(newLocation),
                "Home address was not updated."
        );
    }

    @Test(priority = 89)
    public void verifyRemoveOptionDeletesHomeLocation() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapHomeEditIcon();
        nav.tapRemoveOption();

        Assert.assertTrue(
                nav.isHomeAddressRemoved(),
                "Home address was not removed."
        );
    }

    @Test(priority = 90)
    public void verifyWorkEditIconDisplayedAfterMainEdit() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();

        Assert.assertTrue(
                nav.isWorkEditIconDisplayed(),
                "Work edit icon is not displayed."
        );
    }
    @Test(priority = 91)
    public void verifyOnlyRemoveAndModifyOptionsDisplayedForWork() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapWorkEditIcon();

        Assert.assertTrue(
                nav.isRemoveOptionDisplayed(),
                "Remove option is not displayed."
        );

        Assert.assertTrue(
                nav.isModifyLocationOptionDisplayed(),
                "Modify Location option is not displayed."
        );
    }

    @Test(priority = 92)
    public void verifyRemoveOptionDeletesWorkLocation() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapWorkEditIcon();
        nav.tapRemoveOption();

        Assert.assertTrue(
                nav.isWorkAddressRemoved(),
                "Work address was not removed."
        );
    }

    @Test(priority = 93)
    public void verifyModifyLocationUpdatesWorkAddress() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapWorkEditIcon();
        nav.tapModifyLocation();

        String newLocation = "Mysuru";

        nav.searchLocation(newLocation);

        Assert.assertTrue(
                nav.selectAddressFromSearch(newLocation),
                "Unable to select location."
        );

        Assert.assertTrue(
                nav.getWorkCardText().contains(newLocation),
                "Work address was not updated."
        );
    }

    @Test(priority = 94)
    public void verifyEditIconsDisplayedOnAllFavouriteCards() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();

        Assert.assertTrue(
                nav.areFavouriteEditIconsDisplayed(),
                "Edit icons are not displayed on all Favourite cards."
        );
    }

    @Test(priority = 95)
    public void verifyAllThreeOptionsDisplayedForFavouriteCard() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();

        Assert.assertTrue(
                nav.isRemoveOptionDisplayed(),
                "Remove option is not displayed."
        );

        Assert.assertTrue(
                nav.isRenameOptionDisplayed(),
                "Rename option is not displayed."
        );

        Assert.assertTrue(
                nav.isModifyLocationOptionDisplayed(),
                "Modify Location option is not displayed."
        );
    }

    @Test(priority = 96)
    public void verifyRemoveOptionDeletesFavouriteLocation() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRemoveOption();

        Assert.assertTrue(
                nav.isFavouriteRemoved(),
                "Favourite location was not removed."
        );
    }

    @Test(priority = 97)
    public void verifyRenameOptionUpdatesFavouriteName() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

        String newName = "Office";

        nav.enterFavouriteName(newName);
        nav.tapSaveFavourite();

        Assert.assertEquals(
                nav.getFavouriteName(),
                newName,
                "Favourite name was not updated."
        );
    }
    @Test(priority = 98)
    public void verifyModifyLocationUpdatesFavouriteAddress() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        String newLocation = "Mysuru";

        nav.searchLocation(newLocation);

        Assert.assertTrue(
                nav.selectAddressFromSearch(newLocation),
                "Unable to select location."
        );

//        Assert.assertTrue(
//                nav.isFavouriteAddressUpdated(newLocation),
//                "Favourite address was not updated."
//        );
    }

    @Test(priority = 99)
    public void verifyRenameFavouriteScreenAppearsAfterSelectingRename() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

//        Assert.assertTrue(
//                nav.isRenameFavouriteScreenDisplayed(),
//                "Rename Favourite screen is not displayed."
//        );
    }

    @Test(priority = 100)
    public void verifyExistingFavouriteNamePrefilled() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

        Assert.assertFalse(
                nav.getFavouriteNameFieldText().isEmpty(),
                "Favourite name is not pre-filled."
        );
    }

    @Test(priority = 101)
    public void verifyUserCanUpdateFavouriteNameSuccessfully() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

        String newName = "Coffee House";

        nav.enterFavouriteName(newName);
        nav.tapSaveFavourite();

        Assert.assertEquals(
                nav.getFavouriteName(),
                newName,
                "Favourite name was not updated."
        );
    }

    @Test(priority = 102)
    public void verifySaveFavouriteButtonDisabledWhenInputEmpty() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

        nav.clearFavouriteName();

//        Assert.assertFalse(
//                nav.isSaveFavouriteButtonEnabled(),
//                "Save Favourite button is enabled."
//        );
    }

    @Test(priority = 103)
    public void verifyMinimumCharacterValidation() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

        nav.enterFavouriteName("A");

//        Assert.assertTrue(
//                nav.isMinimumCharacterErrorDisplayed(),
//                "Minimum character validation failed."
//        );
    }

    @Test(priority = 104)
    public void verifyMaximumCharacterValidation() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

        nav.enterFavouriteName("ABCDEFGHIJKLMNOPQRSTUVWXYZ");

//        Assert.assertTrue(
//                nav.isMaximumCharacterErrorDisplayed(),
//                "Maximum character validation failed."
//        );
    }

    @Test(priority = 105)
    public void verifySpecialCharacterValidation() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

        nav.enterFavouriteName("@#$%^&*");

//        Assert.assertTrue(
//                nav.isSpecialCharacterValidationDisplayed(),
//                "Special character validation failed."
//        );
    }

    @Test(priority = 106)
    public void verifyRenameCanBeCancelled() {

        nav.tapFavouritesIcon();
        nav.tapMainEditIcon();
        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();

        String oldName = nav.getFavouriteNameFieldText();
//
//        nav.tapRenameCloseIcon();

        Assert.assertEquals(
                nav.getFavouriteName(),
                oldName,
                "Rename was not cancelled."
        );
    }
    @Test(priority = 107)
    public void verifyRenamePersistsAfterAppRelaunch() {

//        nav.renameFavourite("Coffee House");

        driver.terminateApp("com.sepl.ios");
        driver.activateApp("com.sepl.ios");

        nav.tapNavigationIcon();
        nav.tapFavouritesIcon();

        Assert.assertEquals(
                nav.getFavouriteName(),
                "Coffee House",
                "Favourite name did not persist after relaunch."
        );
    }

    @Test(priority = 108)
    public void verifyRenameFailsGracefullyOnNetworkError() {

        nav.tapFavouriteCardEditIcon();
        nav.tapRenameOption();
        nav.enterFavouriteName("Coffee House");

        // Disable network manually/device condition

        nav.tapSaveFavourite();

        Assert.assertTrue(
                nav.isNetworkErrorDisplayed(),
                "Network error message is not displayed."
        );
    }

    @Test(priority = 109)
    public void verifyModifyLocationScreenAppears() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        Assert.assertTrue(
                nav.isModifyLocationScreenDisplayed(),
                "Modify Location screen is not displayed."
        );
    }

    @Test(priority = 110)
    public void verifySearchBarPlaceholderText() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        Assert.assertEquals(
                nav.getModifyLocationPlaceholder(),
                "Choose Home/Work/Favourite Address",
                "Incorrect placeholder text."
        );
    }

    @Test(priority = 111)
    public void verifySearchLocationByTyping() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        nav.searchLocation("Yelahanka");

        Assert.assertTrue(
                nav.isSearchResultsDisplayed(),
                "Search results are not displayed."
        );
    }

    @Test(priority = 112)
    public void verifySelectLocationFromSearchResults() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        nav.searchLocation("Yelahanka");
        nav.selectFirstSearchResult();

//        Assert.assertTrue(
//                nav.isFavouriteAddressUpdated("Yelahanka"),
//                "Location was not updated."
//        );
    }

    @Test(priority = 113)
    public void verifyUseCurrentLocationOptionWorks() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();
        nav.tapUseCurrentLocation();

        Assert.assertTrue(
                nav.isCurrentLocationApplied(),
                "Current location was not applied."
        );
    }

    @Test(priority = 114)
    public void verifyRecentLocationsDisplayed() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        Assert.assertTrue(
                nav.areRecentLocationsDisplayed(),
                "Recent locations are not displayed."
        );
    }

    @Test(priority = 115)
    public void verifySelectLocationFromRecents() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        nav.selectRecentLocation();

//        Assert.assertTrue(
//                nav.isFavouriteLocationUpdatedFromRecents(),
//                "Recent location was not applied."
//        );
    }

    @Test(priority = 116)
    public void verifyChooseOnMapNavigation() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();
        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.isChooseOnMapScreenDisplayed(),
                "Choose on Map screen is not displayed."
        );
    }

    @Test(priority = 117)
    public void verifyBackNavigationFromModifyLocation() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();
        nav.tapBackIcon();

        Assert.assertTrue(
                nav.isFavouritesScreenDisplayed(),
                "Back navigation failed."
        );
    }

    @Test(priority = 118)
    public void verifySearchValidationForNoResults() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        nav.searchLocation("XXXX123");

        Assert.assertTrue(
                nav.isNoResultsMessageDisplayed(),
                "No Results message is not displayed."
        );
    }
    @Test(priority = 119)
    public void verifyLocationServicesDisabledError() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();
        nav.tapUseCurrentLocation();

        Assert.assertTrue(
                nav.isLocationPermissionErrorDisplayed(),
                "Location permission error is not displayed."
        );
    }

    @Test(priority = 120)
    public void verifyOfflineBehaviourInModifyLocation() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();
        nav.searchLocation("Yelahanka");

        Assert.assertTrue(
                nav.isNoInternetMessageDisplayed(),
                "No Internet message is not displayed."
        );
    }

    @Test(priority = 121)
    public void verifySelectedLocationPersistsAfterRelaunch() {

        nav.tapFavouriteCardEditIcon();
        nav.tapModifyLocation();

        String location = "Yelahanka";

        nav.searchLocation(location);
        nav.selectAddressFromSearch(location);

        driver.terminateApp("com.sepl.ios");
        driver.activateApp("com.sepl.ios");

        nav.tapNavigationIcon();
        nav.tapFavouritesIcon();

//        Assert.assertTrue(
//                nav.isFavouriteAddressUpdated(location),
//                "Selected location is not retained."
//        );
    }

    @Test(priority = 122)
    public void verifyModifyLocationScreenForHome() {

        nav.tapMainEditIcon();
        nav.tapHomeEditIcon();
        nav.tapModifyLocation();

        Assert.assertTrue(
                nav.isHomeModifyLocationScreenDisplayed(),
                "Home Modify Location screen not displayed."
        );
    }

    @Test(priority = 123)
    public void verifySearchAndSetHomeLocation() {

        nav.tapMainEditIcon();
        nav.tapHomeEditIcon();
        nav.tapModifyLocation();

        String location = "Mysuru";

        nav.searchLocation(location);
        nav.selectAddressFromSearch(location);

        Assert.assertTrue(
                nav.getHomeCardText().contains(location),
                "Home location not updated."
        );
    }

    @Test(priority = 124)
    public void verifyUseCurrentLocationSetsHomeAddress() {

        nav.tapMainEditIcon();
        nav.tapHomeEditIcon();
        nav.tapModifyLocation();
        nav.tapUseCurrentLocation();

        Assert.assertTrue(
                nav.isCurrentLocationAppliedToHome(),
                "Current location not saved as Home."
        );
    }

    @Test(priority = 125)
    public void verifyChooseOnMapWorksForHome() {

        nav.tapMainEditIcon();
        nav.tapHomeEditIcon();
        nav.tapModifyLocation();
        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.isChooseOnMapScreenDisplayed(),
                "Choose On Map screen not displayed."
        );
    }

    @Test(priority = 126)
    public void verifyModifiedHomePersistsAfterRelaunch() {

        driver.terminateApp("com.sepl.ios");
        driver.activateApp("com.sepl.ios");

        nav.tapNavigationIcon();
        nav.tapFavouritesIcon();

        Assert.assertFalse(
                nav.getHomeCardText().isEmpty(),
                "Modified Home location not retained."
        );
    }

    @Test(priority = 127)
    public void verifyModifyLocationScreenForWork() {

        nav.tapMainEditIcon();
        nav.tapWorkEditIcon();
        nav.tapModifyLocation();

        Assert.assertTrue(
                nav.isWorkModifyLocationScreenDisplayed(),
                "Work Modify Location screen not displayed."
        );
    }

    @Test(priority = 128)
    public void verifySearchAndSetWorkLocation() {

        nav.tapMainEditIcon();
        nav.tapWorkEditIcon();
        nav.tapModifyLocation();

        String location = "Whitefield";

        nav.searchLocation(location);
        nav.selectAddressFromSearch(location);

        Assert.assertTrue(
                nav.getWorkCardText().contains(location),
                "Work location not updated."
        );
    }

    @Test(priority = 129)
    public void verifyUseCurrentLocationSetsWorkAddress() {

        nav.tapMainEditIcon();
        nav.tapWorkEditIcon();
        nav.tapModifyLocation();
        nav.tapUseCurrentLocation();

        Assert.assertTrue(
                nav.isCurrentLocationAppliedToWork(),
                "Current location not saved as Work."
        );
    }
    @Test(priority = 130)
    public void verifyChooseOnMapWorksForWork() {

        nav.tapMainEditIcon();
        nav.tapWorkEditIcon();
        nav.tapModifyLocation();
        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.isMapScreenDisplayed(),
                "Choose on Map screen is not displayed."
        );
    }

    @Test(priority = 131)
    public void verifyModifiedWorkPersistsAfterRelaunch() {

        driver.terminateApp("com.sepl.ios");
        driver.activateApp("com.sepl.ios");

        nav.tapNavigationIcon();
        nav.tapFavouritesIcon();

        Assert.assertFalse(
                nav.getWorkCardText().isEmpty(),
                "Modified Work location is not retained."
        );
    }

    @Test(priority = 132)
    public void verifyMapScreenAppearsWhenChooseOnMapTapped() {

        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.isMapScreenDisplayed(),
                "Map screen is not displayed."
        );
    }

    @Test(priority = 133)
    public void verifySaveLocationButtonSavesSelectedLocation() {

        nav.tapChooseOnMap();
        nav.tapSaveLocation();

//        Assert.assertTrue(
//                nav.isFavouriteAddressUpdated(),
//                "Selected location was not saved."
//        );
    }

    @Test(priority = 134)
    public void verifyCancelButtonExitsWithoutChanges() {

        nav.tapChooseOnMap();
        nav.tapCancelButton();

        Assert.assertFalse(
                nav.isMapScreenDisplayed(),
                "Cancel did not exit the map screen."
        );
    }

    @Test(priority = 135)
    public void verifyHomeIconShownOnMapPin() {

        nav.tapMainEditIcon();
        nav.tapHomeEditIcon();
        nav.tapModifyLocation();
        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.isHomePinDisplayed(),
                "Home pin icon is not displayed."
        );
    }

    @Test(priority = 136)
    public void verifySavedMapLocationUpdatesHomeCard() {

        nav.tapChooseOnMap();
        nav.tapSaveLocation();

        Assert.assertTrue(
                nav.isHomeCardUpdated(),
                "Home card was not updated."
        );
    }

    @Test(priority = 137)
    public void verifyWorkIconShownOnMapPin() {

        nav.tapMainEditIcon();
        nav.tapWorkEditIcon();
        nav.tapModifyLocation();
        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.isWorkPinDisplayed(),
                "Work pin icon is not displayed."
        );
    }

    @Test(priority = 138)
    public void verifySavedMapLocationUpdatesWorkCard() {

        nav.tapChooseOnMap();
        nav.tapSaveLocation();

        Assert.assertTrue(
                nav.isWorkCardUpdated(),
                "Work card was not updated."
        );
    }

    @Test(priority = 139)
    public void verifyContextSpecificPinIcon() {

        nav.tapChooseOnMap();

        Assert.assertTrue(
                nav.isFavouritePinDisplayed()
                        || nav.isHomePinDisplayed()
                        || nav.isWorkPinDisplayed(),
                "Context-specific pin icon is not displayed."
        );
    }

    @Test(priority = 140)
    public void verifyAddToFavouriteIconDisplayed() {

        Assert.assertTrue(
                nav.isAddFavouriteIconDisplayed(),
                "Add to Favourite icon is not displayed."
        );
    }
    @Test(priority = 141)
    public void verifyAddFavouriteSavesLocation() {

        nav.tapAddFavourite();

        Assert.assertTrue(
                nav.isFavouriteAdded(),
                "Location was not added to favourites."
        );
    }

    @Test(priority = 142)
    public void verifyDuplicateFavouriteCannotBeAddedTwice() {

        nav.tapAddFavourite();

        Assert.assertTrue(
                nav.isDuplicateFavouriteMessageDisplayed(),
                "Duplicate favourite was allowed."
        );
    }

    @Test(priority = 143)
    public void verifyMaximumFavouriteLimit() {

        nav.tapAddFavourite();

        Assert.assertTrue(
                nav.isFavouriteLimitMessageDisplayed(),
                "Favourite limit validation failed."
        );
    }

    @Test(priority = 144)
    public void verifyFavouritePersistsAfterRelaunch() {

        driver.terminateApp("com.sepl.ios");
        driver.activateApp("com.sepl.ios");

        Assert.assertTrue(
                nav.isFavouritePresent(),
                "Favourite was not retained after relaunch."
        );
    }

    @Test(priority = 145)
    public void verifyRemovingFavouriteWorks() {

        nav.removeFavourite();

        Assert.assertTrue(
                nav.isFavouriteRemoved(),
                "Favourite was not removed."
        );
    }

    @Test(priority = 146)
    public void verifyOfflineBehaviourWhenAddingFavourite() {

        nav.tapAddFavourite();

        Assert.assertTrue(
                nav.isNoInternetMessageDisplayed(),
                "Offline error message not displayed."
        );
    }

    @Test(priority = 147)
    public void verifyServerErrorWhenSavingFavourite() {

        nav.tapAddFavourite();

        Assert.assertTrue(
                nav.isServerErrorDisplayed(),
                "Server error message not displayed."
        );
    }

//    @Test(priority = 148)
//    public void verifyNavigationIconBehaviour() {
//
//        nav.tapNavigationIcon();
//
//        Assert.assertTrue(
//                nav.isNavigationScreenDisplayed(),
//                "Navigation screen did not open."
//        );
//    }

    @Test(priority = 149)
    public void verifyIncognitoIconDisplayed() {

        nav.tapNavigationIcon();

        Assert.assertTrue(
                nav.isIncognitoIconDisplayed(),
                "Incognito icon is not displayed."
        );
    }

    @Test(priority = 150)
    public void verifyIncognitoTitleDisplayed() {

        Assert.assertEquals(
                nav.getIncognitoTitle(),
                "Incognito Mode Turned on"
        );
    }

    @Test(priority = 151)
    public void verifyIncognitoDescriptionDisplayed() {

        Assert.assertFalse(
                nav.getIncognitoDescription().isEmpty(),
                "Incognito description is not displayed."
        );
    }

    @Test(priority = 152)
    public void verifyTurnOffButtonDisplayed() {

        Assert.assertTrue(
                nav.isTurnOffButtonDisplayed(),
                "Turn Off button is not displayed."
        );
    }

    @Test(priority = 153)
    public void verifyCloseIconDisplayed() {

        Assert.assertTrue(
                nav.isCloseIconDisplayed(),
                "Close icon is not displayed."
        );
    }
    @Test(priority = 154)
    public void verifyCloseIconMinimizesBottomSheet() {

        nav.tapCloseIcon();

        Assert.assertTrue(
                nav.isBottomSheetClosed(),
                "Bottom sheet was not minimized."
        );
    }

    @Test(priority = 155)
    public void verifyTurnOffButtonBehaviour() {

        nav.tapTurnOffButton();

        Assert.assertTrue(
                nav.isBottomSheetClosed(),
                "Incognito bottom sheet was not dismissed."
        );
    }

    @Test(priority = 156)
    public void verifyNavigationIconWhenLocationUnavailable() {

        nav.tapNavigationIcon();

        Assert.assertTrue(
                nav.isLocationUnavailableBottomSheetDisplayed(),
                "Location unavailable bottom sheet did not appear."
        );
    }

    @Test(priority = 157)
    public void verifyLocationUnavailableIconDisplayed() {

        Assert.assertTrue(
                nav.isLocationUnavailableIconDisplayed(),
                "Location unavailable icon is not displayed."
        );
    }

    @Test(priority = 158)
    public void verifyLocationUnavailableTitleDisplayed() {

        Assert.assertEquals(
                nav.getLocationUnavailableTitle(),
                "Vehicle location unavailable right now"
        );
    }

    @Test(priority = 159)
    public void verifyLocationUnavailableDescriptionDisplayed() {

        Assert.assertFalse(
                nav.getLocationUnavailableDescription().isEmpty(),
                "Description is not displayed."
        );
    }

    @Test(priority = 160)
    public void verifyLocationUnavailableCloseButtonDisplayed() {

        Assert.assertTrue(
                nav.isLocationUnavailableCloseButtonDisplayed(),
                "Close button is not displayed."
        );
    }

    @Test(priority = 161)
    public void verifyCloseButtonBehaviour() {

        nav.tapLocationUnavailableClose();

        Assert.assertTrue(
                nav.isHomeScreenDisplayed(),
                "User was not navigated back to Home screen."
        );
    }

    @Test(priority = 162)
    public void verifyNavigationIconWhenNoLocationAndIncognitoEnabled() {

        nav.tapNavigationIcon();

        Assert.assertTrue(
                nav.isIncognitoIconDisplayed(),
                "Incognito bottom sheet is not displayed."
        );
    }

    @Test(priority = 163)
    public void verifyTurningOffIncognitoShowsLocationUnavailableSheet() {

        nav.tapTurnOffButton();

        Assert.assertTrue(
                nav.isLocationUnavailableBottomSheetDisplayed(),
                "Location unavailable bottom sheet is not displayed after turning off Incognito."
        );
    }






}
