package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RideHistoryPage {

    private final IOSDriver driver;
    private final WebDriverWait wait;

    public RideHistoryPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ==================== Header Locators (TC_001 - TC_004) ====================

    By backButton = AppiumBy.accessibilityId("BackButton");
    By toolbarTitleContainer = AppiumBy.accessibilityId("trips_toolbar_title_label");
    By rideHistoryTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'RIDE HISTORY'"
    );
    By tripsScreenScrollView = AppiumBy.accessibilityId("trips_screen");

    // ==================== Ride Statistics Card (TC_005 - TC_009) ====================

    By statisticsCard = AppiumBy.accessibilityId("trips_statistics_card");
    By statisticsTitle = AppiumBy.accessibilityId("trips_statistics_title_label");
    By statisticsSubtitle = AppiumBy.accessibilityId("trips_statistics_subtitle_label");
    By statisticsPeriod = AppiumBy.accessibilityId("trips_statistics_period_label");
    By statisticsTopImage = AppiumBy.accessibilityId("TripsHistoryTopCard");
    By rideStatisticsScreenTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'RIDE STATISTICS'"
    );

    // ==================== Ride List & Cards (TC_010 - TC_040) ====================

    By dateSections = AppiumBy.iOSNsPredicateString(
            "name BEGINSWITH 'trips_date_section_'"
    );
    By rideCards = AppiumBy.iOSNsPredicateString(
            "name BEGINSWITH 'trips_ride_card_'"
    );
    By rideDistanceDurationText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '.*\\\\d+(\\\\.\\\\d+)?\\\\s*km,\\\\s*\\\\d+(min|hrs).*'"
    );
    By rideModePercentageText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '.*\\\\d+%'"
    );
    By forwardArrows = AppiumBy.accessibilityId("forwordArrow");
    By timestampLabels = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '.*\\\\d{1,2}:\\\\d{2}\\\\s*(AM|PM).*'"
    );
    By routeMapUnavailableTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Route map unavailable'"
    );
    By routeMapUnavailableSubtitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'Weak GPS or route not set up'"
    );
    By rideLimitMessage = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'You can access only up to your last 30 Rides'"
    );

    // ==================== Ride Details Locators (TC_044 - TC_107) ====================

    By rideDetailsTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'RIDE DETAILS'"
    );
    By distanceLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Distance'"
    );
    By durationLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Duration'"
    );
    By efficiencyLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Efficiency'"
    );
    By modesUsedHeader = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'MODES USED'"
    );
    By modeHeroText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'Mode hero'"
    );

    // ==================== Helpers ====================

    private void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", size.width / 2);
        params.put("fromY", (int) (size.height * 0.78));
        params.put("toX", size.width / 2);
        params.put("toY", (int) (size.height * 0.30));
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public boolean isOnRideHistoryScreen() {
        return !driver.findElements(rideHistoryTitle).isEmpty()
                || !driver.findElements(tripsScreenScrollView).isEmpty();
    }

    public String getHeaderTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rideHistoryTitle)).getText().trim();
    }

    public boolean isBackArrowVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(backButton));
        return btn.isDisplayed() && btn.isEnabled();
    }

    public void tapBackArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
    }

    public boolean isStatisticsCardDisplayed() {
        return !driver.findElements(statisticsCard).isEmpty()
                && !driver.findElements(statisticsTopImage).isEmpty();
    }

    public boolean isStatisticsCardLabelsPresent() {
        return !driver.findElements(statisticsTitle).isEmpty()
                && !driver.findElements(statisticsSubtitle).isEmpty()
                && !driver.findElements(statisticsPeriod).isEmpty();
    }

    public void tapStatisticsCard() {
        wait.until(ExpectedConditions.elementToBeClickable(statisticsCard)).click();
    }

    public boolean isOnRideStatisticsScreen() {
        return !driver.findElements(rideStatisticsScreenTitle).isEmpty();
    }

    public int getDateSectionCount() {
        return driver.findElements(dateSections).size();
    }

    public int getRideCardCount() {
        return driver.findElements(rideCards).size();
    }

    public boolean hasRideDistanceDurationFormat() {
        return !driver.findElements(rideDistanceDurationText).isEmpty();
    }

    public boolean hasRideModePercentage() {
        return !driver.findElements(rideModePercentageText).isEmpty();
    }

    public boolean hasForwardArrowOnCards() {
        return !driver.findElements(forwardArrows).isEmpty();
    }

    public boolean hasTimestampsInAmPmFormat() {
        return !driver.findElements(timestampLabels).isEmpty();
    }

    public boolean isRouteMapUnavailableShownOnAnyCard() {
        return !driver.findElements(routeMapUnavailableTitle).isEmpty()
                && !driver.findElements(routeMapUnavailableSubtitle).isEmpty();
    }

    public boolean scrollAndCheckRideLimitMessage() {
        for (int i = 0; i < 6; i++) {
            if (!driver.findElements(rideLimitMessage).isEmpty()) {
                return true;
            }
            swipeUp();
        }
        return false;
    }

    public void tapFirstRideCard() {
        List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(rideCards));
        cards.get(0).click();
    }

    public boolean isOnRideDetailsScreen() {
        return !driver.findElements(rideDetailsTitle).isEmpty();
    }

    public boolean areRideDetailsSubCardsDisplayed() {
        return !driver.findElements(distanceLabel).isEmpty()
                && !driver.findElements(durationLabel).isEmpty()
                && !driver.findElements(efficiencyLabel).isEmpty();
    }

    public boolean scrollToModesUsedInDetails() {
        for (int i = 0; i < 4; i++) {
            if (!driver.findElements(modesUsedHeader).isEmpty()) {
                return true;
            }
            swipeUp();
        }
        return false;
    }

    public boolean isModeHeroDisplayedInDetails() {
        return !driver.findElements(modeHeroText).isEmpty();
    }

    // ==================== Ride Report Section (TC_Rides_111 - TC_126) ====================

    By rideReportHeader = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'RIDE REPORT'"
    );

    By averageSpeedTile = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Average speed'"
    );
    By kmhUnit = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'km/h'"
    );

    By energyConsumedTile = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Energy Consumed'"
    );
    By kwhUnit = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'kWh'"
    );

    By co2SavedTile = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'CO2 saved'"
    );
    By treeUnit = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'tree'"
    );

    By socUsedTile = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'State of Charge'"
    );
    By percentUnit = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '.*\\\\d+%.*'"
    );

    // ==================== Helper Methods (TC_Rides_111 - TC_126) ====================

    public boolean scrollToRideReportInDetails() {
        for (int i = 0; i < 6; i++) {
            if (!driver.findElements(rideReportHeader).isEmpty()) {
                return true;
            }
            swipeUp();
        }
        return false;
    }

    public boolean areAllFourRideReportTilesDisplayed() {
        return !driver.findElements(averageSpeedTile).isEmpty()
                && !driver.findElements(energyConsumedTile).isEmpty()
                && !driver.findElements(co2SavedTile).isEmpty()
                && !driver.findElements(socUsedTile).isEmpty();
    }

    public boolean areRideReportUnitsDisplayed() {
        return !driver.findElements(kmhUnit).isEmpty()
                && !driver.findElements(kwhUnit).isEmpty()
                && !driver.findElements(treeUnit).isEmpty()
                && !driver.findElements(percentUnit).isEmpty();
    }
}