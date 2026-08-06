package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


import java.time.Duration;
import java.util.*;

public class NavigationPage {
    IOSDriver driver;
    WebDriverWait wait;

    public NavigationPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By navigationIcon = AppiumBy.accessibilityId("bottom_navigation_navigation_button");
    By vehicleIcon = AppiumBy.accessibilityId("Vehicle Location");
    By recenterButton = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"splash_screen\" and @label=\"Recenter\"]");
    By vehicleLocation = AppiumBy.iOSNsPredicateString("name == \"navigation_preview_screen\" AND label == \"Yelahanka, Bengaluru\"");
    By mapplsLogo = AppiumBy.accessibilityId("MapplsLogo");
    By searchBar = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"splash_screen\" and @label=\"Find Locations and Charge Stations\"]");
    By searchIcon = AppiumBy.accessibilityId("SearchIcon");
    By recenterIcon = AppiumBy.accessibilityId("RecenterLocation");
    By findRideText = AppiumBy.accessibilityId("Find Trip. Ride.");
    By backIcon = AppiumBy.xpath("//XCUIElementTypeImage[@name=\"navigation_search_screen\" and @label=\"BackArrowWhite\"]");
    By searchBackIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"navigation_search_screen\"`][1]");
    By returnButton = AppiumBy.accessibilityId("Return");
    private final By searchField = AppiumBy.iOSNsPredicateString("name == \"navigation_screen\" AND label == \"Find Locations and Charge Stations\"");
    private final By closeRouteButton = AppiumBy.xpath("//XCUIElementTypeImage[@name=\"navigation_preview_screen\" and @label=\"CloseX\"]");
    private final By sendToScooterBtn = AppiumBy.accessibilityId("Send to Scooter");
    private By recentsText = AppiumBy.accessibilityId("navigation_recent_search_section_label");
    By bestRoute = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_preview_screen\"`][2]");
    By chooseOnMap = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_search_screen\"`][1]");
    private final By vehicleMarker = AppiumBy.accessibilityId("Vehicle");
    private final By mapView = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"Map\" and @value=\"Zoom 17x. 1 annotation(s) visible.\"]");
    By closeChooseOnMapScreen = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"navigation_choose_on_map_screen\"`][5]");
    private final By routeInfo = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_choose_on_map_screen\"`][3]");
    private final By favouriteIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"navigation_choose_on_map_screen\"`][4]");
    private final By closeIcon = AppiumBy.iOSNsPredicateString("name == \"navigation_choose_on_map_screen\" AND label == \"CloseX\"");
    private final By confirmLocationBtn = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"navigation_choose_on_map_screen\"`]");
    private final By routeTime = AppiumBy.iOSNsPredicateString("name == \"navigation_preview_screen\" AND label == \"1 min\"");
    private final By routeDistance = AppiumBy.iOSNsPredicateString("name == \"navigation_preview_screen\" AND label == \"0.4 km\"");

    private final By vehicleName = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name != ''`][1]");
    private final By scooterBattery = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label == 'Scooter Battery'");
    private final By routeSOC = AppiumBy.iOSNsPredicateString("name == 'navigation_preview_screen' AND label ENDSWITH '%'");
    private final By sendToScooterSlider = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label == 'Send to Scooter'");
    private final By closeConfirmLocScreen = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"navigation_preview_screen\"`][3]");
    private final By bestRouteText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_preview_screen\"`][2]");
    private final By phoneIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"navigation_preview_screen\"`][6]");
    private final By homeIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"bottom_navigation_container\"`][1]");
    private final By homeText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_search_screen\"`][4]");
    private final By workText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_search_screen\"`][5]");
    private final By setNowBtn = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_search_screen\"`][5]");
    private final By goToLocSetNowBtn = AppiumBy.iOSNsPredicateString("name == \"favourites_home_card\" AND label == \"Set Now\"");

    private final By deleteHomeAddress = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"favourites_edit_sheet_remove_button\"`]");
    private final By removeConfirmBtn = AppiumBy.accessibilityId("favourites_remove_sheet_confirm_button");
    private final By boltStation = AppiumBy.iOSNsPredicateString("name == \"navigation_screen\" AND label == \"Stations\"");
    private final By nearbyPlace = AppiumBy.iOSNsPredicateString("name == \"navigation_screen\" AND label == \"Near by\"");
    private final By favourites = AppiumBy.accessibilityId("favourites_list_section_label");
    private final By findMyScooterTitle = AppiumBy.iOSNsPredicateString("name == \"find_my_scooter_screen\" AND label == \"Find my scooter\"");
    private final By findMyScooterIcon = AppiumBy.iOSNsPredicateString("name == \"navigation_screen\" AND label == \"LocationPinIconBlack\"");
    private final By findMyScooter = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"navigation_screen\" and @label=\"Find my scooter\"]");
    private final By chooseOnMapTitle = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_search_screen\"`][1]");
    private final By chooseHomeAddressSearchField = AppiumBy.className("XCUIElementTypeTextField");
    private final By bottomSheetHandle = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"splash_screen\"])[2]");
    private final By goToLocBackBtn = AppiumBy.accessibilityId("BackButton");
    private final By recentLocations = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_recent_search_item_0_0\"`][1]");
    private final By searchResults = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_search_result_item_Mysore Palace\"`][1]");
    private final By routeScreenClose = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"navigation_preview_screen\"`][4]");
    private final By boltStationBackIcon = AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"navigation_screen\"])[2]");
    private final By scooterLocation = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"find_my_scooter_screen\"`][3]");
    private final By findMyScooterBottomSheetClose = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"find_my_scooter_screen\"`][6]");

    By favIcon = AppiumBy.accessibilityId("HeartFilled");
    By favCount = AppiumBy.accessibilityId("(5/5)");


    private final By scooterDistanceAndTime = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"find_my_scooter_screen\"`][2]");
    private final By scooterAddress = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"find_my_scooter_screen\"`][3]");

    private final By findMyScooterCloseIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"find_my_scooter_screen\"`][6]");

    private final By findMyScooterCard =
            AppiumBy.accessibilityId("find_my_scooter_card");


    private final By navigateDirectionsButton = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"find_my_scooter_screen\"`]");
    private final By goToLocationsTitle = AppiumBy.iOSNsPredicateString("name == \"Go-to Location\" AND label == \"Go-to Location\"");
    private final By homeAddress = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"favourites_home_card\"`][2]");
    private final By workAddress = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"favourites_work_card\"`][2]");
    private final By homeCardIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"favourites_home_card\"`][1]");
    private final By homeEditIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"favourites_home_card\"`][2]");
    private final By editIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"EditButton\"`]");
    private final By deleteIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"favourites_edit_sheet_remove_button\"`]");
    private final By homeCard = AppiumBy.iOSNsPredicateString("name == \"favourites_home_card\" AND label == \"Home\"");
    private final By workCard = AppiumBy.iOSNsPredicateString("name == \"favourites_work_card\" AND label == \"Work\"");
    private final By favouritesIcon = AppiumBy.accessibilityId("navigation_favourites_button");
    private final By favEditIcon = AppiumBy.iOSNsPredicateString("name == \"favourites_card_ec31f8ad-4432-4d1c-a618-bdcb6f88c8e3\" AND label == \"EditButton\"");
    private final By workCardIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"favourites_work_card\"`]");
    private final By addFavBtn = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"favourites_add_button\"`]");


    private final By mainEditIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"EditButton\"`]");

    private final By addFavouriteButton = AppiumBy.iOSNsPredicateString(
            "name CONTAINS 'Add Favourite' OR " +
                    "label CONTAINS 'Add Favourite' OR " +
                    "value CONTAINS 'Add Favourite'"
    );

    private final By workEditIcon =
            AppiumBy.iOSNsPredicateString("name == 'favorites_work_edit_icon'");

    private final By modifyLocationOption =
            AppiumBy.iOSNsPredicateString("label == 'Modify Location'");

    private final By removeOption =
            AppiumBy.iOSNsPredicateString("label == 'Remove'");

    private final By homeCardText =
            AppiumBy.iOSNsPredicateString("name == 'favorites_home_title'");

    // Work Card
