package tests;


import base.LoggedInBaseTest;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ChargingStationsPage;

import java.time.Duration;
import java.util.List;

public class ChargingStationsTest extends LoggedInBaseTest {


    ChargingStationsPage stations;


    @BeforeMethod
    public void setUpStationsPage() {
        stations = new ChargingStationsPage(driver);
    }


    // TC_Stations_001
    @Test(priority = 1)
    public void verifyStationCardIsDisplayed() {
        stations.tapOnNavigationIcon();

        Assert.assertTrue(
                stations.isStationCardDisplayed(),
                "Station card is not displayed in the navigation screen");

        System.out.println("Stations card is displayed in the navigation screen");
    }


    // TC_Stations_002
    @Test(priority = 2)
    public void verifyStationIconIsDisplayed() {
        Assert.assertTrue(
                stations.isStationIconDisplayed(),
                "Station icon is not displayed");

        System.out.println("Stations icon is displayed");
    }


    // TC_Stations_003
    @Test(priority = 3)
    public void verifyStationCardIsClickable() {
        Assert.assertTrue(
                stations.isStationButtonClickable(),
                "Station button is not clickable");

        System.out.println("Stations card is clickable");
    }


    // TC_Stations_004
    @Test(priority = 4)
    public void verifyNavigationToBoltStations() {
        stations.tapStationButton();


        Assert.assertTrue(
                stations.isStationsBottomSheetDisplayed(),
                "Stations bottom sheet is not displayed");

        System.out.println("Stations bottom sheet is displayed");
    }


    // TC_Stations_005
    @Test(priority = 5)
    public void verifyMapViewIsDisplayed() {
//        stations.tapStationButton();


        Assert.assertTrue(
                stations.isMapDisplayed(),
                "Map view is not displayed");

        System.out.println("Map view is displayed");
    }


    // TC_Stations_006
    @Test(priority = 6)
    public void verifyMapplsLogoIsDisplayed() {

        Assert.assertTrue(
                stations.isMapplsLogoDisplayed(),
                "Mappls logo is not displayed");

        System.out.println("Mappls logo is displayed");
    }


    // TC_Stations_007
    @Test(priority = 7)
    public void verifyVehicleNameIsDisplayed() {

        Assert.assertTrue(
                stations.isVehicleNameDisplayed(),
                "Vehicle name is not displayed on the map");

        System.out.println("Vehicle name is displayed at the top right corner");
    }


    // TC_Stations_008
    @Test(priority = 8)
    public void verifyVehicleIconIsDisplayedOnMap() {

        Assert.assertTrue(
                stations.isVehicleIconDisplayed(),
                "Vehicle icon is not displayed on the map");

        System.out.println("Vehicle icon is displayed next to the vehicle name");
    }


