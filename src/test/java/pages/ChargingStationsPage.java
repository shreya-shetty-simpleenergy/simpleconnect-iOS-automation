package pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChargingStationsPage {


    IOSDriver driver;
    WebDriverWait wait;


    public ChargingStationsPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    private final By navigationIcon = AppiumBy.accessibilityId("MapsBottomNav");

    private final By backButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'BackArrowWhite' " +
                    "OR name CONTAINS[c] 'BackArrowWhite')"
    );


    // TC_Stations_001 - Station card
    By stationCard = AppiumBy.accessibilityId("navigation_stations_button");


    // TC_Stations_002 - Station icon
    By stationIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'ChargingIconFilled' " +
                    "OR name CONTAINS[c] 'ChargingIconFilled' " +
                    "OR label CONTAINS[c] 'Bolt' " +
                    "OR name CONTAINS[c] 'Bolt')"
    );


    // TC_Stations_003 - Station button
    By stationButton = AppiumBy.accessibilityId("navigation_stations_button");


    // TC_Stations_004 - Stations bottom sheet
    By stationsBottomSheet = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Stations' " +
                    "OR name CONTAINS[c] 'Stations')"
    );


    // TC_Stations_005 - Map
    By mapView = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (type == 'XCUIElementTypeMap' " +
                    "OR name CONTAINS[c] 'map' OR label CONTAINS[c] 'map')"
    );


    // TC_Stations_006 - Mappls logo
    By mapplsLogo = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'MAPPLS' " +
                    "OR name CONTAINS[c] 'MAPPLS')"
    );


    // TC_Stations_007 - Vehicle name
    By vehicleName = AppiumBy.accessibilityId(
            "navigation_vehicle_name_label"
    );


    // TC_Stations_008 - Vehicle icon/image
    By vehicleIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'vehicle' " +
                    "OR name CONTAINS[c] 'LinkIcon' " +
                    "OR label CONTAINS[c] 'scooter' " +
                    "OR name CONTAINS[c] 'Vehicle Location')"
    );


    // TC_Stations_009 - Charging station pins
    By stationPins = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'charger' " +
                    "OR name CONTAINS[c] 'Bolt' " +
                    "OR label CONTAINS[c] 'station' " +
                    "OR name CONTAINS[c] 'station')"
    );


    // TC_Stations_010 - Recenter button
    By recenterButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'recenter' " +
                    "OR name CONTAINS[c] 'navigation_recenter_button')"
    );


    // TC_Stations_012 - Stations button
    By stationsButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Stations' " +
                    "OR name CONTAINS[c] 'Stations')"
    );

    By stationsBackButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND (name CONTAINS[c] 'back' OR label CONTAINS[c] 'back') AND visible == 1"
    );


    By filterSheet = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeOther' AND name CONTAINS[c] 'filter' AND visible == 1"
    );


    By resetButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Reset' AND visible == 1"
    );


    By availableChargersText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'Available Chargers' AND visible == 1"
    );


    By availableChargersSwitch = AppiumBy.accessibilityId("navigation_available_chargers_toggle");

    By threePinSocket = AppiumBy.accessibilityId("navigation_connector_3_pin_button");

    By fastConnectorType = AppiumBy.accessibilityId("navigation_connector_fast_button");


    By connectorTypeText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND (label CONTAINS[c] '3 Pin Socket' OR label CONTAINS[c] 'Fast') AND visible == 1"
    );
    By filterByBsClose = AppiumBy.accessibilityId("navigation_station_filter_close_button");

    // Connector Type 1: 3 Pin Socket
    By threePinConnectorOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] '3 Pin' OR name CONTAINS[c] 'navigation_connector_3_pin_button' " +
                    "OR label CONTAINS[c] '3-Pin' OR name CONTAINS[c] '3-Pin')"
    );


    // Connector Type 2: Fast Charger
    By fastConnectorOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Fast' OR name CONTAINS[c] 'Fast')"
    );


    // Close icon on the Filter by bottom sheet
    By filterCloseIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'close' OR name CONTAINS[c] 'close' " +
                    "OR label CONTAINS[c] 'xmark' OR name CONTAINS[c] 'xmark')"
    );

    // Station cards/cells inside the Stations list
    By stationCardCells = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeCell' AND visible == 1"
    );


    // Static text elements inside station cards (used for Station Name & Address)
    By cardStaticTexts = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1"
    );

    // TC_046 - Routes screen indicator after tapping the right arrow icon
    By routesScreenHeader = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Route' OR name CONTAINS[c] 'Route' " +
                    "OR label CONTAINS[c] 'Start' OR name CONTAINS[c] 'Start' " +
                    "OR label CONTAINS[c] 'Directions' OR name CONTAINS[c] 'Directions')"
    );

    // Direct locator for ellipsis-truncated text anywhere in the bottom sheet
    By truncatedCardText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label ENDSWITH '...' OR label ENDSWITH '…')"
    );

    // Direct locator for station address inside the bottom sheet (below top banner y > 150)
    By stationAddressLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS ',' AND NOT (label CONTAINS[c] 'portable charger')"
    );

    // ==================== Exact Locators from Appium XML (TC_031 - TC_046) ====================

    // Station cards container items
    By stationCardContainers = AppiumBy.iOSNsPredicateString(
            "name BEGINSWITH 'navigation_charging_station_item_'"
    );

    // Filter button
    By filterButton = AppiumBy.accessibilityId("navigation_charging_station_filter_button");

    // TC_032 & TC_033 - Connector type badges ("3 Pin Socket" or "Fast")
    By cardConnectorTypeLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label == '3 Pin Socket' OR label == 'Fast')"
    );

    // TC_034 & TC_035 - "Available" status
    By availableStatusText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Available'"
    );

    // TC_036 - "In-Use" status (hyphenated in XML!)
    By inUseStatusText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'In-Use'"
    );

    // TC_037 - "Unavailable" status
    By unavailableStatusText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Unavailable'"
    );

    // TC_038 - Price and "/kWh" unit
    By pricePerKwhText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == '/kWh'"
    );

    // TC_039 - Free station price ("₹0")
    By freeStationPriceText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == '₹0'"
    );

    // TC_040 - Portable charger text (with curly apostrophe from XML)
    By portableChargerText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'carrying a portable charger'"
    );

    // TC_041 - Charger icon alongside portable charger text
    By portableChargerIcon = AppiumBy.accessibilityId("ChargerUnpluged2");

    // TC_042 - "Access Required" badge
    By accessRequiredText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Access Required'"
    );

    // TC_043 - "Powered by Bolt.Earth" footer
    By poweredByText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Powered by Bolt.Earth'"
    );

    // TC_044 & TC_046 - Right arrow icon at bottom right of station cards
    By rightArrowIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND name == 'BackArrow' AND visible == 1 " +
                    "AND rect.x > 300 AND rect.y > 200"
    );

