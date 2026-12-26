package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NearbyPage {
    IOSDriver driver;
    WebDriverWait wait;

    public NearbyPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By nearbyPlacesScreen = AppiumBy.accessibilityId("navigation_nearby_places_sheet");

    By nearbyCard = AppiumBy.accessibilityId("navigation_nearby_button");

    By nearbyIcon = AppiumBy.accessibilityId("NearbyIcon2");

    By nearbyText = AppiumBy.accessibilityId("Near by");

    By vehicleName = AppiumBy.accessibilityId("navigation_vehicle_name_label");

    By vehicleLocation = AppiumBy.accessibilityId("navigation_vehicle_address_label");

    By bottomNavigation = AppiumBy.accessibilityId("bottom_navigation_container");

    By nearbyPlacesHeader = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Nearby Places'");

    By restaurantsTab = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Restaurants'"
    );

    By chooseOnMapButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Choose on Map'");

    By nearbyBottomSheet = AppiumBy.iOSNsPredicateString(
            "name CONTAINS 'nearby' AND type == 'XCUIElementTypeOther'");

    By nearbyCategoryTabs = AppiumBy.accessibilityId("navigation_nearby_places_drag_handle");

    By navIcon = AppiumBy.accessibilityId("MapsBottomNav");

    By chooseOnMapCloseIcon = AppiumBy.accessibilityId("navigation_choose_on_map_close_button");

    By findTripBackBtn = AppiumBy.accessibilityId("navigation_search_back_button");

    By nearbyBottomSheetDragHandle = AppiumBy.iOSNsPredicateString(
            "name == 'navigation_nearby_places_drag_handle'"
    );
    By nearbyBackBtn = AppiumBy.accessibilityId("BackArrowWhite");

    By categoryIcons = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1"
    );

    By nearbyCategoryItem = AppiumBy.iOSNsPredicateString(
            "name BEGINSWITH 'navigation_nearby_category_'"
    );

    By nearbyPlaceItems = AppiumBy.iOSNsPredicateString(
            "name BEGINSWITH 'navigation_nearby_place_item_'"
    );

    By placeNames = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText'"
    );

    By placeDistances = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '[0-9]+(\\\\.[0-9]+)? (m|km)'"
    );

    By placeLocationIcons = AppiumBy.accessibilityId("LocationPinIconBlack");

    By loadMoreButton = AppiumBy.accessibilityId("Load more");


    // Routes screen locators
    By routesScreen = AppiumBy.accessibilityId("navigation_preview_screen");

    By destinationName = AppiumBy.xpath(
            "//*[@name='navigation_preview_destination_name_label']/XCUIElementTypeStaticText"
    );

    By destinationAddress = AppiumBy.xpath(
            "//*[@name='navigation_preview_destination_address_label']/XCUIElementTypeStaticText"
    );

    By batteryCard = AppiumBy.accessibilityId("navigation_preview_battery_card");

    By batteryIcon = AppiumBy.accessibilityId("ic_battery_default");

    By batteryPercentage = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '[0-9]+%'");

    By routeCard = AppiumBy.accessibilityId("navigation_preview_route_card");

    By estimatedTime = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'min'");

    By routeDistance = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'km'");

    By sendToScooter = AppiumBy.accessibilityId("navigation_preview_send_to_scooter_button");

    By phoneConnectedIcon = AppiumBy.accessibilityId("phoneConnectedIcon");

    By closeRoutesButton = AppiumBy.accessibilityId("CloseX");

    By confirmationMessage = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Trip details sent to'"
    );

    public By ratingNotNow = AppiumBy.accessibilityId("Not Now");

    By offlineErrorMessage = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Vehicle is not active to receive the location'");

    By anyPlace = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeOther' AND name BEGINSWITH 'navigation_nearby_place_item_' AND visible == 1"
    );

    public boolean isNearbyPlacesHeaderDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyPlacesHeader)).isDisplayed();
    }

    public boolean isRestaurantsTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(restaurantsTab)).isDisplayed();
    }

    public void tapRestaurantsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(restaurantsTab)).click();
    }

    public boolean isChooseOnMapDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chooseOnMapButton)).isDisplayed();
    }

    public void tapChooseOnMap() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseOnMapButton)).click();
    }

    public boolean isNearbyBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyBottomSheet)).isDisplayed();
    }

    public boolean areNearbyCategoryTabsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyCategoryTabs)).isDisplayed();
    }

    public void swipeCategoryTabs() {

        WebElement tabs = wait.until(
                ExpectedConditions.visibilityOfElementLocated(nearbyCategoryTabs)
        );

        Rectangle rect = tabs.getRect();

        int startX = rect.getX() + rect.getWidth() - 15;
        int endX = rect.getX() + 15;
        int centerY = rect.getY() + (rect.getHeight() / 2);

        driver.executeScript(
                "mobile: dragFromToForDuration",
                java.util.Map.of(
                        "fromX", startX,
                        "fromY", centerY,
                        "toX", endX,
                        "toY", centerY,
                        "duration", 1.0
                )
        );
    }
    public boolean isCategoryVisible(String category) {

        By categoryLocator = AppiumBy.iOSNsPredicateString(
                "type == 'XCUIElementTypeStaticText' AND label == '" + category + "' AND visible == 1"
        );

        return !driver.findElements(categoryLocator).isEmpty();
    }
    public boolean isCategorySelected(String category) {

        By categoryLocator = AppiumBy.iOSNsPredicateString(
                "label == '" + category + "' OR name == '" + category + "'"
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(categoryLocator)
        ).isDisplayed();
    }

    public boolean isNearbyPlacesScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyPlacesScreen)).isDisplayed();
    }

    public boolean isNearbyCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyCard)).isDisplayed();
    }

    public boolean isNearbyIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyIcon)).isDisplayed();
    }

    public boolean isNearbyTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyText)).isDisplayed();
    }

    public void tapNearbyCard() {
        wait.until(ExpectedConditions.elementToBeClickable(nearbyCard)).click();
    }

    public boolean isVehicleNameDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleName)).isDisplayed();
    }

    public boolean isVehicleLocationDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleLocation)).isDisplayed();
    }

    public String getVehicleName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleName)).getText();
    }

    public String getVehicleLocation() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleLocation)).getText();
    }
    public void tapOnNavigationIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(navIcon)).click();
    }
    public void closeChooseOnMapScreen() {
           wait.until(ExpectedConditions.visibilityOfElementLocated(chooseOnMapCloseIcon)).click();
    }
    public void tapFindTripBackBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(findTripBackBtn)).click();
    }

    public void dragNearbyBottomSheet() {

        var dragHandle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        nearbyBottomSheetDragHandle
                )
        );

        var rect = dragHandle.getRect();

        int startX = rect.getX() + rect.getWidth() / 2;
        int startY = rect.getY() + rect.getHeight() / 2;

        // Drag upwards from the actual handle
        int endY = startY - 300;

        driver.executeScript(
                "mobile: dragFromToForDuration",
                java.util.Map.of(
                        "fromX", startX,
                        "fromY", startY,
                        "toX", startX,
                        "toY", endY,
                        "duration", 1.0
                )
        );
    }
    public void scrollNearbyCategories(String direction) {

        int startX;
        int endX;
        int centerY = 225;

        if (direction.equalsIgnoreCase("right")) {
            startX = 40;
            endX = 360;
        } else {
            startX = 360;
            endX = 40;
        }

        driver.executeScript(
                "mobile: dragFromToForDuration",
                java.util.Map.of(
                        "fromX", startX,
                        "fromY", centerY,
                        "toX", endX,
                        "toY", centerY,
                        "duration", 0.6
                )
        );
    }
    public void tapNearbyBackBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nearbyBackBtn)).click();
    }
    public boolean areAllTheCategoryIconsDisplayed() {

        return !driver.findElements(categoryIcons).isEmpty();
    }

    public void tapNearbyCategory(String category) {

        String categoryName = category.replace(" ", "");

        By categoryLocator = AppiumBy.accessibilityId(
                "navigation_nearby_category_" + category
        );

        wait.until(ExpectedConditions.elementToBeClickable(categoryLocator)).click();
    }

    public boolean isCategoryIconDisplayed(String iconName) {

        By iconLocator = AppiumBy.iOSNsPredicateString(
                "type == 'XCUIElementTypeImage' AND name == '" + iconName + "' AND visible == 1"
        );

        return !driver.findElements(iconLocator).isEmpty();
    }

    public int getNearbyPlaceCount() {

        return driver.findElements(nearbyPlaceItems).size();
    }

    public String getFirstNearbyPlaceName() {

        WebElement firstPlace = driver.findElements(nearbyPlaceItems).get(0);

        return firstPlace.findElement(
                AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[1]")
        ).getText();
    }

    public boolean arePlaceNamesAndAddressesDisplayed() {

        for (WebElement place : driver.findElements(nearbyPlaceItems)) {

            java.util.List<WebElement> texts = place.findElements(
                    AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText")
            );

            if (texts.size() < 2) {
                return false;
            }

            if (texts.get(0).getText().isBlank()
                    || texts.get(texts.size() - 1).getText().isBlank()) {
                return false;
            }
        }

        return !driver.findElements(nearbyPlaceItems).isEmpty();
    }

    public boolean arePlaceDistancesDisplayed() {

        java.util.List<WebElement> distances = driver.findElements(placeDistances);

        return !distances.isEmpty()
                && distances.size() == getNearbyPlaceCount();
    }

    public boolean arePlacesSortedByDistance() {

        java.util.List<WebElement> distances = driver.findElements(placeDistances);

        if (distances.size() < 2) {
            return false;
        }

        double previousDistance = -1;

        for (WebElement element : distances) {

            String distanceText = element.getText().trim();

            double distance;

            if (distanceText.endsWith("km")) {
                distance = Double.parseDouble(
                        distanceText.replace("km", "").trim()
                ) * 1000;
            } else {
                distance = Double.parseDouble(
                        distanceText.replace("m", "").trim()
                );
            }

            if (distance < previousDistance) {
                return false;
            }

            previousDistance = distance;
        }

        return true;
    }

    public boolean arePlaceLocationIconsDisplayed() {

        int placeCount = getNearbyPlaceCount();
        int iconCount = driver.findElements(placeLocationIcons).size();

        return placeCount > 0 && iconCount >= placeCount;
    }

    public void tapLoadMore() {

        wait.until(ExpectedConditions.elementToBeClickable(loadMoreButton)).click();
    }

    public boolean isLoadMoreDisplayed() {

        java.util.List<WebElement> buttons =
                driver.findElements(loadMoreButton);

        return !buttons.isEmpty() && buttons.get(0).isDisplayed();
    }
    public void tapLoadMoreAndWaitForPlaces(int initialCount) {


        wait.until(ExpectedConditions.elementToBeClickable(loadMoreButton)).click();


        wait.until(driver -> getNearbyPlaceCount() > initialCount);
    }


    public boolean isLoadMoreHidden() {

        return !isLoadMoreDisplayed();
    }


    public String getFirstPlaceName() {


        WebElement firstPlace = driver.findElements(nearbyPlaceItems).get(0);


        java.util.List<WebElement> texts = firstPlace.findElements(
                AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText")
        );


        return texts.get(0).getText();
    }


    public int getFirstPlaceNameHeight() {


        WebElement firstPlace = driver.findElements(nearbyPlaceItems).get(0);


        java.util.List<WebElement> texts = firstPlace.findElements(
                AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText")
        );


        return texts.get(0).getRect().getHeight();
    }


    public String getFirstPlaceAddress() {


        WebElement firstPlace = driver.findElements(nearbyPlaceItems).get(0);


        java.util.List<WebElement> texts = firstPlace.findElements(
                AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText")
        );


        return texts.get(texts.size() - 1).getText();
    }


    public int getFirstPlaceAddressHeight() {


        WebElement firstPlace = driver.findElements(nearbyPlaceItems).get(0);


        java.util.List<WebElement> texts = firstPlace.findElements(
                AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText")
        );


        return texts.get(texts.size() - 1).getRect().getHeight();
    }
    public void scrollNearbyPlacesToBottom() {

        driver.executeScript(
                "mobile: dragFromToForDuration",
                java.util.Map.of(
                        "fromX", 200,
                        "fromY", 650,
                        "toX", 200,
                        "toY", 300,
                        "duration", 0.6
                )
        );
    }

    // Routes screen

    public boolean isRoutesScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(routesScreen)).isDisplayed();
    }

    public String getDestinationName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(destinationName)).getText();
    }

    public String getDestinationAddress() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(destinationAddress)).getText();
    }

    public boolean isDestinationNameDisplayed() {
        return !driver.findElements(destinationName).isEmpty();
    }

    public boolean isDestinationAddressDisplayed() {
        return !driver.findElements(destinationAddress).isEmpty();
    }

    public boolean isRouteCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(routeCard)).isDisplayed();
    }

    // SOC and battery

    public boolean isBatteryCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryCard)).isDisplayed();
    }

    public boolean isBatteryIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryIcon)).isDisplayed();
    }

    public boolean isBatteryPercentageDisplayed() {
        return !driver.findElements(batteryPercentage).isEmpty();
    }

    // Time and distance

    public boolean isEstimatedTimeDisplayed() {
        return !driver.findElements(estimatedTime).isEmpty();
    }

    public boolean isRouteDistanceDisplayed() {
        return !driver.findElements(routeDistance).isEmpty();
    }

    // Send to Scooter

    public boolean isSendToScooterDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooter)).isDisplayed();
    }

    public void slideSendToScooter() {

        WebElement phoneIcon = wait.until(
                ExpectedConditions.visibilityOfElementLocated(phoneConnectedIcon));

        var rect = phoneIcon.getRect();

        int startX = rect.getX() + rect.getWidth() / 2;
        int startY = rect.getY() + rect.getHeight() / 2;

        int endX = startX + 280;

        driver.executeScript(
                "mobile: dragFromToForDuration",
                java.util.Map.of(
                        "fromX", startX,
                        "fromY", startY,
                        "toX", endX,
                        "toY", startY,
                        "duration", 1.0
                )
        );
    }

    public boolean isConfirmationMessageDisplayed() {
        return !driver.findElements(confirmationMessage)
                .stream()
                .filter(WebElement::isDisplayed)
                .toList()
                .isEmpty();
    }

    public boolean isOfflineErrorDisplayed() {
        return !driver.findElements(offlineErrorMessage).isEmpty();
    }

    // Close

    public boolean isCloseRoutesButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(closeRoutesButton)).isDisplayed();
    }

    public void tapCloseRoutesButton() {
        wait.until(ExpectedConditions.elementToBeClickable(closeRoutesButton)).click();
    }
    public void selectAnyPlace() {
        WebElement place = wait.until(
                ExpectedConditions.elementToBeClickable(anyPlace)
        );
        place.click();
    }
    public void tapRatingNotNow() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ratingNotNow)).click();
    }

    public void partialSwipeSendToScooter() {

        WebElement phoneIcon = wait.until(
                ExpectedConditions.visibilityOfElementLocated(phoneConnectedIcon)
        );

        var rect = phoneIcon.getRect();

        int startX = rect.getX() + rect.getWidth() / 2;
        int startY = rect.getY() + rect.getHeight() / 2;

        int endX = startX + 60;

        driver.executeScript(
                "mobile: dragFromToForDuration",
                java.util.Map.of(
                        "fromX", startX,
                        "fromY", startY,
                        "toX", endX,
                        "toY", startY,
                        "duration", 0.6
                )
        );
    }















}