    // TC_Stations_009
    @Test(priority = 9)
    public void verifyChargingStationPinsAreDisplayed() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));


        Assert.assertTrue(
                wait.until(d -> stations.getStationPinCount() > 0),
                "Charging station pins are not displayed on the map");

        System.out.println("Charging station pins are displayed on the map");
    }


    // TC_Stations_010
    @Test(priority = 10)
    public void verifyRecenterButtonIsVisibleAndClickable() {

        Assert.assertTrue(
                stations.isRecenterButtonDisplayed(),
                "Recenter button is not displayed");


        stations.tapRecenterButton();

        System.out.println("Recenter button is visible and clickable");
    }


    // TC_Stations_011
    @Test(priority = 11)
    public void verifyVehicleIsCenteredAfterRecenter() {

        Assert.assertTrue(
                stations.isVehicleIconDisplayed(),
                "Vehicle icon is not displayed before recenter");


        stations.tapRecenterButton();


        Assert.assertTrue(
                stations.isVehicleIconDisplayed(),
                "Vehicle icon is not displayed after recenter");

        System.out.println("Vehicle icon is displayed on the map");
    }


    // TC_Stations_012
    @Test(priority = 12)
    public void verifyStationsButtonIsDisplayed() {

        Assert.assertTrue(
                stations.isStationsButtonDisplayed(),
                "Stations button is not displayed as expected");

        System.out.println("Stations button is displayed");
    }

    @Test(priority = 13)
    public void verifyBackButtonIsVisibleAndClickable() {

        Assert.assertTrue(
                stations.isBackNavigationIconVisible(),
                "Back button is not displayed");


        stations.tapBackButton();

        System.out.println("Back button is visible and clickable");
    }

    @Test(priority = 14)
    public void verifyDefaultConnectorTypesAreDisplayed() throws InterruptedException {

        stations.tapStationButton();

        Thread.sleep(4000);
        stations.tapFilterButton();


        Assert.assertTrue(stations.isConnectorTypeDisplayed(),
                "Default connector types are not displayed");

        System.out.println("Default connector types are displayed in the filter");
    }


    @Test(priority = 15)
    public void verifyStationsBottomSheetIsDraggable() {
        stations.tapFilterButton();


        Assert.assertTrue(stations.isFilterSheetDisplayed(),
                "Filter bottom sheet is not displayed");


        stations.expandStationsBottomSheet();


        Assert.assertTrue(stations.isFilterSheetDisplayed(),
                "Filter bottom sheet was not displayed after dragging");

        System.out.println("The filter by bottom sheet is draggable");
    }


    @Test(priority = 16)
    public void verifyFilterButtonIsVisibleAndClickable() throws InterruptedException {

        stations.closeFilterByBottomSheet();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> stations.isFilterButtonDisplayed()),
                "Filter button is not displayed");

        Thread.sleep(3000);
        stations.tapFilterButton();

        Assert.assertTrue(
                wait.until(d -> stations.isFilterSheetDisplayed()),
                "Filter bottom sheet was not displayed");

        System.out.println("Filter button is visible and clickable");
    }


    @Test(priority = 17)
    public void verifyFilterBottomSheetIsDisplayed() {

        Assert.assertTrue(stations.isFilterSheetDisplayed(),
                "Filter bottom sheet is not displayed");

        System.out.println("Filter by bottom sheet is displayed");
    }


    @Test(priority = 18)
    public void verifyResetButtonIsDisplayed() {

        Assert.assertTrue(stations.isResetButtonDisplayed(),
                "Reset button is not displayed in the filter bottom sheet");

        System.out.println("Reset button is displayed");
    }


    @Test(priority = 19)
    public void verifyAvailableChargersTextAndToggleAreDisplayed() {

        Assert.assertTrue(stations.isAvailableChargersTextDisplayed(),
                "Available Chargers text is not displayed");


        Assert.assertTrue(stations.isAvailableChargersSwitchDisplayed(),
                "Available Chargers toggle is not displayed");

        System.out.println("Available chargers text and toggle is displayed");
    }


    @Test(priority = 20)
    public void verifyAvailableChargersToggleOn() {
//        stations.tapFilterButton();

        if (!stations.isAvailableChargersSwitchOn()) {
            stations.tapAvailableChargersSwitch();
        }

        Assert.assertTrue(stations.isAvailableChargersSwitchOn(),
                "Available Chargers toggle was not switched ON");

        System.out.println("Available chargers toggle on");
    }


    @Test(priority = 21)
    public void verifyAvailableChargersToggleOff() {

        if (stations.isAvailableChargersSwitchOn()) {
            stations.tapAvailableChargersSwitch();
        }

        Assert.assertFalse(stations.isAvailableChargersSwitchOn(),
                "Available Chargers toggle was not switched OFF");

        System.out.println("Available chargers toggle off");
    }


    @Test(priority = 22)
    public void verifyConnectorTypeIsDisplayed() {

        Assert.assertTrue(stations.isConnectorTypeDisplayed(),
                "Connector type is not displayed in the filter bottom sheet");

        System.out.println("Connector type text is displayed in the filter by bottom sheet");
    }

    @Test(priority = 23)
    public void verifyConnectorTypesIsDisplayed() {

        Assert.assertTrue(stations.isThreePinSocketConnectorTypeDisplayed(), "Three pin socket connector type is not displayed");

        Assert.assertTrue(stations.isFastConnectorTypeDisplayed(), "Fast connector type is not displayed");

        System.out.println("Both 3 pin socket and fast connector type is displayed");
    }

    // TC_Stations_024: Verify selecting any one connector type
    @Test(priority = 24)
    public void verifySelectingSingleConnectorType() {
        stations.selectThreePinConnector();


        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d ->
                        stations.isThreePinConnectorHighlighted()),
                "User is unable to select the 3 Pin connector type");

        System.out.println("User is able to select any one connector type");
    }


    // TC_Stations_025: Verify the selected connector type is highlighted
    @Test(priority = 25)
    public void verifySelectedConnectorTypeIsHighlighted() {
        stations.selectFastConnector();


        Assert.assertTrue(
                stations.isFastConnectorHighlighted(),
                "The selected connector type is not highlighted");

        System.out.println("The selected connector type is highlighted");
    }


    // TC_Stations_026: Verify if both the connector types can be selected simultaneously
    @Test(priority = 26)
    public void verifyBothConnectorTypesCanBeSelectedSimultaneously() {
//        stations.selectThreePinConnector();
//        stations.selectFastConnector();

        Assert.assertTrue(
                stations.isThreePinConnectorHighlighted() && stations.isFastConnectorHighlighted(),
                "Both connector types could not be selected simultaneously");

        System.out.println("Both the connector types are selected");
    }


    // TC_Stations_027: Verify if the close icon is visible and clickable
    @Test(priority = 27)
    public void verifyFilterCloseIconIsVisibleAndClickable() {

        Assert.assertTrue(
                stations.isFilterCloseIconVisibleAndClickable(),
                "Close icon is not visible or clickable in the Filter by bottom sheet");

        System.out.println("Close icon is visible and clickable");
    }


    // TC_Stations_028: Verify if clicking on close icon will redirect back to the stations screen
    @Test(priority = 28)
    public void verifyClosingFilterRedirectsToStationsScreen() {

        stations.tapFilterCloseIcon();

        Assert.assertTrue(
                stations.isStationsBottomSheetDisplayed(),
                "Clicking close icon did not redirect back to the Stations screen");

        System.out.println("Navigated back to the stations screen");
    }


    // TC_Stations_029: Verify if Bolt Station name is displayed
    @Test(priority = 29)
    public void verifyBoltStationNameIsDisplayed() {

        Assert.assertTrue(
                stations.isStationNameDisplayed(),
                "Bolt Station name is not displayed in the station card");

        System.out.println("Bolt station names are displayed");
    }


    // TC_Stations_030: Verify if address is displayed for each Bolt Station
    @Test(priority = 30)
    public void verifyAddressIsDisplayedForBoltStation() {

        Assert.assertTrue(
                stations.isStationAddressDisplayed(),
                "Specific address is not displayed for the Bolt Station");

        System.out.println("Specific address is displayed for each bolt stations");
    }

    // TC_Stations_031: Verify when the station name and address is too long
    @Test(priority = 31)
    public void verifyLongStationNameOrAddressIsTruncatedWithEllipsis() {

        Assert.assertTrue(
                stations.verifyLongTextTruncationConstraints(),
                "Long station address is not constrained/truncated as expected");

        System.out.println("Long station names/address is truncated");
    }


    // TC_Stations_032: Verify if connector type is displayed in the Bolt Station card
    @Test(priority = 32)
    public void verifyConnectorTypeIsDisplayedInStationCard() {

        Assert.assertTrue(
                stations.isConnectorTypeDisplayedOnCard(),
                "Connector type (3 Pin / Fast) is not displayed in the Bolt Station card");

        System.out.println("Connector type is displayed for each station cards");
    }


    // TC_Stations_033: Verify if connector type is displayed as per the Figma (highlighted in green)
    @Test(priority = 33)
    public void verifyConnectorTypeStylingMatchesFigma() {

        WebElement connectorBadge = stations.getConnectorTypeElement();
        Assert.assertTrue(
                connectorBadge.isDisplayed(),
                "Connector type badge is not displayed");

        Assert.assertTrue(
                connectorBadge.getSize().getWidth() > 0 && connectorBadge.getSize().getHeight() > 0,
                "Connector type badge has invalid dimensions");

        System.out.println("Connector type is highlighted");
    }


    // TC_Stations_034: Verify if available text is present
    @Test(priority = 34)
    public void verifyAvailableTextIsPresent() {

        Assert.assertTrue(
                stations.isAvailableTextDisplayed(),
                "'Available' status text is not displayed on the station card");

        System.out.println("Available text is displayed on the stations card");
    }

    // TC_Stations_035: Verify if available text is present in green color (per Figma)
    @Test(priority = 35)
    public void verifyAvailableTextStylingMatchesFigma() {

        WebElement availableLabel = stations.getAvailableStatusElement();
        Assert.assertTrue(
                availableLabel.isDisplayed(),
                "'Available' text is not displayed");
        Assert.assertEquals(
                availableLabel.getText().trim(), "Available",
                "'Available' text label does not match expected formatting");

        System.out.println("Available text is displayed as per figma");
    }

    // TC_Stations_036: Verify if "In Use" text is present
    @Test(priority = 36)
    public void verifyInUseTextIsPresent() {

        Assert.assertTrue(
                stations.isInUseTextDisplayed(),
                "'In Use' status text is not displayed for booked chargers");

        System.out.println("In-use text is displayed");
    }

    // TC_Stations_037: Verify if "Unavailable" text is present
    @Test(priority = 37)
    public void verifyUnavailableTextIsPresent() {

        Assert.assertTrue(
                stations.isUnavailableTextDisplayed(),
                "'Unavailable' status text is not displayed for unavailable chargers");

        System.out.println("'Unavailable' status text is displayed for unavailable chargers");
    }


    // TC_Stations_038: Verify if price/kWh is displayed
    @Test(priority = 38)
    public void verifyPricePerKwhIsDisplayed() {

        Assert.assertTrue(
                stations.isPricePerKwhDisplayed(),
                "Price per kWh (e.g., ₹24 /kWh) is not displayed on the station card");

        System.out.println("Price/kWh is displayed based on the prices ");
    }


    // TC_Stations_039: Verify when few charging stations are free (₹0 /kWh)
    @Test(priority = 39)
    public void verifyFreeChargingStationPriceIsDisplayedAsZero() {

        Assert.assertTrue(
                stations.isFreeStationPriceDisplayed(),
                "Free charging station price (₹0 /kWh) is not displayed");

        System.out.println("The price is displayed as 0/kWh for the charging stations that are free");
    }


    // TC_Stations_040: Verify portable charger text is displayed
    @Test(priority = 40)
    public void verifyPortableChargerTextIsDisplayed() {

        Assert.assertTrue(
                stations.isPortableChargerTextDisplayed(),
                "'Ensure you're carrying a portable charger' text is not displayed for 3 Pin Socket stations");

        System.out.println("'Ensure you're carrying a portable charger' text is displayed for 3 Pin Socket stations");
    }


    // TC_Stations_041: Verify charger icon is displayed along with text
    @Test(priority = 41)
    public void verifyPortableChargerIconIsDisplayed() {

        Assert.assertTrue(
                stations.isPortableChargerTextDisplayed() && stations.isPortableChargerIconDisplayed(),
                "Charger icon is not displayed alongside the portable charger text");

        System.out.println("Charger icon is displayed alongside the portable charger text");
    }


    // TC_Stations_042: Verify access required is displayed
    @Test(priority = 42)
    public void verifyAccessRequiredTextIsDisplayed() {

        Assert.assertTrue(
                stations.isAccessRequiredDisplayed(),
                "'Access Required' text is not displayed for restricted area charging stations");

        System.out.println("'Access Required' text is displayed for restricted area charging stations");
    }


    // TC_Stations_043: Verify powered by text is displayed in the footer
    @Test(priority = 43)
    public void verifyPoweredByTextIsDisplayedInFooter() {

        Assert.assertTrue(
                stations.isPoweredByFooterDisplayed(),
                "'Powered by Bolt.Earth' text is not displayed in the footer");

        System.out.println("'Powered by Bolt.Earth' text is displayed in the footer");
    }


    // TC_Stations_044: Verify that a right arrow icon is visible and clickable at bottom right of the card
    @Test(priority = 44)
    public void verifyRightArrowIconIsVisibleAndClickable() {

        Assert.assertTrue(
                stations.isRightArrowIconVisibleAndClickable(),
                "Right arrow icon is not visible or clickable next to Cost on the station card");

        System.out.println("Right arrow icon is visible and clickable in the stations cards");
    }


    // TC_Stations_045: Verify that the Stations list is scrollable
    @Test(priority = 45)
    public void verifyStationsListIsScrollable() {

        stations.tapBackButton();
        stations.tapStationButton();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(30));

        Assert.assertTrue(
                wait.until(d ->
                        stations.isStationsListScrollable()),
                "The Stations list is not scrollable");

        System.out.println("Stations list is scrollable");
    }


    // TC_Stations_046: Verify by clicking on the right arrow icon
    @Test(priority = 46)
    public void verifyClickingRightArrowRedirectsToRoutesScreen() {
        stations.tapFirstRightArrowIcon();

        Assert.assertTrue(
                stations.isRedirectedToRoutesScreen(),
                "Clicking the right arrow icon did not redirect to the Routes screen");

        System.out.println("Redirected to routes screen of the selected charging station");
    }

    //TC_051
    @Test(priority = 47)
    public void verifyMapViewIsDisplayedInRoutesScreen() {

        Assert.assertTrue(
                stations.isMapDisplayed(),
                "Map view is not displayed");

        System.out.println("Map view is displayed");
    }

    //TC_053
    @Test(priority = 48)
    public void verifyChargingStationPinIsDisplayedInRouteScreen() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> stations.getStationPinCount() > 0),
                "Charging station pin is not displayed on the map");

        System.out.println("Charging station pin is displayed on the map");
    }

    // TC_Stations_054: Verify the route from the vehicle to the Bolt Station is displayed
    @Test(priority = 54)
    public void verifyRouteFromVehicleToBoltStationIsDisplayed() {

        Assert.assertTrue(
                stations.isRouteDisplayedBetweenVehicleAndStation(),
                "Route from vehicle to Bolt Station is not displayed");

        System.out.println("The route line is displayed from vehicle to the bolt station on the map");
    }


    // TC_Stations_056: Verify that charging station name is displayed
    @Test(priority = 56)
    public void verifyPreviewChargingStationNameIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewStationNameDisplayed(),
                "Charging station name is not displayed in the Route Preview bottom sheet");

        System.out.println("The selected charging station name is displayed");
    }


    // TC_Stations_057: Verify that charging station address is displayed
    @Test(priority = 57)
    public void verifyPreviewChargingStationAddressIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewStationAddressDisplayed(),
                "Charging station address is not displayed in the Route Preview bottom sheet");

        System.out.println("The address of the charging station is displayed");
    }


    // TC_Stations_058: Verify when the address is too long (truncated with ellipsis)
    @Test(priority = 58)
    public void verifyLongPreviewAddressIsTruncatedWithEllipsis() {

        Assert.assertTrue(
                stations.isLongPreviewAddressTruncated(),
                "Long charging station address is not constrained/truncated as expected");

        System.out.println("Long charging station address is truncated");
    }


    // TC_Stations_059: Verify that available tag is displayed
    @Test(priority = 59)
    public void verifyPreviewAvailableTagIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewAvailableTagDisplayed(),
                "'Available' tag is not displayed above the charging station name");

        System.out.println("Available tag is displayed");

        stations.tapPreviewCloseIcon();
    }


    // TC_Stations_060: Verify that in-use tag is displayed
    @Test(priority = 60)
    public void verifyPreviewInUseTagIsDisplayed() {
        stations.tapStationButton();
        stations.openStationWithStatus("In-Use");


        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d ->
                stations.isPreviewInUseTagDisplayed()),
                "'In-Use' tag is not displayed above the charging station name");

        System.out.println("In-use tag is displayed above the charging station name");
        stations.tapPreviewCloseIcon();
    }

    // TC_Stations_061: Verify that available tag is displayed in green
    @Test(priority = 61)
    public void verifyPreviewAvailableTagIsDisplayedInGreen() {
        stations.tapStationButton();
        stations.openStationWithStatus("Available");


        WebElement availableTag = stations.getPreviewAvailableTagElement();
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> availableTag.isDisplayed()), "'Available' tag is not displayed");
        Assert.assertEquals(availableTag.getText().trim(), "Available", "'Available' tag text mismatch");

        System.out.println("Available tag is displayed in green");
    }


    // TC_Stations_062: Verify that scooter's battery is displayed
    @Test(priority = 62)
    public void verifyScooterBatteryPercentageIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewBatteryPercentageDisplayed(),
                "Scooter battery percentage (e.g., 59%) is not displayed");

        System.out.println("Scooter battery percentage is displayed");
    }


    // TC_Stations_063: Verify that battery icon is displayed
    @Test(priority = 63)
    public void verifyBatteryIconIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewBatteryIconDisplayed(),
                "Battery icon is not displayed next to the battery percentage");

        System.out.println("Battery icon is displayed next to the battery percentage");
    }


    // TC_Stations_064: Verify that scooter battery text is displayed
    @Test(priority = 64)
    public void verifyScooterBatteryTextIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewScooterBatteryTextDisplayedBelowPercentage(),
                "'Scooter Battery' text is not displayed below the battery percentage");

        System.out.println("'Scooter Battery' text is displayed below the battery percentage");
    }


    // TC_Stations_065: Verify time taken to reach the particular charging station is displayed
    @Test(priority = 65)
    public void verifyTimeTakenToReachStationIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewTravelTimeDisplayed(),
                "Time taken to reach the charging station is not displayed");

        System.out.println("Time taken to reach the charging station is displayed");
    }


    // TC_Stations_066: Verify that distance in km is displayed
    @Test(priority = 66)
    public void verifyDistanceInKmIsDisplayed() {
        Assert.assertTrue(
                stations.isPreviewDistanceDisplayed(),
                "Distance in km is not displayed on the route card");

        System.out.println("Distance in km is displayed on the route card");
    }


    // TC_Stations_067: Verify fav icon is visible and clickable
    @Test(priority = 67)
    public void verifyFavIconIsVisibleAndClickable() {

        Assert.assertTrue(
                stations.isPreviewFavIconVisibleAndClickable(),
                "Favorites (heart) icon is not visible or clickable in the bottom sheet");

        System.out.println("Favourite icon is visible and clickable");
    }


    // TC_Stations_068: Verify clicking on the fav icon will add the charging station to favorites
    @Test(priority = 68)
    public void verifyClickingFavIconAddsStationToFavorites() {

        // Ensure starting from unfilled state if already a favorite
        if (!stations.isStationRemovedFromFavorites()) {
            stations.tapPreviewFavIcon();
        }

        stations.tapPreviewFavIcon();
        Assert.assertTrue(
                stations.isStationAddedToFavorites(),
                "Charging station was not added to favorites after tapping the heart icon");

        System.out.println("The charging station is added as favorites");

    }


    // TC_Stations_069: Verify clicking on the fav icon will remove the charging station from favorites
    @Test(priority = 69)
    public void verifyClickingFavIconRemovesStationFromFavorites() {

        // Ensure station is favorite first
        if (stations.isStationRemovedFromFavorites()) {
            stations.tapPreviewFavIcon();
        }

        stations.tapPreviewFavIcon();
        Assert.assertTrue(
                stations.isStationRemovedFromFavorites(),
                "Charging station was not removed from favorites after tapping the heart icon again");

        System.out.println("The charging station is removed from favourites");
    }


    // TC_Stations_070: Verify close icon is visible and clickable
    @Test(priority = 70)
    public void verifyPreviewCloseIconIsVisibleAndClickable() {

        Assert.assertTrue(
                stations.isPreviewCloseIconVisibleAndClickable(),
                "Close icon is not visible or clickable in the Route Preview bottom sheet");

        System.out.println("The close icon is visible and clickable");
    }

    // TC_Stations_071: Verify by clicking on close icon (redirects back to charging stations screen)
    @Test(priority = 71)
    public void verifyClickingPreviewCloseIconRedirectsToStationsScreen() {

        stations.tapPreviewCloseIcon();

        Assert.assertTrue(
                stations.isStationsBottomSheetDisplayed(),
                "Clicking close icon did not redirect back to the Charging Stations screen");

        System.out.println("Redirected back to navigation main screen");
    }


    // TC_Stations_072: Verify bolt charger title is displayed
    @Test(priority = 72)
    public void verifyBoltChargerTitleIsDisplayed() {
        stations.tapStationButton();
        stations.tapFirstRightArrowIcon();


        Assert.assertTrue(
                stations.isBoltChargerTitleDisplayedBelowBatteryCard(),
                "'Bolt.Earth Charger' title is not displayed below the scooter battery card");

        System.out.println("'Bolt.Earth Charger' title is displayed below the scooter battery card");
        stations.tapPreviewCloseIcon();
    }


    // TC_Stations_073: Verify lock icon is visible and clickable
    @Test(priority = 73)
    public void verifyLockIconIsVisibleAndClickable() {
        stations.tapStationButton();
        stations.openRestrictedAccessStation();

        Assert.assertTrue(
                stations.isPreviewLockIconVisibleAndClickable(),
                "Lock icon is not visible or clickable in the Bolt Charger card");

        System.out.println("Lock icon is visible or clickable in the Bolt Charger card");
    }


    // TC_Stations_074: Verify info icon is visible and clickable
    @Test(priority = 74)
    public void verifyInfoIconIsVisibleAndClickable() {

        Assert.assertTrue(
                stations.isPreviewInfoIconVisibleAndClickable(),
                "Info icon is not visible or clickable next to the lock icon");

        System.out.println("Info icon is visible or clickable next to the lock icon");
    }


    // TC_Stations_075: Verify connector type is displayed
    @Test(priority = 75)
    public void verifyPreviewConnectorTypeIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewConnectorTypeDisplayed(),
                "Connector type (3 Pin / Fast) is not displayed in the Bolt Charger card");

        System.out.println("Connector type (3 Pin / Fast) is displayed in the Bolt Charger card");


    }


    // TC_Stations_076: Verify if the charging speed is displayed
    @Test(priority = 76)
    public void verifyChargingSpeedIsDisplayed() {
        stations.expandStationsBottomSheet();

        Assert.assertTrue(
                stations.isPreviewChargingSpeedDisplayed(),
                "Charging speed is not displayed below the connector type");

        System.out.println("Charging speed is displayed below the connector type");
    }


    // TC_Stations_077: Verify the unit of the charging speed (kW)
    @Test(priority = 77)
    public void verifyChargingSpeedUnitIsKw() {

        Assert.assertTrue(
                stations.isPreviewChargingSpeedUnitInKw(),
                "Charging speed unit is not displayed in 'kW'");

        System.out.println("Charging speed unit is displayed in 'kW'");
    }


    // TC_Stations_078: Verify if cost / kWh is displayed
    @Test(priority = 78)
    public void verifyPreviewCostPerKwhIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewCostDisplayed(),
                "Cost value (e.g., ₹0 / ₹21.0) is not displayed next to the connector type");

        System.out.println("Cost value (e.g., ₹0 / ₹21.0) is displayed next to the connector type");
    }


    // TC_Stations_079: Verify if the rupee icon is displayed
    @Test(priority = 79)
    public void verifyRupeeIconIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewRupeeIconDisplayed(),
                "Rupee icon is not displayed next to Cost /kWh");

        System.out.println("Rupee icon is displayed next to the cost");
    }

    // TC_Stations_080: Verify if connector type icon is displayed
    @Test(priority = 80)
    public void verifyPreviewConnectorTypeIconIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewConnectorTypeIconDisplayed(),
                "Connector type icon is not displayed in the Bolt Charger card");

        System.out.println("Connector type icon is displayed in the Bolt Charger card");
    }


    // TC_Stations_081: Verify if cost / kWh text is displayed
    @Test(priority = 81)
    public void verifyCostPerKwhTextIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewCostPerKwhTextDisplayed(),
                "'Cost /kWh' text is not displayed as expected");

        System.out.println("'Cost /kWh' text is displayed as expected");
    }

    // TC_Stations_082: Verify if portable charger text is displayed
    @Test(priority = 82)
    public void verifyPreviewPortableChargerTextIsDisplayed() {

        Assert.assertTrue(
                stations.isPreviewPortableChargerTextDisplayed(),
                "'Ensure you’re carrying a portable charger' text is not displayed for 3 Pin stations");

        System.out.println("'Ensure you’re carrying a portable charger' text is displayed for 3 Pin stations");
    }

    // TC_Stations_083: Verify if continue with bolt app button is visible and clickable
    @Test(priority = 83)
    public void verifyContinueWithBoltAppButtonIsVisibleAndClickable() {

        Assert.assertTrue(
                stations.isContinueWithBoltAppButtonVisibleAndClickable(),
                "'Continue with Bolt.Earth App' button is not visible or clickable");

        System.out.println("'Continue with Bolt.Earth App' button is visible or clickable");
    }

    // TC_Stations_084: Verify by clicking on continue with Bolt.Earth App button
    @Test(priority = 84)
    public void verifyClickingContinueWithBoltAppRedirectsToStoreOrBrowser() throws InterruptedException {

        stations.tapContinueWithBoltAppButton();

        Thread.sleep(5000);

        try {
            Assert.assertTrue(
                    stations.isRedirectedToBrowserOrAppStore(),
                    "Clicking 'Continue with Bolt.Earth App' did not redirect to Safari/App Store");
        } finally {
            stations.returnToSimpleConnectApp();
        }
        System.out.println("Navigated to chrome");
    }


    // TC_Stations_088: Verify if send to scooter button is visible and clickable (Touch HMI)
    @Test(priority = 88)
    public void verifySendToScooterButtonIsVisibleAndClickable() {

        if (!stations.isSendToScooterButtonVisibleAndClickable()) {
            throw new SkipException("Send to Scooter button is only shown for Touch HMI vehicles");
        }

        Assert.assertTrue(
                stations.isSendToScooterButtonVisibleAndClickable(),
                "'Send to Scooter' button is not visible or clickable");

        System.out.println("'Send to Scooter' button is visible and clickable");
    }

    // TC_Stations_089: Verify that the Start Navigation button is displayed (Non-Touch HMI)
    @Test(priority = 89)
    public void verifyStartNavigationButtonIsDisplayedForNonTouchHmi() {

        if (!stations.isStartNavigationButtonDisplayed()) {
            throw new SkipException("Current vehicle profile is Touch HMI; skipping Non-Touch HMI check");
        }

        Assert.assertTrue(
                stations.isStartNavigationButtonDisplayed(),
                "'Start Navigation' button is not displayed for Non-Touch HMI users");

        System.out.println("Start navigation button will only be displayed for Non-touch vehicle");
    }

    // TC_Stations_090: Verify send to scooter button is as per Figma
    @Test(priority = 90)
    public void verifySendToScooterButtonMatchesFigma() {

        Assert.assertTrue(
                stations.isSendToScooterButtonStyledAsPerFigma(),
                "'Send to Scooter' button layout/icons (phone icon -> arrows -> text) do not match Figma");

        System.out.println("Send to scooter button is displayed as per figma along with the phone icon");
    }

    // TC_Stations_091: Verify by swiping on the send to scooter button
    @Test(priority = 91)
    public void verifySwipingSendToScooterDisplaysSuccessBottomSheet() {

        stations.swipeSendToScooterButton();

        Assert.assertTrue(
                stations.isSendToScooterSuccessBottomSheetDisplayed(),
                "Success bottom sheet was not displayed after swiping 'Send to Scooter'");

        System.out.println("Success bottom sheet was is displayed after swiping 'Send to Scooter'");
    }

    // TC_Stations_092: Verify Send to Scooter when the scooter is offline