//    private final By workEditIcon =
//            AppiumBy.iOSNsPredicateString("name == 'favorites_work_edit_icon'");

    private final By workCardText =
            AppiumBy.iOSNsPredicateString("name == 'favorites_work_title'");

    // Favourite Cards
    private final By favouriteEditIcons =
            AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name BEGINSWITH 'favorites_edit_icon_'`]");

    private final By favouriteCardEditIcon =
            AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name BEGINSWITH 'favorites_edit_icon_'`][1]");

    // Bottom Sheet Options
//    private final By removeOption =
//            AppiumBy.iOSNsPredicateString("label == 'Remove'");

    private final By renameOption =
            AppiumBy.iOSNsPredicateString("label == 'Rename'");

//    private final By modifyLocationOption =
//            AppiumBy.iOSNsPredicateString("label == 'Modify Location'");

    // Rename Favourite
    private final By favouriteNameField =
            AppiumBy.iOSNsPredicateString("name == 'rename_favourite_input'");

    private final By saveFavouriteButton =
            AppiumBy.iOSNsPredicateString("label == 'Save Favourite'");

    private final By favouriteName =
            AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name BEGINSWITH 'favorites_name_'`][1]");
//    private final By renameScreenTitle;
//    private final By favouriteNameField;
//    private final By saveFavouriteButton;
//    private final By renameCloseIcon;
//    private final By minimumCharacterError;
//    private final By maximumCharacterError;
//    private final By specialCharacterError;
//    private final By favouriteAddress;

    private final By modifyLocationScreen =
            AppiumBy.iOSNsPredicateString("...");

    private final By modifySearchField =
            AppiumBy.iOSNsPredicateString("...");

//    private final By searchResults =
//            AppiumBy.iOSClassChain("...");

    private final By useCurrentLocation =
            AppiumBy.iOSNsPredicateString("...");

    private final By currentLocationCard =
            AppiumBy.iOSNsPredicateString("...");

//    private final By recentLocations =
//            AppiumBy.iOSClassChain("...");


    private final By mapScreen =
            AppiumBy.iOSNsPredicateString("...");

    private final By favouritesScreen =
            AppiumBy.iOSNsPredicateString("...");

    private final By networkError =
            AppiumBy.iOSNsPredicateString("...");

    private final By noResultsMessage =
            AppiumBy.iOSNsPredicateString("...");
    private final By locationPermissionError =
            AppiumBy.iOSNsPredicateString("label CONTAINS 'Location'");

    private final By noInternetMessage =
            AppiumBy.iOSNsPredicateString("label CONTAINS 'internet'");

    private final By homeModifyLocationScreen =
            AppiumBy.iOSNsPredicateString("label CONTAINS 'Choose Home Address'");

    private final By workModifyLocationScreen =
            AppiumBy.iOSNsPredicateString("label CONTAINS 'Choose Work Address'");

//    private final By homeCardText =
//            AppiumBy.iOSNsPredicateString("name == 'favorites_home_title'");
//
//    private final By workCardText =
//            AppiumBy.iOSNsPredicateString("name == 'favorites_work_title'");
//
//    private final By useCurrentLocation =
//            AppiumBy.iOSNsPredicateString("label == 'Use Current Location'");
//
//    private final By chooseOnMap =
//            AppiumBy.iOSNsPredicateString("label == 'Choose on Map'");
//
//    private final By noResultsMessage =
//            AppiumBy.iOSNsPredicateString("label CONTAINS 'No results'");
//    // Work Choose on Map
//    private final By workChooseOnMap =
//            AppiumBy.iOSNsPredicateString("label == 'Choose on Map'");
//
//    // Map Screen
//    private final By mapScreen =
//            AppiumBy.iOSNsPredicateString("name == 'choose_location_screen'");

    // Save Location
    private final By saveLocationButton =
            AppiumBy.iOSNsPredicateString("label == 'Save Location'");

    // Cancel
    private final By cancelButton =
            AppiumBy.iOSNsPredicateString("label == 'Cancel'");

    // Home Pin Icon
    private final By homePinIcon =
            AppiumBy.iOSNsPredicateString("name CONTAINS 'home'");

    // Work Pin Icon
    private final By workPinIcon =
            AppiumBy.iOSNsPredicateString("name CONTAINS 'work'");

    // Favourite Pin Icon
    private final By favouritePinIcon =
            AppiumBy.iOSNsPredicateString("name CONTAINS 'heart'");

    // Add Favourite Icon
    private final By addFavouriteIcon =
            AppiumBy.iOSNsPredicateString("label CONTAINS 'Favourite'");

    // Home Card
//    private final By homeCard =
//            AppiumBy.iOSNsPredicateString("name == 'favorites_home_card'");
//
//    // Work Card
//    private final By workCard =
//            AppiumBy.iOSNsPredicateString("name == 'favorites_work_card'");
//    // Route Preview
//    private final By addFavouriteIcon =
//            AppiumBy.iOSNsPredicateString("name CONTAINS 'add_favourite'");

    private final By filledFavouriteIcon =
            AppiumBy.iOSNsPredicateString("name CONTAINS 'filled_favourite'");

    private final By favouriteLimitToast =
            AppiumBy.iOSNsPredicateString("label CONTAINS 'Maximum'");

    private final By alreadyFavouriteToast =
            AppiumBy.iOSNsPredicateString("label CONTAINS 'Already'");

    private final By serverErrorMessage =
            AppiumBy.iOSNsPredicateString("label CONTAINS 'Unable to save'");

    // Incognito
//    private final By navigationIcon =
//            AppiumBy.iOSNsPredicateString("label == 'Navigation'");

    private final By incognitoIcon =
            AppiumBy.iOSNsPredicateString("name == 'incognito_mode_icon'");

    private final By incognitoTitle =
            AppiumBy.iOSNsPredicateString("label == 'Incognito Mode Turned on'");

    private final By incognitoDescription =
            AppiumBy.iOSNsPredicateString("name == 'incognito_description'");

    private final By turnOffButton =
            AppiumBy.iOSNsPredicateString("label == 'Turn off'");

    private final By incognitoCloseIcon =
            AppiumBy.iOSNsPredicateString("name == 'close_icon'");
    // No Location Bottom Sheet
    private final By locationUnavailableIcon =
            AppiumBy.iOSNsPredicateString("name == 'location_unavailable_icon'");

    private final By locationUnavailableTitle =
            AppiumBy.iOSNsPredicateString("label == 'Vehicle location unavailable right now'");

    private final By locationUnavailableDescription =
            AppiumBy.iOSNsPredicateString("name == 'location_unavailable_description'");

    private final By locationUnavailableClose =
            AppiumBy.iOSNsPredicateString("label == 'Close'");

    // Incognito
//    private final By turnOffButton =
//            AppiumBy.iOSNsPredicateString("label == 'Turn off'");
//
//    private final By closeIcon =
//            AppiumBy.iOSNsPredicateString("name == 'close_icon'");

    private final By navigationBottomSheet =
            AppiumBy.iOSNsPredicateString("name == 'navigation_screen'");

    private final By homeScreen =
            AppiumBy.iOSNsPredicateString("name == 'home_screen'");



    public boolean isNavigationIconDisplayed() {

        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(navigationIcon)
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public void tapNavigationIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(navigationIcon)).click();
    }

    public boolean isVehicleIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleIcon)).isDisplayed();
    }

    public boolean isRecenterButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(recenterButton)).isDisplayed();
    }

    public void tapRecenterButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(recenterButton)).click();
    }

    //    public boolean isScooterNameVisible(){
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterName)).isDisplayed();
//    }
    public boolean isVehicleLocDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleLocation)).isDisplayed();
    }

    public boolean isMapplsLogoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mapplsLogo)).isDisplayed();
    }

    public boolean isSearchBarDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar)).isDisplayed();
    }

    public void isPlaceHolderTextDisplayed() {
        String placeholderText = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar)).getText();
        System.out.println("Text: " + placeholderText);
    }

    public boolean isSearchIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchIcon)).isDisplayed();
    }

    public boolean isRecenterIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(recenterIcon)).isDisplayed();
    }

    public void tapSearchBar() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar)).click();
    }

    public boolean isSearchScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(findRideText)).isDisplayed();
    }

    public boolean isBackIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(backIcon)).isDisplayed();
    }

    public void tapBackIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(backIcon)).click();
    }

    public boolean isFindTripTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(findRideText)).isDisplayed();
    }

    public boolean isSearchFieldVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).isDisplayed();
    }

    public void tapOnSearchField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).click();
    }

    public void isLocPlaceholderDisplayed() {
        String locPlaceholderText = wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).getText();
        System.out.println("Text: " + locPlaceholderText);
    }

    public void enterInputToSearchField(String value) throws InterruptedException {

        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(searchField));

        Thread.sleep(1000);
        field.sendKeys(value);
    }

    public boolean copyPlaceNameAndPaste() {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchField));

        String copiedText = field.getAttribute("value");

        System.out.println("Copied: " + copiedText);

        field.click();
        field.clear();
        field.sendKeys(copiedText);

        String pastedText = field.getAttribute("value");

        System.out.println("Pasted: " + pastedText);

        return copiedText.equals(pastedText);
    }


    public boolean isScooterNameVisible() {

        WebElement vehicleName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name != ''`][1]")
                ));

        String name = vehicleName.getText().trim();

        System.out.println("Vehicle Name: " + name);

        return !name.isEmpty();
    }

    public boolean isSearchFieldValueDisplayed(String expectedText) {

        WebElement searchField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.iOSClassChain("**/XCUIElementTypeTextField")
                ));

        String actualText = searchField.getAttribute("value");

        System.out.println("Actual Text : " + actualText);

        return expectedText.equals(actualText);
    }

    public void enterInputToSField(String input) throws InterruptedException {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchField));

        field.click();
        field.clear();

        // Type character by character
        for (char c : input.toCharArray()) {
            field.sendKeys(String.valueOf(c));
            Thread.sleep(200);
        }

        System.out.println("Entered text: " + input);

        // Wait for suggestions/API response
        Thread.sleep(3000);
    }

    public boolean isFieldValueDisplayed(String expectedText) {

        WebElement searchField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.iOSClassChain("**/XCUIElementTypeTextField")
                ));

        String actualText = searchField.getAttribute("value");

        System.out.println("Actual Text : " + actualText);

        return expectedText.equals(actualText);
    }

    public boolean areRelevantSuggestionsDisplayed(String searchText) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.iOSNsPredicateString(
                                    "type == 'XCUIElementTypeStaticText' AND name CONTAINS[c] '" + searchText + "'"
                            )
                    ));

            System.out.println("Suggestion Found : " + searchText);

            return true;

        } catch (TimeoutException e) {

            return false;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean scrollSuggestionList() {

        try {

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

            Sequence swipe = new Sequence(finger, 1);

            swipe.addAction(finger.createPointerMove(Duration.ZERO,
                    PointerInput.Origin.viewport(), 200, 600));

            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

            swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
                    PointerInput.Origin.viewport(), 200, 250));

            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(swipe));

            System.out.println("Suggestion list scrolled successfully");

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyLongLocationNameDisplayed() {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement location = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.iOSNsPredicateString(
                                    "type == 'XCUIElementTypeStaticText' AND name CONTAINS 'NITTE'"
                            )
                    ));

            String locationName = location.getAttribute("name");

            System.out.println("Location : " + locationName);

            return locationName.length() > 20;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean selectAddressFromSuggestion(String place) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement suggestion = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.iOSNsPredicateString(
                                    "type == 'XCUIElementTypeStaticText' AND name CONTAINS[c] '" + place + "'"
                            )
                    ));

            System.out.println("Selecting suggestion : " + suggestion.getAttribute("name"));

            suggestion.click();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifySelectedAddress(String place) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Select the suggestion
            By suggestionLocator = AppiumBy.iOSNsPredicateString(
                    "type == 'XCUIElementTypeStaticText' AND name CONTAINS[c] '" + place + "'"
            );

            wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionLocator));

            String searchScreenAddress = driver.findElement(suggestionLocator)
                    .getAttribute("name");

            System.out.println("Search Screen Address : " + searchScreenAddress);

            driver.findElement(suggestionLocator).click();

            // Wait for Route screen
            By routeAddressLocator = AppiumBy.iOSNsPredicateString(
                    "type == 'XCUIElementTypeStaticText' AND name CONTAINS[c] '" + place + "'"
            );

            WebElement routeAddress = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(routeAddressLocator));

            String routeScreenAddress = routeAddress.getAttribute("name");

            System.out.println("Route Screen Address : " + routeScreenAddress);

            return searchScreenAddress.equalsIgnoreCase(routeScreenAddress);

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }

    }

    public void closeRouteScreen() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(closeRouteButton)).click();

        System.out.println("Route screen closed.");
    }

    public boolean verifyRecentsTextDisplayed() {

        WebElement recentSection = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(recentsText));

        System.out.println("Section title: " + recentSection.getAttribute("name"));

        return recentSection.isDisplayed();
    }

    public void dismissKeyboard() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(returnButton)).click();
    }

    public boolean verifyMaximumRecentLocationsDisplayed() {

        List<WebElement> elements = driver.findElements(
                AppiumBy.iOSNsPredicateString(
                        "type == 'XCUIElementTypeStaticText' AND name BEGINSWITH 'navigation_search_recent_item_'"
                )
        );

        Set<String> processedItems = new HashSet<>();
        List<String> locationTitles = new ArrayList<>();

        for (WebElement element : elements) {

            String itemName = element.getAttribute("name");

            // Skip if we've already processed this recent item
            if (processedItems.contains(itemName)) {
                continue;
            }

            processedItems.add(itemName);

            String title = element.getAttribute("label");

            locationTitles.add(title);
        }

        System.out.println("Recent Location Titles:");

        locationTitles.forEach(System.out::println);

        System.out.println("Total Recent Locations: " + locationTitles.size());

        return locationTitles.size() <= 5;
    }

    public boolean verifyLastRecentLocation(String expectedLocation) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement firstRecent = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.iOSNsPredicateString(
                                "type == 'XCUIElementTypeStaticText' " +
                                        "AND name == 'navigation_search_recent_item_0_0'"
                        )
                )
        );

        String actual = firstRecent.getAttribute("label");

        System.out.println("Expected : " + expectedLocation);
        System.out.println("Actual   : " + actual);

        return actual.equalsIgnoreCase(expectedLocation);
    }

    public String getTopRecentLocation() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement firstRecent = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.iOSNsPredicateString(
                                "type == 'XCUIElementTypeStaticText' " +
                                        "AND name == 'navigation_search_recent_item_0_0'"
                        )
                )
        );

        String location = firstRecent.getAttribute("label");

        System.out.println("Top Recent : " + location);

        return location;
    }

    public boolean isRouteScreenDisplayed() {

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(bestRoute)
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public boolean selectTopRecentLocation() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement firstRecent = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"navigation_search_recent_item_0_0\"`][1]"))
        );

        String location = firstRecent.getAttribute("label");
        System.out.println("Selected Recent : " + location);

        firstRecent.click();

        return isRouteScreenDisplayed();
    }

    public String getLastRecentLocation() {

        List<WebElement> locations = driver.findElements(
                AppiumBy.iOSNsPredicateString(
                        "type == 'XCUIElementTypeStaticText' AND name BEGINSWITH 'navigation_search_recent_item_'"
                )
        );

        WebElement last = locations.get(locations.size() - 2);

        return last.getAttribute("label");
    }

    public boolean selectLastRecentLocation() {

        List<WebElement> allElements = driver.findElements(
                AppiumBy.iOSNsPredicateString(
                        "type == 'XCUIElementTypeStaticText' AND name BEGINSWITH 'navigation_search_recent_item_'"
                )
        );

        List<WebElement> locationTitles = new ArrayList<>();

        // Keep only location titles (ignore address/subtitle)
        for (WebElement element : allElements) {

            String label = element.getAttribute("label");

            if (label != null &&
                    !label.contains(",") &&           // Ignore full addresses
                    !label.equalsIgnoreCase("Karnataka") &&
                    !label.equalsIgnoreCase("Andhra Pradesh") &&
                    !label.equalsIgnoreCase("Tamil Nadu")) {

                locationTitles.add(element);
            }
        }

        System.out.println("Recent Location Titles:");

        for (int i = 0; i < locationTitles.size(); i++) {
            System.out.println(i + " : " + locationTitles.get(i).getAttribute("label"));
        }

        if (locationTitles.isEmpty()) {
            return false;
        }

        WebElement lastRecent = locationTitles.get(locationTitles.size() - 1);

        String location = lastRecent.getAttribute("label");
        System.out.println("Selecting Last Recent : " + location);

        lastRecent.click();

        try {
            // Wait until Search screen disappears
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.invisibilityOfElementLocated(searchField));

            System.out.println("Route screen opened.");
            return true;

        } catch (Exception e) {
            System.out.println("Route screen did not open.");
            return false;
        }
    }

    public List<String> getSearchScreenRecents() {

        return getRecentTitles("navigation_search_recent_item_");
    }

    public List<String> getMainScreenRecents() {

        return getRecentTitles("navigation_recent_search_item_");
    }

    private List<String> getRecentTitles(String prefix) {

        List<WebElement> elements = driver.findElements(
                AppiumBy.iOSNsPredicateString(
                        "type == 'XCUIElementTypeStaticText' AND name BEGINSWITH '" + prefix + "'"
                )
        );

        Set<String> processed = new HashSet<>();
        List<String> titles = new ArrayList<>();

        for (WebElement element : elements) {

            String id = element.getAttribute("name");

            if (!processed.add(id)) {
                continue;
            }

            titles.add(element.getAttribute("label"));
        }

        System.out.println("Recent Locations:");
        titles.forEach(System.out::println);

        return titles;
    }

    public boolean isChooseOnMapDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chooseOnMap)).isDisplayed();
    }


    public boolean verifyChooseOnMapFunctionality() {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.elementToBeClickable(chooseOnMap)).click();

            // Verify map screen is opened
            wait.until(ExpectedConditions.visibilityOfElementLocated(mapView));

            // Verify vehicle current location marker is displayed
            boolean isVehicleVisible =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleMarker))
                            .isDisplayed();

            System.out.println("Map screen opened.");
            System.out.println("Vehicle current location displayed.");

            return isVehicleVisible;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void closeMapScreen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(closeChooseOnMapScreen)).click();
    }

    public String getRouteInfo() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(routeInfo)
        );

        String value = element.getAttribute("label");

        if (value == null || value.isEmpty()) {
            value = element.getAttribute("value");
        }

        if (value == null || value.isEmpty()) {
            value = element.getText();
        }

        System.out.println("Route Info : " + value);

        return value;
    }

    public void moveMapToNewLocation() {

        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = size.height / 2;

        int endX = startX - 150;
        int endY = startY + 200;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                startY));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(800),
                PointerInput.Origin.viewport(),
                endX,
                endY));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));

        System.out.println("Map moved to a different location.");
    }

    public void waitForRouteInfoToUpdate(String previousValue) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(driver -> {

            String currentValue = getRouteInfo();

            return !currentValue.equals(previousValue);
        });

        System.out.println("Route information updated.");
    }

    public boolean verifyTimeAndDistanceUnits() {

        String routeInfo = getRouteInfo();

        System.out.println("Route Info : " + routeInfo);

        return routeInfo.contains("min")
                && routeInfo.toLowerCase().contains("km");
    }

    public boolean isFavouriteIconVisible() {

        return driver.findElement(favouriteIcon).isDisplayed();
    }

    public void tapFavouriteIcon() {

        driver.findElement(favouriteIcon).click();
    }

    public boolean verifyFavouriteFunctionality() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));


        // Wait until the icon changes to HeartFilled
        return wait.until(driver -> {

            WebElement icon = driver.findElement(favouriteIcon);

            String label = icon.getAttribute("label");

            System.out.println("Favourite Label : " + label);

            return "HeartFilled".equals(label);

        });
    }

    public boolean isCloseIconVisible() {

        return driver.findElement(closeIcon).isDisplayed();
    }

    public void tapCloseIcon() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.elementToBeClickable(closeIcon)).click();

        System.out.println("Close icon clicked.");
    }

    public boolean isConfirmLocationButtonDisplayed() {

        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(confirmLocationBtn))
                .isDisplayed();
    }

    public void tapConfirmLocationButton() {

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(confirmLocationBtn))
                .click();

        System.out.println("Tapped on Confirm Location.");
    }

    public boolean isRouteTimeDisplayed() {

        return driver.findElement(routeTime).isDisplayed();
    }

    public String getRouteTime() {

        WebElement time = wait.until(
                ExpectedConditions.visibilityOfElementLocated(routeTime)
        );

        String value = time.getAttribute("label");

        System.out.println("Route Time : " + value);

        return value;
    }

    public boolean isRouteDistanceDisplayed() {

        return driver.findElement(routeDistance).isDisplayed();
    }

    public String getRouteDistance() {

        WebElement distance = wait.until(
                ExpectedConditions.visibilityOfElementLocated(routeDistance)
        );

        String value = distance.getAttribute("label");

        System.out.println("Route Distance : " + value);

        return value;
    }

    public boolean isVehicleNameDisplayed() {
        return driver.findElement((By) vehicleName).isDisplayed();
    }

    public boolean isVehicleLocationDisplayed() {
        return driver.findElement(vehicleLocation).isDisplayed();
    }

    public boolean isBestRouteDisplayed() {
        return driver.findElement(bestRoute).isDisplayed();
    }

    public boolean isSOCDisplayed() {

        try {
            WebElement soc = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(routeSOC)
            );

            System.out.println("SOC : " + soc.getAttribute("label"));

            return soc.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public String getRouteSOCValue() {
        WebElement socValue = wait.until(
                ExpectedConditions.visibilityOfElementLocated(routeSOC)
        );
        String value = socValue.getAttribute("label");

        System.out.println("Text : " + value);

        return value;
    }

    public boolean isScooterBatteryTextDisplayed() {

        try {
            WebElement battery = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(scooterBattery)
            );

            System.out.println("Text : " + battery.getAttribute("label"));

            return battery.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSendToScooterSliderDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(sendToScooterSlider)
        ).isDisplayed();
    }

    public boolean isSendToScooterSliderEnabled() {

        return wait.until(
                ExpectedConditions.elementToBeClickable(sendToScooterSlider)
        ).isEnabled();
    }

    public boolean isPhoneIconDisplayed() {
        return driver.findElement(phoneIcon).isDisplayed();
    }

    public void closeConfirmLocationScreen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(closeConfirmLocScreen)).click();
    }

    public String getBestRouteText() {

        WebElement bestRoute = wait.until(
                ExpectedConditions.visibilityOfElementLocated(bestRouteText)
        );

        String value = bestRoute.getAttribute("label");

        System.out.println("Text : " + value);

        return value;
    }

    public void tapHomeIcon() {

        WebElement home = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(homeIcon));

        home.click();

        System.out.println("Home icon tapped.");
    }

    public boolean isHomeTextDisplayed() {

        try {
            WebElement home = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(homeText)
            );

            System.out.println("Text : " + home.getAttribute("label"));

            return home.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public boolean isWorkTextDisplayed() {

        try {
            WebElement work = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(workText)
            );

            System.out.println("Text : " + work.getAttribute("label"));

            return work.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public void tapHomeTab() {
        wait.until(ExpectedConditions.elementToBeClickable(homeText)).click();
    }

    public void enterInputToHomeAddField(String newLocation) throws InterruptedException {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(chooseHomeAddressSearchField));

        field.click();
        field.sendKeys(newLocation);

        System.out.println("Entered text: " + newLocation);

        // Wait for suggestions/API response
        Thread.sleep(3000);
    }

    public boolean selectAddressFromSearch(String newLocation) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement addHomeAddress = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.iOSNsPredicateString(
                                    "type == 'XCUIElementTypeStaticText' AND name CONTAINS[c] '" + newLocation + "'"
                            )
                    ));

            System.out.println("Selecting suggestion : " + addHomeAddress.getAttribute("name"));

            addHomeAddress.click();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void enterInputToWorkAddField(String workAdd) throws InterruptedException {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(chooseHomeAddressSearchField));

        field.click();
        field.sendKeys(workAdd);

        System.out.println("Entered text: " + workAdd);

        // Wait for suggestions/API response
        Thread.sleep(3000);
    }

    public boolean selectAddressFromWorkSearch(String workAdd) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement addWorkAddress = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.iOSNsPredicateString(
                                    "type == 'XCUIElementTypeStaticText' AND name CONTAINS[c] '" + workAdd + "'"
                            )
                    ));

            System.out.println("Selecting suggestion : " + addWorkAddress.getAttribute("name"));

            addWorkAddress.click();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void tapWorkTab() {
        wait.until(ExpectedConditions.elementToBeClickable(workText)).click();
    }

    public boolean isSetNowButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(setNowBtn)).isDisplayed();
    }

    public boolean isGoToLocSetNowButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(goToLocSetNowBtn)).isDisplayed();
    }

    public void tapSetNowButton() {
        wait.until(ExpectedConditions.elementToBeClickable(setNowBtn)).click();
    }

    public boolean isHomeAddressDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeAddress)).isDisplayed();
    }

    public boolean isWorkAddressDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workAddress)).isDisplayed();
    }

    public void tapGoToLocBackIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(goToLocBackBtn)).click();
    }

    public boolean isChooseOnMapScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chooseOnMapTitle)).isDisplayed();
    }

    public void tapFavIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(favouriteIcon)).click();
    }

    public void tapDeleteAddress() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteHomeAddress)).click();
    }

    public void tapConfirmButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeConfirmBtn)).click();
    }

    public boolean isHomeTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeText)).isDisplayed();
    }

    public boolean isWorkTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workText)).isDisplayed();
    }

    public boolean isChooseOnMapButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chooseOnMap)).isDisplayed();
    }

    public boolean isStationsChipDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(boltStation)).isDisplayed();
    }

    public boolean isNearByChipDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyPlace)).isDisplayed();
    }

    public boolean isFavoritesChipDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(favourites)).isDisplayed();
    }

    public void dragBottomSheetUp() {

        WebElement sheet = wait.until(
                ExpectedConditions.visibilityOfElementLocated(bottomSheetHandle)
        );

        Point point = sheet.getLocation();

        int startX = point.getX() + sheet.getSize().getWidth() / 2;
        int startY = point.getY() + 20;   // Drag from near the top of the sheet
        int endY = startY - 250;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600),
                PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    public boolean isRecentSearchesTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(recentsText)).isDisplayed();
    }

    public boolean isRecentLocationsDisplayed() {
        return !driver.findElements(recentLocations).isEmpty();
    }

    public boolean selectRecentLocation() {
        List<WebElement> locations = driver.findElements(recentLocations);

        if (locations.isEmpty()) {
            return false;
        }

        locations.get(0).click();
        return isRouteScreenDisplayed();
    }

    public void searchLocation(String location) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchField)
        );

        field.click();
        field.clear();
        field.sendKeys(location);

        // Wait for search results to load