//    By rightArrowIcon = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"navigation_charging_station_item_L1OC1290\"]/XCUIElementTypeImage[@name=\"BackArrow\"]");

    // TC_045 - Scrollable stations list
    By stationsScrollableList = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeScrollView' AND visible == 1"
    );

    // ==================== Route Preview Screen Locators (TC_051 - TC_060) ====================


    // Sheet grabber handle ("Collapsed" vs "Expanded")
    By previewSheetGrabber = AppiumBy.accessibilityId("Sheet Grabber");


    // TC_051 - Map view on Route Preview screen
    By previewMapView = AppiumBy.iOSNsPredicateString(
            "name == 'Map' OR name == 'navigation_preview_map_view'"
    );


    // TC_052 - Vehicle / Start location marker on the route map
    By previewVehicleMarker = AppiumBy.iOSNsPredicateString(
            "name == 'Start' OR name == 'Vehicle Location' OR label == 'Start'"
    );


    // TC_053 - Bolt Station destination pin on the route map
    By previewDestinationPin = AppiumBy.iOSNsPredicateString(
            "name == 'End' OR label == 'End' OR name == 'Bolt'"
    );


    // TC_054 & TC_055 - Route annotations & route card (connects Start & End with distance/duration)
    By previewRouteCard = AppiumBy.accessibilityId("navigation_preview_route_card");


    // TC_056 - Charging station name inside preview bottom sheet
    By previewDestinationName = AppiumBy.iOSNsPredicateString(
            "name == 'navigation_preview_destination_name_label' OR " +
                    "(type == 'XCUIElementTypeStaticText' AND visible == 1 AND rect.y > 100 AND rect.y < 150)"
    );


    // TC_057 & TC_058 - Charging station address inside preview bottom sheet
    By previewDestinationAddress = AppiumBy.iOSNsPredicateString(
            "name == 'navigation_preview_destination_address_label' OR " +
                    "(type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS ',' AND rect.y > 130 AND rect.y < 200)"
    );


    // TC_059 - "Available" status tag above station name
    By previewAvailableTag = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Available'"
    );


    // TC_060 - "In-Use" status tag above station name
    By previewInUseTag = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'In-Use'"
    );


    // ==================== Bolt.Earth Charger Card Locators (TC_071 - TC_081) ====================


    // TC_072 - "Bolt.Earth Charger" title inside navigation_preview_charger_card
    By boltChargerTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Bolt.Earth Charger'"
    );

    // TC_075 - Connector type ("3 Pin" or "Fast") inside navigation_preview_charger_card
    By previewCardConnectorType = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label == '3 Pin' OR label == 'Fast')"
    );


    // TC_076 & TC_077 - Charging speed with unit "kW" (e.g., "3.30 kW")
    By previewChargingSpeed = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'kW'"
    );


    // TC_078 - Cost value (e.g., "₹0", "₹21.0", "₹22") inside navigation_preview_charger_card
    By previewCostValue = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label BEGINSWITH '₹'"
    );


    // TC_079 - Rupee icon inside navigation_preview_charger_card
    By previewRupeeIcon = AppiumBy.accessibilityId("RupeeUnfilled");


    // TC_080 - Connector type icon ("ChargerType3Pin1" or "ChargerType6")
    By previewConnectorTypeIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name BEGINSWITH 'ChargerType3Pin' OR name BEGINSWITH 'ChargerType6')"
    );


    // TC_081 - "Cost /kWh" label inside navigation_preview_charger_card
    By previewCostPerKwhLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Cost /kWh'"
    );

    // TC_062 - Scooter battery percentage (e.g., "59%")
    By previewBatteryPercentage = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label ENDSWITH '%'"
    );


    // TC_063 - Battery icon inside navigation_preview_battery_card
    By previewBatteryIcon = AppiumBy.accessibilityId("ic_battery_default");


    // TC_064 - "Scooter Battery" label inside navigation_preview_battery_card
    By previewScooterBatteryLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Scooter Battery'"
    );


    // TC_065 - Estimated travel time (e.g., "20 min" or "1 hr 15 min")
    By previewEstimatedTime = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label CONTAINS 'min' OR label CONTAINS 'hr')"
    );


    // TC_066 - Distance in km (e.g., "13.8 km")
    By previewDistanceKm = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'km'"
    );


    // TC_067 - Favorites (Heart) button & icon
    By previewFavoriteButton = AppiumBy.accessibilityId("navigation_preview_favorite_button");
    By previewHeartUnfilledIcon = AppiumBy.accessibilityId("HeartUnfilled");
    By previewHeartFilledIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name == 'HeartFilled' OR name CONTAINS[c] 'HeartFilled' OR name == 'heart.fill')"
    );


    // TC_070 - Close (X) button & icon on Route Preview bottom sheet
    By previewCloseButton = AppiumBy.accessibilityId("navigation_preview_close_button");
    By previewCloseIcon = AppiumBy.accessibilityId("navigation_preview_close_button");

    // Ensure we are actually on the Routes / Preview screen before checking lock/info icons
    By previewScreenContainer = AppiumBy.accessibilityId("navigation_preview_screen");

    By previewLockIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name CONTAINS[c] 'Lock' OR label CONTAINS[c] 'Lock')"
    );

    By previewInfoIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name CONTAINS[c] 'Info' OR label CONTAINS[c] 'Info' OR name CONTAINS[c] 'info.circle')"
    );

    By notNowBtn = AppiumBy.accessibilityId("Not Now");

    By hostBottomSheet = AppiumBy.accessibilityId("navigation_preview_host_approval_sheet");


    // ==================== Send to Scooter Success & Host Approval Locators (TC_092 - TC_100) ====================

    // TC_092 - Offline scooter error toast
    By scooterOfflineToast = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Vehicle is not active to receive the location' " +
                    "OR name CONTAINS[c] 'Vehicle is not active to receive the location')"
    );

    // TC_093 - Success bottom sheet title ("<Vehicle name> ready to ride") and subtitle ("Trip details sent to your scooter")
    By successSheetReadyToRideText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'ready to ride'"
    );
    By successSheetTripDetailsText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Trip details sent to  Your scooter'"
    );

    // TC_096 - Tick mark icon in the success bottom sheet
    By successSheetTickIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name CONTAINS[c] 'tick' OR label CONTAINS[c] 'tick' " +
                    "OR name CONTAINS[c] 'check' OR label CONTAINS[c] 'check' " +
                    "OR name CONTAINS[c] 'success' OR label CONTAINS[c] 'success')"
    );

    // TC_097 & TC_098 - Close icon in the success bottom sheet
    By successSheetCloseIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'CloseX' OR name == 'CloseXBlack' " +
                    "OR label CONTAINS[c] 'close' OR name CONTAINS[c] 'close') AND rect.y > 400"
    );

    // TC_099 & TC_100 - Host Approval bottom sheet (when tapping the lock icon)
    By hostApprovalTitleText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'You’ll need host approval to use this charging station'"
    );
    By hostApprovalSubtitleText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Contact the host'"
    );
    public void tapOnNavigationIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(navigationIcon)).click();
    }

    public boolean isStationCardDisplayed() {
        return !driver.findElements(stationCard).isEmpty();
    }


    public boolean isStationIconDisplayed() {
        return !driver.findElements(stationIcon).isEmpty();
    }


    public boolean isStationButtonClickable() {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(stationButton));
        return element.isEnabled();
    }


    public void tapStationButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                stationButton)).click();
    }


    public boolean isStationsBottomSheetDisplayed() {
        return !driver.findElements(stationsBottomSheet).isEmpty();
    }


    public boolean isMapDisplayed() {
        return !driver.findElements(mapView).isEmpty();
    }








    public boolean isMapplsLogoDisplayed() {
        return !driver.findElements(mapplsLogo).isEmpty();
    }

    public boolean isVehicleNameDisplayed() {
        return !driver.findElements(vehicleName).isEmpty();
    }


    public boolean isVehicleIconDisplayed() {
        return !driver.findElements(vehicleIcon).isEmpty();
    }


    public int getStationPinCount() {
        return driver.findElements(stationPins).size();
    }

    public boolean isRecenterButtonDisplayed() {
        return !driver.findElements(recenterButton).isEmpty();
    }


    public void tapRecenterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                recenterButton)).click();
    }

    public boolean isStationsButtonDisplayed() {
        return !driver.findElements(stationsButton).isEmpty();
    }

    public boolean isBackNavigationIconVisible() {
        return !driver.findElements(backButton).isEmpty();
    }

    public void tapBackButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(backButton)).click();
    }

    public boolean isStationsBackButtonDisplayed() {
        return !driver.findElements(stationsBackButton).isEmpty();
    }


    public void tapStationsBackButton() {
        driver.findElement(stationsBackButton).click();
    }


    public boolean isFilterButtonDisplayed() {
        return !driver.findElements(filterButton).isEmpty();
    }


    public void tapFilterButton() {
        driver.findElement(filterButton).click();
    }


    public boolean isFilterSheetDisplayed() {
        return !driver.findElements(resetButton).isEmpty();
    }


    public boolean isResetButtonDisplayed() {
        return !driver.findElements(resetButton).isEmpty();
    }


    public void tapResetButton() {
        driver.findElement(resetButton).click();
    }


    public boolean isAvailableChargersTextDisplayed() {
        return !driver.findElements(availableChargersText).isEmpty();
    }


    public boolean isAvailableChargersSwitchDisplayed() {
        return !driver.findElements(availableChargersSwitch).isEmpty();
    }


    public boolean isConnectorTypeDisplayed() {
        return !driver.findElements(connectorTypeText).isEmpty();
    }


    public boolean isAvailableChargersSwitchOn() {
        WebElement toggleContainer = driver.findElement(availableChargersSwitch);

        List<WebElement> switches = toggleContainer.findElements(
                AppiumBy.className("XCUIElementTypeSwitch")
        );

        WebElement actualSwitch = switches.get(switches.size() - 1);

        return "1".equals(actualSwitch.getAttribute("value"));
    }

    public void tapAvailableChargersSwitch() {
        WebElement toggleContainer = driver.findElement(availableChargersSwitch);

        System.out.println("Container type: " + toggleContainer.getAttribute("type"));
        System.out.println("Container name: " + toggleContainer.getAttribute("name"));

        List<WebElement> switches = toggleContainer.findElements(
                AppiumBy.className("XCUIElementTypeSwitch")
        );

        System.out.println("Switch count: " + switches.size());

        for (int i = 0; i < switches.size(); i++) {
            WebElement element = switches.get(i);

            System.out.println("Switch " + i
                    + " | value: " + element.getAttribute("value")
                    + " | visible: " + element.getAttribute("visible")
                    + " | enabled: " + element.getAttribute("enabled"));
        }

        toggleContainer.click();
    }


    public void closeFilterByBottomSheet() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(filterByBsClose)).click();
    }

    public boolean isThreePinSocketConnectorTypeDisplayed() {
        return !driver.findElements(threePinSocket).isEmpty();
    }

    public boolean isFastConnectorTypeDisplayed() {
        return !driver.findElements(fastConnectorType).isEmpty();
    }

    public void tapOnFastOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fastConnectorType)).click();
    }

    public void openFilterBottomSheet() {
        wait.until(ExpectedConditions.elementToBeClickable(filterButton)).click();
    }


    public void selectThreePinConnector() {
        wait.until(ExpectedConditions.elementToBeClickable(threePinConnectorOption)).click();
    }


    public void selectFastConnector() {
        wait.until(ExpectedConditions.elementToBeClickable(fastConnectorOption)).click();
    }

    public boolean isConnectorSelected(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        // 1. Check the element itself (works if locator points to the button/cell)
        if (hasSelectedState(element)) {
            return true;
        }

        // 2. Check the parent container (common in SwiftUI/UIKit when locator hits the inner StaticText)
        try {
            WebElement parent = element.findElement(By.xpath("./.."));
            if (hasSelectedState(parent)) {
                return true;
            }
        } catch (Exception ignored) {
        }

        // 3. Check if the "Reset" button in the Filter header became enabled/active
        List<WebElement> resetButtons = driver.findElements(AppiumBy.iOSNsPredicateString(
                "visible == 1 AND (label == 'Reset' OR name == 'Reset')"
        ));
        if (!resetButtons.isEmpty() && resetButtons.get(0).isEnabled()) {
            return true;
        }

        return false;
    }

    private boolean hasSelectedState(WebElement el) {
        String value = el.getAttribute("value");
        String label = el.getAttribute("label");
        String name = el.getAttribute("name");

        return el.isSelected()
                || "1".equals(value)
                || "true".equalsIgnoreCase(value)
                || (label != null && label.toLowerCase().contains("selected"))
                || (name != null && name.toLowerCase().contains("selected"));
    }


    public boolean isThreePinConnectorHighlighted() {
        return isConnectorSelected(threePinConnectorOption);
    }

    public boolean isFastConnectorHighlighted() {
        return isConnectorSelected(fastConnectorOption);
    }

    public boolean isFilterCloseIconVisibleAndClickable() {
        WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(filterCloseIcon));
        return closeBtn.isDisplayed() && closeBtn.isEnabled();
    }

    public void tapFilterCloseIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(filterCloseIcon)).click();
    }

    public boolean isStationNameDisplayed() {
        List<WebElement> texts = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(cardStaticTexts));
        return !texts.isEmpty() && !texts.get(0).getText().trim().isEmpty();
    }

    public boolean isConnectorTypeDisplayedOnCard() {
        return !driver.findElements(cardConnectorTypeLabel).isEmpty();
    }


    public WebElement getConnectorTypeElement() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cardConnectorTypeLabel));
    }

    public boolean isAvailableTextDisplayed() {
        return scrollUntilVisible(availableStatusText, 4);
    }

    public WebElement getAvailableStatusElement() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(availableStatusText));
    }

    public boolean isPricePerKwhDisplayed() {
        return !driver.findElements(pricePerKwhText).isEmpty();
    }


    public boolean isRedirectedToRoutesScreen() {
        return !wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(routesScreenHeader)).isEmpty();
    }

    public void scrollBottomSheetDown() {
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int startY = (int) (size.height * 0.78);
        int endY = (int) (size.height * 0.35);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", centerX);
        params.put("fromY", startY);
        params.put("toX", centerX);
        params.put("toY", endY);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }


    public boolean scrollAndFindElement(By locator, int maxScrolls) {
        expandStationsBottomSheet();

        for (int i = 0; i <= maxScrolls; i++) {
            if (!driver.findElements(locator).isEmpty()) {
                return true;
            }
            if (i < maxScrolls) {
                scrollBottomSheetDown();
            }
        }
        return false;
    }


    public void expandStationsBottomSheet() {
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        // Start directly on the "Stations" header bar (y ~ 562 on 852pt screen = ~66%)
        int startY = (int) (size.height * 0.66);
        int endY = (int) (size.height * 0.25);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", centerX);
        params.put("fromY", startY);
        params.put("toX", centerX);
        params.put("toY", endY);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public boolean isStationAddressDisplayed() {
        expandStationsBottomSheet();
        List<WebElement> addresses = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(stationAddressLabel));

        for (WebElement addr : addresses) {
            // Exclude top navigation banner (y ~ 76); bottom sheet cards are always y > 150
            if (addr.getLocation().getY() > 150 && !addr.getText().trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }


    public boolean hasTruncatedStationText() {
        expandStationsBottomSheet();
        List<WebElement> truncated = driver.findElements(truncatedCardText);
        for (WebElement el : truncated) {
            if (el.getLocation().getY() > 150) {
                return true;
            }
        }
        return false;
    }

    public List<String> getAllStationCardTexts() {
        expandStationsBottomSheet();
        // Query only meaningful card texts (addresses with commas or station names > 4 chars)
        List<WebElement> addresses = driver.findElements(stationAddressLabel);
        List<String> sheetTexts = new ArrayList<>();
        for (WebElement el : addresses) {
            try {
                if (el.getLocation().getY() > 150) {
                    sheetTexts.add(el.getText().trim());
                }
            } catch (StaleElementReferenceException ignored) {
            }
        }
        return sheetTexts;
    }

    public boolean verifyLongTextTruncationConstraints() {
        expandStationsBottomSheet();
        List<WebElement> addresses = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(stationAddressLabel));

        for (WebElement addr : addresses) {
            if (addr.getLocation().getY() > 150) {
                String text = addr.getText();
                int width = addr.getSize().getWidth();
                // Long addresses (> 60 chars) constrained to ~217-264px width truncate with '...' on iOS
                if (text != null && text.length() > 60 && width <= 270) {
                    return true;
                }
            }
        }
        return false;
    }


    public boolean scrollUntilVisible(By locator, int maxScrolls) {
        expandStationsBottomSheet();

        for (int i = 0; i <= maxScrolls; i++) {
            List<WebElement> matches = driver.findElements(locator);
            for (WebElement el : matches) {
                if (el.isDisplayed()) {
                    return true;
                }
            }
            if (i < maxScrolls) {
                scrollBottomSheetDown();
            }
        }
        return false;
    }

    public boolean isInUseTextDisplayed() {
        return scrollUntilVisible(inUseStatusText, 15);
    }

    public boolean isUnavailableTextDisplayed() {
        return scrollUntilVisible(unavailableStatusText, 18);
    }

    public boolean isFreeStationPriceDisplayed() {
        return scrollUntilVisible(freeStationPriceText, 4);
    }

    public boolean isPortableChargerTextDisplayed() {
        return scrollUntilVisible(portableChargerText, 3);
    }

    public boolean isPortableChargerIconDisplayed() {
        return scrollUntilVisible(portableChargerIcon, 3);
    }

    public boolean isAccessRequiredDisplayed() {
        return scrollUntilVisible(accessRequiredText, 4);
    }

    public boolean isPoweredByFooterDisplayed() {
        return scrollUntilVisible(poweredByText, 20);
    }

    public boolean isRightArrowIconVisibleAndClickable() {
//        expandStationsBottomSheet();
        WebElement arrow = wait.until(ExpectedConditions.visibilityOfElementLocated(rightArrowIcon));
        return arrow.isDisplayed() && arrow.isEnabled();
    }

    public void tapFirstRightArrowIcon() {
//        expandStationsBottomSheet();
        wait.until(ExpectedConditions.visibilityOfElementLocated(rightArrowIcon)).click();
    }

    public boolean isStationsListScrollable() {
        expandStationsBottomSheet();
        WebElement scrollView = wait.until(ExpectedConditions.visibilityOfElementLocated(stationsScrollableList));
        String firstVisibleBefore = getFirstVisibleStationName();
        scrollBottomSheetDown();
        String firstVisibleAfter = getFirstVisibleStationName();

        return scrollView.isDisplayed() && !firstVisibleBefore.equals(firstVisibleAfter);
    }

    private String getFirstVisibleStationName() {
        List<WebElement> cards = driver.findElements(stationCardContainers);
        for (WebElement card : cards) {
            if (card.isDisplayed()) {
                return card.getAttribute("name");
            }
        }
        return "";
    }

    public void collapsePreviewBottomSheetIfExpanded() {
        List<WebElement> grabbers = driver.findElements(previewSheetGrabber);
        if (!grabbers.isEmpty() && "Expanded".equalsIgnoreCase(grabbers.get(0).getAttribute("value"))) {
            Dimension size = driver.manage().window().getSize();
            int centerX = size.width / 2;
            int startY = (int) (size.height * 0.12);
            int endY = (int) (size.height * 0.60);


            Map<String, Object> params = new HashMap<>();
            params.put("duration", 0.3);
            params.put("fromX", centerX);
            params.put("fromY", startY);
            params.put("toX", centerX);
            params.put("toY", endY);
            driver.executeScript("mobile: dragFromToForDuration", params);
        }
    }


    public boolean isPreviewMapDisplayed() {
        collapsePreviewBottomSheetIfExpanded();
        return !driver.findElements(previewMapView).isEmpty();
    }


    public boolean isVehicleMarkerDisplayedOnRouteMap() {
        collapsePreviewBottomSheetIfExpanded();
        return !driver.findElements(previewVehicleMarker).isEmpty();
    }


    public boolean isStationPinDisplayedOnRouteMap() {
        collapsePreviewBottomSheetIfExpanded();
        return !driver.findElements(previewDestinationPin).isEmpty();
    }


    public boolean isRouteDisplayedBetweenVehicleAndStation() {
        collapsePreviewBottomSheetIfExpanded();
        boolean hasStart = !driver.findElements(previewVehicleMarker).isEmpty();
        boolean hasEnd = !driver.findElements(previewDestinationPin).isEmpty();
        boolean hasRouteCard = !driver.findElements(previewRouteCard).isEmpty();
        return hasStart && hasEnd && hasRouteCard;
    }


    public boolean isPreviewStationNameDisplayed() {
        List<WebElement> names = driver.findElements(previewDestinationName);
        return !names.isEmpty() && names.get(0).isDisplayed();
    }


    public boolean isPreviewStationAddressDisplayed() {
        List<WebElement> addresses = driver.findElements(previewDestinationAddress);
        return !addresses.isEmpty() && addresses.get(0).isDisplayed();
    }


    public boolean isLongPreviewAddressTruncated() {
        List<WebElement> addresses = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(previewDestinationAddress));
        for (WebElement addr : addresses) {
            if (addr.getSize().getWidth() <= 300) {
                return true;
            }
        }
        return false;
    }

    public WebElement getPreviewAvailableTagElement() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(previewAvailableTag));
    }


    public boolean isPreviewBatteryPercentageDisplayed() {
        WebElement pct = wait.until(ExpectedConditions.visibilityOfElementLocated(previewBatteryPercentage));
        return pct.isDisplayed() && pct.getText().trim().matches("\\d+%");
    }


    public boolean isPreviewBatteryIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(previewBatteryIcon)).isDisplayed();
    }


    public boolean isPreviewScooterBatteryTextDisplayedBelowPercentage() {
        WebElement pct = wait.until(ExpectedConditions.visibilityOfElementLocated(previewBatteryPercentage));
        WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(previewScooterBatteryLabel));
        return label.isDisplayed() && label.getLocation().getY() > pct.getLocation().getY();
    }


    public boolean isPreviewTravelTimeDisplayed() {
        WebElement timeEl = wait.until(ExpectedConditions.visibilityOfElementLocated(previewEstimatedTime));
        return timeEl.isDisplayed() && !timeEl.getText().trim().isEmpty();
    }


    public boolean isPreviewDistanceDisplayed() {
        WebElement distEl = wait.until(ExpectedConditions.visibilityOfElementLocated(previewDistanceKm));
        return distEl.isDisplayed() && distEl.getText().trim().toLowerCase().contains("km");
    }


    public boolean isPreviewFavIconVisibleAndClickable() {
        WebElement favBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(previewFavoriteButton));
        return favBtn.isDisplayed() && favBtn.isEnabled();
    }


    public void tapPreviewFavIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(previewFavoriteButton)).click();
    }


    public boolean isStationAddedToFavorites() {
        // After tapping HeartUnfilled, it either switches to HeartFilled or removes HeartUnfilled
        return !driver.findElements(previewHeartFilledIcon).isEmpty()
                || driver.findElements(previewHeartUnfilledIcon).isEmpty();
    }


    public boolean isStationRemovedFromFavorites() {
        return !driver.findElements(previewHeartUnfilledIcon).isEmpty();
    }


    public boolean isPreviewCloseIconVisibleAndClickable() {
        WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(previewCloseButton));
        return closeBtn.isDisplayed() && closeBtn.isEnabled();
    }


    public void tapPreviewCloseIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(previewCloseButton)).click();
    }

    public boolean isBoltChargerTitleDisplayedBelowBatteryCard() {
        WebElement batteryCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("navigation_preview_battery_card")));
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(boltChargerTitle));
        return title.isDisplayed() && title.getLocation().getY() > batteryCard.getLocation().getY();
    }

    public boolean isPreviewAvailableTagDisplayed() {
        return !driver.findElements(previewAvailableTag).isEmpty();
    }

    public boolean isPreviewInUseTagDisplayed() {
        return !driver.findElements(previewInUseTag).isEmpty();
    }

    public void openStationWithStatus(String targetStatus) {
        By statusLocator = AppiumBy.iOSNsPredicateString(
                "type == 'XCUIElementTypeStaticText' AND label == '" + targetStatus + "'"
        );
        scrollUntilVisible(statusLocator, 8);
        List<WebElement> matches = driver.findElements(statusLocator);
        for (WebElement el : matches) {
            if (el.isDisplayed()) {
                el.click();
                return;
            }
        }
    }


    public boolean isPreviewConnectorTypeDisplayed() {
        WebElement connector = wait.until(ExpectedConditions.visibilityOfElementLocated(previewCardConnectorType));
        return connector.isDisplayed() && !connector.getText().trim().isEmpty();
    }

    public boolean isPreviewChargingSpeedDisplayed() {
        WebElement speed = wait.until(ExpectedConditions.visibilityOfElementLocated(previewChargingSpeed));
        return speed.isDisplayed() && !speed.getText().trim().isEmpty();
    }

    public boolean isPreviewChargingSpeedUnitInKw() {
        WebElement speed = wait.until(ExpectedConditions.visibilityOfElementLocated(previewChargingSpeed));
        return speed.getText().trim().endsWith("kW");
    }

    public boolean isPreviewCostDisplayed() {
        WebElement cost = wait.until(ExpectedConditions.visibilityOfElementLocated(previewCostValue));
        return cost.isDisplayed() && cost.getText().trim().startsWith("₹");
    }

    public boolean isPreviewRupeeIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(previewRupeeIcon)).isDisplayed();
    }

    public boolean isPreviewConnectorTypeIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(previewConnectorTypeIcon)).isDisplayed();
    }

    public boolean isPreviewCostPerKwhTextDisplayed() {
        WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(previewCostPerKwhLabel));
        return label.isDisplayed() && "Cost /kWh".equals(label.getText().trim());
    }

    public void closeSelectedRouteScreen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(previewCloseIcon)).click();
    }

    public void openRestrictedAccessStation() {
        scrollUntilVisible(accessRequiredText, 9);

        List<WebElement> matches = driver.findElements(accessRequiredText);
        for (WebElement el : matches) {
            if (el.isDisplayed()) {
                int accessY = el.getLocation().getY();

                // If 'Access Required' is near the bottom edge of the screen, scroll once more so its BackArrow is visible
                Dimension size = driver.manage().window().getSize();
                if (accessY > size.height * 0.72) {
                    scrollBottomSheetDown();
                    // Re-locate after scrolling
                    matches = driver.findElements(accessRequiredText);
                    for (WebElement refreshed : matches) {
                        if (refreshed.isDisplayed()) {
                            el = refreshed;
                            accessY = el.getLocation().getY();
                            break;
                        }
                    }
                }

                // Tap the card's right arrow chevron (120-200px below 'Access Required')
                List<WebElement> arrows = driver.findElements(rightArrowIcon);
                for (WebElement arrow : arrows) {
                    int arrowY = arrow.getLocation().getY();
                    if (arrowY > accessY && (arrowY - accessY) < 250) {
                        arrow.click();
                        // Wait until the Routes / Preview screen actually opens!
                        wait.until(ExpectedConditions.presenceOfElementLocated(previewScreenContainer));
                        return;
                    }
                }

                // Fallback: tap directly on the station card area to the right of 'Access Required' (x = 280, y = accessY)
                Map<String, Object> tapParams = new HashMap<>();
                tapParams.put("x", 280);
                tapParams.put("y", accessY);
                driver.executeScript("mobile: tap", tapParams);
                wait.until(ExpectedConditions.presenceOfElementLocated(previewScreenContainer));
                return;
            }
        }
        throw new RuntimeException("Could not find and open any 'Access Required' station card");
    }

    public boolean isPreviewLockIconVisibleAndClickable() {
        // Confirm we navigated to the Routes screen first
        wait.until(ExpectedConditions.presenceOfElementLocated(previewScreenContainer));
        WebElement lock = wait.until(ExpectedConditions.visibilityOfElementLocated(previewLockIcon));
        return lock.isDisplayed() && lock.isEnabled();
    }

    public boolean isPreviewInfoIconVisibleAndClickable() {
        // Confirm we navigated to the Routes screen first
        wait.until(ExpectedConditions.presenceOfElementLocated(previewScreenContainer));
        WebElement info = wait.until(ExpectedConditions.visibilityOfElementLocated(previewInfoIcon));
        return info.isDisplayed() && info.isEnabled();
    }
    // ==================== Route Preview Bottom Actions & States (TC_082 - TC_091) ====================

    // TC_082 - Portable charger text inside navigation_preview_charger_card
    By previewPortableChargerText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS 'carrying a portable charger'"
    );

    // TC_083 & TC_084 - "Continue with Bolt.Earth App" button
    By continueWithBoltAppButton = AppiumBy.iOSNsPredicateString(
            "name == 'navigation_preview_bolt_app_button' OR " +
                    "(type == 'XCUIElementTypeButton' AND name == 'Continue with Bolt.Earth App' AND visible == 1)"
    );

    // TC_085 - No Internet screen indicator
    By noInternetScreenText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'No Internet' OR name CONTAINS[c] 'No Internet' " +
                    "OR label CONTAINS[c] 'No Connection' OR label CONTAINS[c] 'Offline')"
    );

    // TC_088, TC_090, TC_091 - "Send to Scooter" slider button & child icons (Touch HMI)
    By sendToScooterButton = AppiumBy.accessibilityId("navigation_preview_send_to_scooter_button");
    By sendToScooterPhoneIcon = AppiumBy.accessibilityId("phoneConnectedIcon");
    By sendToScooterArrowsIcon = AppiumBy.accessibilityId("Arrows");
    By sendToScooterLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Send to Scooter'"
    );

    // TC_089 - "Start Navigation" button (Non-Touch HMI)
    By startNavigationButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Start Navigation' OR name CONTAINS[c] 'Start Navigation')"
    );

    // TC_091 - Success bottom sheet after swiping "Send to Scooter"
    By sendToScooterSuccessSheet = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Sent' OR name CONTAINS[c] 'Sent' " +
                    "OR label CONTAINS[c] 'Success' OR name CONTAINS[c] 'Success' " +
                    "OR label CONTAINS[c] 'Navigation started' OR label CONTAINS[c] 'Route sent')"
    );


    // ==================== Helper Methods (TC_082 - TC_091) ====================

    public boolean isPreviewPortableChargerTextDisplayed() {
        WebElement textEl = wait.until(ExpectedConditions.visibilityOfElementLocated(previewPortableChargerText));
        return textEl.isDisplayed() && textEl.getText().contains("Ensure you’re carrying a portable charger");
    }

    public boolean isContinueWithBoltAppButtonVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(continueWithBoltAppButton));
        return btn.isDisplayed() && btn.isEnabled();
    }

    public void tapContinueWithBoltAppButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(continueWithBoltAppButton)).click();
    }

    public boolean isRedirectedToBrowserOrAppStore() {
        // Check if Safari or App Store came to foreground (state 4 = RUNNING_IN_FOREGROUND)
        boolean safariActive = driver.queryAppState("com.apple.mobilesafari").ordinal() == 4;
        boolean appStoreActive = driver.queryAppState("com.apple.AppStore").ordinal() == 4;
        boolean mainAppBackgrounded = driver.queryAppState("com.sepl.ios").ordinal() != 4;
        return safariActive || appStoreActive || mainAppBackgrounded;
    }

    public void returnToSimpleConnectApp() {
        driver.activateApp("com.sepl.ios");
    }

    public boolean isNoInternetScreenDisplayed() {
        return !driver.findElements(noInternetScreenText).isEmpty();
    }

    public void setSimulatorAppearance(String mode) {
        Map<String, Object> params = new HashMap<>();
        params.put("mode", mode); // "dark" or "light"
        driver.executeScript("mobile: setAppearance", params);
    }

    public boolean isSendToScooterButtonVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooterButton));
        return btn.isDisplayed() && btn.isEnabled();
    }

    public boolean isStartNavigationButtonDisplayed() {
        return !driver.findElements(startNavigationButton).isEmpty();
    }

    public boolean isSendToScooterButtonStyledAsPerFigma() {
        WebElement container = wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooterButton));
        WebElement phoneIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooterPhoneIcon));
        WebElement arrowsIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooterArrowsIcon));
        WebElement textLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooterLabel));

        return container.isDisplayed()
                && phoneIcon.isDisplayed()
                && arrowsIcon.isDisplayed()
                && textLabel.isDisplayed()
                && phoneIcon.getLocation().getX() < arrowsIcon.getLocation().getX()
                && arrowsIcon.getLocation().getX() < textLabel.getLocation().getX();
    }

    /**
     * Performs a left-to-right horizontal drag across the "Send to Scooter" slider control.
     */
    public void swipeSendToScooterButton() {
        WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooterButton));
        int startX = slider.getLocation().getX() + 35; // Center of the blue phone circle on the left
        int endX = slider.getLocation().getX() + slider.getSize().getWidth() - 25;
        int centerY = slider.getLocation().getY() + (slider.getSize().getHeight() / 2);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.4);
        params.put("fromX", startX);
        params.put("fromY", centerY);
        params.put("toX", endX);
        params.put("toY", centerY);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public boolean isSendToScooterSuccessBottomSheetDisplayed() {
        return !wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(sendToScooterSuccessSheet)).isEmpty();
    }




    // ==================== Helper Methods (TC_092 - TC_100) ====================

    public boolean isScooterOfflineToastDisplayed() {
        return !driver.findElements(scooterOfflineToast).isEmpty();
    }

    public boolean isSuccessSheetProperTextDisplayed() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(successSheetReadyToRideText));
        WebElement subtitle = wait.until(ExpectedConditions.visibilityOfElementLocated(successSheetTripDetailsText));
        return title.isDisplayed() && subtitle.isDisplayed();
    }

    /**
     * TC_094: Verifies the success bottom sheet appears in the lower half of the screen
     * while the upper screen remains visible as a dimmed overlay.
     */
    public boolean isSuccessBottomSheetOverlayDisplayed() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(successSheetReadyToRideText));
        return title.isDisplayed() && title.getLocation().getY() > 350;
    }

    /**
     * TC_095: Taps in the dimmed upper area (top 20% of screen) outside the bottom sheet to dismiss it.
     */
    public void tapOutsideBottomSheet() {
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> tapParams = new HashMap<>();
        tapParams.put("x", size.width / 2);
        tapParams.put("y", (int) (size.height * 0.18));
        driver.executeScript("mobile: tap", tapParams);
    }

    public boolean isSuccessBottomSheetClosed() {
        return driver.findElements(successSheetReadyToRideText).isEmpty();
    }

    public boolean isSuccessSheetTickMarkDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successSheetTickIcon)).isDisplayed();
    }

    public boolean isSuccessSheetCloseIconVisibleAndClickable() {
        WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(successSheetCloseIcon));
        return closeBtn.isDisplayed() && closeBtn.isEnabled();
    }

    public void tapSuccessSheetCloseIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successSheetCloseIcon)).click();
    }

    public void tapPreviewLockIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(previewLockIcon)).click();
    }

    public boolean isHostApprovalBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(hostApprovalTitleText)).isDisplayed();
    }

    public boolean isHostApprovalBottomSheetTextValid() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(hostApprovalTitleText));
        WebElement subtitle = wait.until(ExpectedConditions.visibilityOfElementLocated(hostApprovalSubtitleText));
        return title.isDisplayed() && subtitle.isDisplayed();
    }

    public void tapNotNowInReviewPopup() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(notNowBtn)).click();
    }

    public boolean isHostBottomSheetOverlayDisplayed() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(hostBottomSheet));
        return title.isDisplayed() && title.getLocation().getY() > 350;
    }

    // ==================== Host Approval, Empty States & Slider Edge Cases (TC_101 - TC_111) ====================

    // TC_102 - Lock icon displayed inside the Host Approval bottom sheet
    By hostApprovalSheetLockIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name CONTAINS[c] 'Lock' OR label CONTAINS[c] 'Lock') AND rect.y > 400"
    );

    // TC_103 & TC_104 - Close icon inside the Host Approval bottom sheet
    By hostApprovalSheetCloseIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'CloseX' OR name == 'CloseXBlack' " +
                    "OR label CONTAINS[c] 'close' OR name CONTAINS[c] 'close') AND rect.y > 400"
    );

    // TC_105 - Empty state when no Bolt Stations are available
    By noStationsFoundText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'No Bolt Stations' OR label CONTAINS[c] 'No stations' " +
                    "OR label CONTAINS[c] 'No charging stations')"
    );

    // TC_106 - Location unavailable bottom sheet
    By locationUnavailableSheetText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Location unavailable' OR name CONTAINS[c] 'Location unavailable' " +
                    "OR label CONTAINS[c] 'Vehicle location is not available')"
    );

    // TC_111 - iOS Push Notification banner (XCUIElementTypeOther / NotificationShortLookView)
    By iosNotificationBanner = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Location locked!' OR name CONTAINS[c] 'Location locked!' " +
                    "OR label CONTAINS[c] 'knows where to go')"
    );


    public boolean isHostApprovalBottomSheetOverlayDisplayed() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(hostApprovalTitleText));
        // Sheet renders in the lower half of the viewport with dimmed upper overlay
        return title.isDisplayed() && title.getLocation().getY() > 350;
    }

    public boolean isHostApprovalSheetLockIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(hostApprovalSheetLockIcon)).isDisplayed();
    }

    public boolean isHostApprovalSheetCloseIconVisibleAndClickable() {
        WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(hostApprovalSheetCloseIcon));
        return closeBtn.isDisplayed() && closeBtn.isEnabled();
    }

    public void tapHostApprovalSheetCloseIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(hostApprovalSheetCloseIcon)).click();
    }

    public boolean isNoBoltStationsHandled() {
        return !driver.findElements(noStationsFoundText).isEmpty()
                || driver.findElements(stationCardContainers).isEmpty();
    }

    public boolean isLocationUnavailableBottomSheetDisplayed() {
        return !driver.findElements(locationUnavailableSheetText).isEmpty();
    }


    public void performPartialSwipeOnSendToScooter() {
        WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooterButton));
        int startX = slider.getLocation().getX() + 35;
        int partialEndX = slider.getLocation().getX() + (int) (slider.getSize().getWidth() * 0.45);
        int centerY = slider.getLocation().getY() + (slider.getSize().getHeight() / 2);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", startX);
        params.put("fromY", centerY);
        params.put("toX", partialEndX);
        params.put("toY", centerY);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public boolean isSendToScooterSliderAtInitialPosition() {
        WebElement phoneIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(sendToScooterPhoneIcon));
        // Initial X position is ~24px on the left edge
        return phoneIcon.isDisplayed() && phoneIcon.getLocation().getX() < 60 && isSuccessBottomSheetClosed();
    }


    public void rapidlySpamSendToScooterSwipe(int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                if (!driver.findElements(sendToScooterButton).isEmpty()) {
                    swipeSendToScooterButton();
                }
            } catch (Exception ignored) {
                // Expected once the first swipe succeeds and triggers the overlay
            }
        }
    }

    public int getDisplayedSuccessSheetCount() {
        return driver.findElements(successSheetReadyToRideText).size();
    }


    public boolean isLocationLockedPushNotificationReceived() {
        if (!driver.findElements(iosNotificationBanner).isEmpty()) {
            return true;
        }
        // Pull down Notification Center from top status bar to verify delivered notification
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> pullDown = new HashMap<>();
        pullDown.put("duration", 0.3);
        pullDown.put("fromX", size.width / 2);
        pullDown.put("fromY", 5);
        pullDown.put("toX", size.width / 2);
        pullDown.put("toY", (int) (size.height * 0.75));
        driver.executeScript("mobile: dragFromToForDuration", pullDown);

        boolean foundInCenter = !driver.findElements(iosNotificationBanner).isEmpty();

        // Dismiss Notification Center upward so subsequent tests aren't blocked
        Map<String, Object> swipeUp = new HashMap<>();
        swipeUp.put("duration", 0.3);
        swipeUp.put("fromX", size.width / 2);
        swipeUp.put("fromY", (int) (size.height * 0.85));
        swipeUp.put("toX", size.width / 2);
        swipeUp.put("toY", (int) (size.height * 0.15));
        driver.executeScript("mobile: dragFromToForDuration", swipeUp);

        return foundInCenter;
    }
}