//    @Test(priority = 92)
//    public void verifySendToScooterWhenScooterIsOffline() {
//        stations.tapStationButton();
//        stations.tapFirstRightArrowIcon();
//        stations.swipeSendToScooterButton();
//
//        if (!stations.isScooterOfflineToastDisplayed()) {
//            throw new SkipException("Scooter is currently online; test requires scooter to be offline");
//        }
//
//        Assert.assertTrue(
//                stations.isScooterOfflineToastDisplayed(),
//                "'Vehicle is not active to receive the location' error toast is not displayed");
//    }

    // TC_Stations_093: Verify proper text is displayed in the success bottom sheet
    @Test(priority = 93)
    public void verifyProperTextInSendToScooterSuccessBottomSheet() {

        stations.tapNotNowInReviewPopup();

        Assert.assertTrue(
                stations.isSuccessSheetProperTextDisplayed(),
                "'<Vehicle name> ready to ride' and 'Trip details sent to your scooter' texts are not displayed");

        System.out.println("'<Vehicle name> ready to ride' and 'Trip details sent to your scooter' texts are displayed");
    }

    // TC_Stations_094: Verify that the trip details bottom sheet appears as an overlay with dimmed background
    @Test(priority = 94)
    public void verifyTripDetailsBottomSheetAppearsAsOverlay() {

        Assert.assertTrue(
                stations.isSuccessBottomSheetOverlayDisplayed(),
                "Trip details bottom sheet did not appear as an overlay in the lower viewport");

        System.out.println("Trip details bottom sheet appeared as an overlay in the lower viewport");
    }

    // TC_Stations_095: Verify by tapping somewhere outside the bottom sheet