//        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResults));
    }

    public boolean isRecentSearchUpdated() {

        String oldLocation = driver.findElements(recentLocations).get(0).getText();

        searchLocation("Mysuru");

        wait.until(ExpectedConditions.elementToBeClickable(searchResults)).click();

        wait.until(ExpectedConditions.elementToBeClickable(routeScreenClose)).click();

        // Reopen Search screen
        tapOnSearchField();

        String newLocation = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchResults)
        ).getText();

        System.out.println("Old : " + oldLocation);
        System.out.println("New : " + newLocation);

        return !oldLocation.equals(newLocation);
    }

    public boolean selectBoltStation() {

        wait.until(ExpectedConditions.elementToBeClickable(boltStation)).click();

        return true;

    }

    public boolean selectNearbyPlace() {

        wait.until(ExpectedConditions.elementToBeClickable(nearbyPlace)).click();

        return true;
    }

    public boolean isFindMyScooterDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(findMyScooterTitle)).isDisplayed();
    }

    public void tapFindMyScooter() {
        wait.until(ExpectedConditions.elementToBeClickable(findMyScooter)).click();
    }

    public boolean isScooterLocationDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterLocation)).isDisplayed();
    }

    public boolean isFindMyScooterIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(findMyScooterIcon)).isDisplayed();
    }

    public boolean isFindMyScooterScreenDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(findMyScooterTitle)
        ).isDisplayed();
    }

    public boolean isFindMyScooterTitleDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(findMyScooterTitle)
        ).isDisplayed();
    }

    public boolean isDistanceDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(scooterDistanceAndTime)
        ).isDisplayed();
    }

    public String getScooterAddress() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(scooterAddress)
        ).getAttribute("label");
    }

    public void tapFindMyScooterCloseIcon() {

        wait.until(
                ExpectedConditions.elementToBeClickable(findMyScooterCloseIcon)
        ).click();
    }

    public boolean isFindMyScooterCardDisplayed() {

        return !driver.findElements(findMyScooterCard).isEmpty();
    }

    public boolean isNavigateDirectionsButtonDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(navigateDirectionsButton)
        ).isDisplayed();
    }

    public void tapNavigateDirectionsButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(navigateDirectionsButton)
        ).click();
    }

    //    public boolean isNavigationAppChooserDisplayed() {