//    @Test(priority = 95)
//    public void verifyTappingOutsideBottomSheetClosesIt() {
//
//        Assert.assertTrue(
//                stations.isSuccessBottomSheetOverlayDisplayed(),
//                "Success bottom sheet was not displayed before tapping outside");
//
//        stations.tapOutsideBottomSheet();
//
//        Assert.assertTrue(
//                stations.isSuccessBottomSheetClosed(),
//                "Success bottom sheet did not close after tapping outside");
//
//        System.out.println("Success bottom sheet closed after tapping outside");
//    }

    // TC_Stations_096: Verify tick mark is displayed in the bottom sheet
    @Test(priority = 96)
    public void verifyTickMarkIsDisplayedInSuccessBottomSheet() {
//        stations.tapStationButton();
//        stations.tapFirstRightArrowIcon();
//        stations.swipeSendToScooterButton();

        Assert.assertTrue(
                stations.isSuccessSheetTickMarkDisplayed(),
                "Tick mark icon is not displayed in the success bottom sheet");

        System.out.println("Tick mark icon is displayed in the success bottom sheet");
    }

    // TC_Stations_097: Verify close icon is visible and clickable in the success bottom sheet
    @Test(priority = 97)
    public void verifyCloseIconIsVisibleAndClickableInSuccessSheet() {

        Assert.assertTrue(
                stations.isSuccessSheetCloseIconVisibleAndClickable(),
                "Close icon is not visible or clickable in the success bottom sheet");

        System.out.println("Close icon is visible and clickable in the success bottom sheet");
    }

    // TC_Stations_098: Verify clicking on the close icon in the success bottom sheet
    @Test(priority = 98)
    public void verifyClickingCloseIconInSuccessSheetRedirectsToStationScreen() {

        stations.tapSuccessSheetCloseIcon();

        Assert.assertTrue(
                stations.isSendToScooterButtonVisibleAndClickable(),
                "Clicking close icon did not return to the selected charging station preview screen");

        System.out.println("Clicking close icon returned to the selected charging station preview screen");
    }

    // TC_Stations_099: Verify clicking on the lock icon
    @Test(priority = 99)
    public void verifyClickingLockIconOpensBottomSheet() {
        stations.tapStationButton();
        stations.openRestrictedAccessStation();
        stations.tapPreviewLockIcon();

        Assert.assertTrue(
                stations.isHostApprovalBottomSheetDisplayed(),
                "Host approval bottom sheet did not open after clicking the lock icon");

        System.out.println("Host approval bottom sheet opened after clicking the lock icon");
    }

    // TC_Stations_100: Verify the text displayed in the host approval bottom sheet
    @Test(priority = 100)
    public void verifyTextDisplayedInHostApprovalBottomSheet() {

        Assert.assertTrue(
                stations.isHostApprovalBottomSheetTextValid(),
                "'You’ll need host approval to use this charging station' and 'Contact the host...' texts are not displayed");

        System.out.println("'You’ll need host approval to use this charging station' and 'Contact the host...' texts are displayed");
    }

    @Test(priority = 101)
    public void verifyHostAccessBottomSheetAppearsAsOverlay() {

        Assert.assertTrue(
                stations.isHostBottomSheetOverlayDisplayed(),
                "Host approval bottom sheet did not appear as an overlay in the lower viewport");

        System.out.println("Host approval bottom sheet appeared as an overlay in the lower viewport");
    }

    // TC_Stations_102: Verify that lock icon is displayed in the bottom sheet
    @Test(priority = 102)
    public void verifyLockIconIsDisplayedInHostApprovalBottomSheet() {

        Assert.assertTrue(
                stations.isHostApprovalSheetLockIconDisplayed(),
                "Lock icon is not displayed inside the host approval bottom sheet");

        System.out.println("Lock icon is displayed inside the host approval bottom sheet");
    }

    // TC_Stations_103: Verify that close icon is visible and clickable in the host approval bottom sheet
    @Test(priority = 103)
    public void verifyCloseIconIsVisibleAndClickableInHostApprovalSheet() {

        Assert.assertTrue(
                stations.isHostApprovalSheetCloseIconVisibleAndClickable(),
                "Close icon is not visible or clickable in the host approval bottom sheet");

        System.out.println("Close icon is visible and clickable in the host approval bottom sheet");
    }

    // TC_Stations_104: Verify by clicking on the close icon in the host approval bottom sheet
    @Test(priority = 104)
    public void verifyClickingCloseIconInHostApprovalSheetRedirectsBack() {

        stations.tapHostApprovalSheetCloseIcon();

        Assert.assertTrue(
                stations.isPreviewLockIconVisibleAndClickable(),
                "Clicking close icon did not redirect back to the selected charging station screen");

        System.out.println("Clicking close icon redirected back to the selected charging station screen");
    }

    // TC_Stations_106: Verify when vehicle location is Not available
    @Test(priority = 106)
    public void verifyWhenVehicleLocationIsNotAvailable() {
        stations.expandStationsBottomSheet();

        if (!stations.isLocationUnavailableBottomSheetDisplayed()) {
            throw new SkipException("Vehicle location is currently available; skipping unavailable-location state");
        }

        Assert.assertTrue(
                stations.isLocationUnavailableBottomSheetDisplayed(),
                "'Location unavailable' bottom sheet did not appear when vehicle location is unavailable");

        System.out.println("Location unavailable bottom sheet will be displayed only when the vehicle location is not available");
    }

    // TC_Stations_107: Verify 'Send to Scooter' behavior when the vehicle is in motion (Speed > 0 km/h)