//
//        return wait.until(
//                ExpectedConditions.visibilityOfElementLocated(navigationAppChooser)
//        ).isDisplayed();
//    }
    public void tapFavouritesIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(favouritesIcon)).click();
    }

    public boolean isFavouritesScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(favourites)).isDisplayed();
    }

    public boolean isGoToLocationsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(goToLocationsTitle)).isDisplayed();
    }

    public boolean isHomeCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeCard)).isDisplayed();
    }

    public boolean isWorkCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workCard)).isDisplayed();
    }

    public void tapEditIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(editIcon)).click();
    }

    public void tapBackIconInSearchScreen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBackIcon)).click();
    }

    public boolean areEditOptionsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editIcon)).isDisplayed();
    }

    public boolean isEditIconEnabled() {
        return !driver.findElements(homeEditIcon).isEmpty();
    }

    public boolean isEditIconDisplayed() {
        return !driver.findElements(favEditIcon).isEmpty();
    }

    public String getHomeCardText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeCard))
                .getAttribute("label");
    }

    public boolean isHomeCardIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeCardIcon)).isDisplayed();
    }

    public boolean isWorkCardIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workCardIcon)).isDisplayed();
    }

    public void tapBoltStationBackIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(boltStationBackIcon)).click();
    }

    public void tapFindMyScooterBottomSheetClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(findMyScooterBottomSheetClose)).click();
    }

    public boolean isFavIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(favIcon)).isDisplayed();
    }

    public String getFavCountValue() {
        WebElement count = wait.until(
                ExpectedConditions.visibilityOfElementLocated(favCount)
        );
        String value = count.getAttribute("label");

        System.out.println("Text : " + value);

        return value;
    }
    public boolean isAddFavouriteButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addFavBtn)).isDisplayed();
    }




    public void tapMainEditIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(mainEditIcon)).click();
    }

//    public boolean isAddFavouriteButtonEnabled() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(addFavouriteButton))
//                .isEnabled();
//    }
    public boolean isAddFavouriteButtonVisible() {
        List<WebElement> elements = driver.findElements(addFavouriteButton);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }


    public boolean isHomeEditIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeEditIcon))
                .isDisplayed();
    }

    public void tapHomeEditIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(homeEditIcon)).click();
    }

    public boolean isRemoveOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeOption))
                .isDisplayed();
    }

    public boolean isModifyLocationOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modifyLocationOption))
                .isDisplayed();
    }

    public void tapModifyLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(modifyLocationOption)).click();
    }

    public void tapRemoveOption() {
        wait.until(ExpectedConditions.elementToBeClickable(removeOption)).click();
    }

    public boolean isHomeAddressRemoved() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeCardText))
                .getAttribute("label")
                .equalsIgnoreCase("Set Now");
    }

    public boolean isWorkEditIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workEditIcon))
                .isDisplayed();
    }
    public void tapWorkEditIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(workEditIcon)).click();
    }

    public String getWorkCardText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workCardText))
                .getAttribute("label");
    }

    public boolean isWorkAddressRemoved() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workCardText))
                .getAttribute("label")
                .contains("Set Now");
    }

    public boolean areFavouriteEditIconsDisplayed() {

        List<WebElement> icons = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(favouriteEditIcons));

        for (WebElement icon : icons) {
            if (!icon.isDisplayed()) {
                return false;
            }
        }

        return true;
    }

    public void tapFavouriteCardEditIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(favouriteCardEditIcon)).click();
    }

    public boolean isRenameOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(renameOption))
                .isDisplayed();
    }

    public void tapRenameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(renameOption)).click();
    }

    public void enterFavouriteName(String name) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(favouriteNameField));

        field.clear();
        field.sendKeys(name);
    }

    public void tapSaveFavourite() {
        wait.until(ExpectedConditions.elementToBeClickable(saveFavouriteButton)).click();
    }

    public String getFavouriteName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(favouriteName))
                .getAttribute("label");
    }

    public boolean isFavouriteRemoved() {
        return driver.findElements(favouriteName).isEmpty();
    }