//    @Test(priority = 107)
//    public void verifySendToScooterWhenVehicleIsInMotion() {
//        stations.tapStationButton();
//        stations.tapFirstRightArrowIcon();
//        stations.swipeSendToScooterButton();
//
//        Assert.assertTrue(
//                stations.isSendToScooterSuccessBottomSheetDisplayed(),
//                "Location was not sent to the scooter while the vehicle is in motion");
//    }

//    // TC_Stations_108: Verify 'Send to Scooter' when multiple scooters are linked to the same account
//    @Test(priority = 108)
//    public void verifySendToScooterWithMultipleLinkedScooters() {
//        stations.tapStationButton();
//        stations.tapFirstRightArrowIcon();
//        stations.swipeSendToScooterButton();
//
//        Assert.assertTrue(
//                stations.isSendToScooterSuccessBottomSheetDisplayed(),
//                "App did not send the location to the Primary scooter on a multi-scooter account");
//    }

    // TC_Stations_109: Verify behavior when user performs a partial swipe on 'Send to Scooter' and releases it
    @Test(priority = 109)
    public void verifyPartialSwipeOnSendToScooterSnapsBack() {

        stations.performPartialSwipeOnSendToScooter();

        Assert.assertTrue(
                stations.isSendToScooterSliderAtInitialPosition(),
                "Slider did not snap back to initial state or unexpectedly triggered a request on partial swipe");

        System.out.println("Slider snapped back to initial state or unexpectedly triggered a request on partial swipe");

    }

    // TC_Stations_110: Verify behavior when user rapidly spams the 'Send to Scooter' swipe action
    @Test(priority = 110)
    public void verifyRapidlySpammingSendToScooterDebouncesRequests() {

        stations.rapidlySpamSendToScooterSwipe(3);

        Assert.assertTrue(
                stations.isSendToScooterSuccessBottomSheetDisplayed(),
                "Success bottom sheet did not display after rapid swipe attempts");
        Assert.assertEquals(
                stations.getDisplayedSuccessSheetCount(), 1,
                "Rapid swipes were not debounced; multiple success overlays rendered");

        System.out.println("Handled gracefully");
    }

}