//    public boolean isFavouriteAddressUpdated(String location) {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(favouriteAddress))
//                .getAttribute("label")
//                .contains(location);
//    }
//
//    public boolean isRenameFavouriteScreenDisplayed() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(renameScreenTitle))
//                .isDisplayed();
//    }

    public String getFavouriteNameFieldText() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(favouriteNameField))
                .getAttribute("value");
    }

    public void clearFavouriteName() {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(favouriteNameField));

        field.clear();
    }

//    public boolean isSaveFavouriteButtonEnabled() {
//
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(saveFavouriteButton))
//                .isEnabled();
//    }
//
//    public boolean isMinimumCharacterErrorDisplayed() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(minimumCharacterError))
//                .isDisplayed();
//    }
//
//    public boolean isMaximumCharacterErrorDisplayed() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(maximumCharacterError))
//                .isDisplayed();
//    }
//
//    public boolean isSpecialCharacterValidationDisplayed() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(specialCharacterError))
//                .isDisplayed();
//    }
//
//    public void tapRenameCloseIcon() {
//        wait.until(ExpectedConditions.elementToBeClickable(renameCloseIcon)).click();
//    }
//    public void renameFavourite(String name) {
//        tapFavouriteCardEditIcon();
//        tapRenameOption();
//        enterFavouriteName(name);
//        tapSaveFavourite();
//    }

    public boolean isNetworkErrorDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(networkError))
                .isDisplayed();
    }

    public boolean isModifyLocationScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modifyLocationScreen))
                .isDisplayed();
    }

    public String getModifyLocationPlaceholder() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modifySearchField))
                .getAttribute("label");
    }

    public boolean isSearchResultsDisplayed() {
        return !driver.findElements(searchResults).isEmpty();
    }

    public void selectFirstSearchResult() {
        wait.until(ExpectedConditions.elementToBeClickable(searchResults)).click();
    }

    public void tapUseCurrentLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(useCurrentLocation)).click();
    }

    public boolean isCurrentLocationApplied() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(currentLocationCard))
                .isDisplayed();
    }

    public boolean areRecentLocationsDisplayed() {
        return !driver.findElements(recentLocations).isEmpty();
    }

//    public void selectRecentLocation() {
//        driver.findElements(recentLocations).get(0).click();
//    }

//    public boolean isFavouriteLocationUpdatedFromRecents() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(favouriteAddress))
//                .isDisplayed();
//    }


    public boolean isNoResultsMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(noResultsMessage))
                .isDisplayed();
    }
    public boolean isLocationPermissionErrorDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locationPermissionError))
                .isDisplayed();
    }

    public boolean isHomeModifyLocationScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeModifyLocationScreen))
                .isDisplayed();
    }

    public boolean isWorkModifyLocationScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workModifyLocationScreen))
                .isDisplayed();
    }

    public boolean isCurrentLocationAppliedToHome() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeCardText))
                .isDisplayed();
    }

    public boolean isCurrentLocationAppliedToWork() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workCardText))
                .isDisplayed();
    }
    public void tapChooseOnMap() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseOnMap)).click();
    }

    public boolean isMapScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mapScreen)).isDisplayed();
    }

    public void tapSaveLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(saveLocationButton)).click();
    }

    public void tapCancelButton() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
    }

    public boolean isHomePinDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homePinIcon)).isDisplayed();
    }

    public boolean isWorkPinDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workPinIcon)).isDisplayed();
    }

    public boolean isFavouritePinDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(favouritePinIcon)).isDisplayed();
    }

    public boolean isHomeCardUpdated() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeCard)).isDisplayed();
    }

    public boolean isWorkCardUpdated() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workCard)).isDisplayed();
    }

    public boolean isAddFavouriteIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addFavouriteIcon)).isDisplayed();
    }
    public void tapAddFavourite() {
        wait.until(ExpectedConditions.elementToBeClickable(addFavouriteIcon)).click();
    }

    public boolean isFavouriteAdded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(filledFavouriteIcon)).isDisplayed();
    }

    public boolean isDuplicateFavouriteMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(alreadyFavouriteToast)).isDisplayed();
    }

    public boolean isFavouriteLimitMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(favouriteLimitToast)).isDisplayed();
    }

    public boolean isFavouritePresent() {
        return !driver.findElements(filledFavouriteIcon).isEmpty();
    }

    public void removeFavourite() {
        wait.until(ExpectedConditions.elementToBeClickable(filledFavouriteIcon)).click();
    }

    public boolean isFavRemoved() {
        return !driver.findElements(filledFavouriteIcon).isEmpty() == false;
    }

    public boolean isNoInternetMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(noInternetMessage)).isDisplayed();
    }

    public boolean isServerErrorDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(serverErrorMessage)).isDisplayed();
    }

    public void tapOnNavigationIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(navigationIcon)).click();
    }

    public boolean isIncognitoIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoIcon)).isDisplayed();
    }

    public String getIncognitoTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoTitle)).getText();
    }

    public String getIncognitoDescription() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoDescription)).getText();
    }

    public boolean isTurnOffButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(turnOffButton)).isDisplayed();
    }

    public boolean isCloseIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoCloseIcon)).isDisplayed();
    }
    public void tapOnCloseIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(closeIcon)).click();
    }

    public boolean isBottomSheetClosed() {
        return driver.findElements(navigationBottomSheet).isEmpty();
    }

    public void tapTurnOffButton() {
        wait.until(ExpectedConditions.elementToBeClickable(turnOffButton)).click();
    }

    public boolean isLocationUnavailableBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locationUnavailableTitle)).isDisplayed();
    }

    public boolean isLocationUnavailableIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locationUnavailableIcon)).isDisplayed();
    }

    public String getLocationUnavailableTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locationUnavailableTitle)).getText();
    }

    public String getLocationUnavailableDescription() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locationUnavailableDescription)).getText();
    }

    public boolean isLocationUnavailableCloseButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locationUnavailableClose)).isDisplayed();
    }

    public void tapLocationUnavailableClose() {
        wait.until(ExpectedConditions.elementToBeClickable(locationUnavailableClose)).click();
    }

    public boolean isHomeScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeScreen)).isDisplayed();
    }




}

