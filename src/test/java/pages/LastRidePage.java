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

public class LastRidePage {

    private final IOSDriver driver;
    private final WebDriverWait wait;

    public LastRidePage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ==================== Exact Locators from app-source XML ====================

    By lastRideCard = AppiumBy.accessibilityId("home_last_trip_card");
    By yourLastRideTitle = AppiumBy.accessibilityId("home_last_trip_title_label");
    By rideDateLabel = AppiumBy.accessibilityId("home_last_trip_date_label");
    By lastRideMapButton = AppiumBy.accessibilityId("home_last_trip_map_button");
    By lastRideDetailsButton = AppiumBy.accessibilityId("home_last_trip_details_button");
    By rideModeIcon = AppiumBy.accessibilityId("RideModeIcon");
    By forwardArrowInDetails = AppiumBy.xpath(
            "//XCUIElementTypeOther[@name='home_last_trip_details_button']//XCUIElementTypeImage[@name='forwordArrow']"
    );

    By previousRidesButtonContainer = AppiumBy.accessibilityId("home_previous_rides_button");
    By previousRidesButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND name == 'Previous Rides'"
    );

    // Stats (below the card fold, so we don't restrict to visible == 1 before scrolling)
    By distanceLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND name == 'Distance'"
    );
    By distanceValue = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '.*\\\\d+(\\\\.\\\\d+)?\\\\s*km.*'"
    );

    By durationLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND name == 'Duration'"
    );
    By durationValue = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '.*\\\\d+\\\\s*(min|h).*'"
    );

    By efficiencyLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND name == 'Efficiency'"
    );
    By efficiencyUnit = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND (label == 'Wh/km' OR label == 'wh/km')"
    );

    By timeValueLabels = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '.*\\\\d{1,2}:\\\\d{2}\\\\s*(AM|PM).*'"
    );

    By routeMapUnavailableTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'Route map unavailable'"
    );

    By routeMapUnavailableSubtitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'Weak GPS or route not set up'"
    );

    // Destination screens
    By rideHistoryTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'RIDE HISTORY'"
    );

    By rideDetailsTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'RIDE DETAILS'"
    );

    By backIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND (name == 'BackButton' OR name == 'BackArrowWhite' OR label CONTAINS[c] 'Back')"
    );


    By unknownLocationLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Unknown Location'"
    );


    // ==================== Scroll & Visibility Helpers ====================

    private void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", size.width / 2);
        params.put("fromY", (int) (size.height * 0.72));
        params.put("toX", size.width / 2);
        params.put("toY", (int) (size.height * 0.35));
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public void scrollToLastRideCard() {
        for (int i = 0; i < 4; i++) {
            List<WebElement> cards = driver.findElements(yourLastRideTitle);
            if (!cards.isEmpty() && cards.get(0).isDisplayed()) {
                return;
            }
            swipeUp();
        }
    }

    public void scrollToPreviousRidesButton() {
        for (int i = 0; i < 3; i++) {
            List<WebElement> btns = driver.findElements(previousRidesButton);
            if (!btns.isEmpty() && btns.get(0).isDisplayed()) {
                return;
            }
            swipeUp();
        }
    }

    // ==================== Card Assertions ====================

    public boolean isLastRideCardDisplayed() {
        scrollToLastRideCard();
        return !driver.findElements(lastRideCard).isEmpty()
                && !driver.findElements(yourLastRideTitle).isEmpty();
    }

    public boolean isRideDateDisplayed() {
        return !driver.findElements(rideDateLabel).isEmpty();
    }

    public boolean isRideModeAndArrowDisplayed() {
        return !driver.findElements(rideModeIcon).isEmpty()
                && !driver.findElements(forwardArrowInDetails).isEmpty();
    }

    public boolean isDistanceDisplayedWithUnit() {
        scrollToPreviousRidesButton();
        return !driver.findElements(distanceLabel).isEmpty()
                && !driver.findElements(distanceValue).isEmpty();
    }

    public boolean isDurationDisplayedWithUnit() {
        return !driver.findElements(durationLabel).isEmpty()
                && !driver.findElements(durationValue).isEmpty();
    }

    public boolean isEfficiencyDisplayedWithUnit() {
        return !driver.findElements(efficiencyLabel).isEmpty()
                && !driver.findElements(efficiencyUnit).isEmpty();
    }

    public boolean isStartAndEndTimeDisplayed() {
        return driver.findElements(timeValueLabels).size() >= 2;
    }

    public boolean isRouteMapUnavailableDisplayed() {
        return !driver.findElements(routeMapUnavailableTitle).isEmpty()
                && !driver.findElements(routeMapUnavailableSubtitle).isEmpty();
    }

    public boolean isRouteMapImageDisplayed() {
        return !driver.findElements(lastRideMapButton).isEmpty();
    }

    // ==================== Actions & Navigation ====================

    public boolean isPreviousRidesButtonVisible() {
        scrollToPreviousRidesButton();
        List<WebElement> btns = driver.findElements(previousRidesButton);
        return !btns.isEmpty() && btns.get(0).isDisplayed();
    }

    public void tapPreviousRides() {
        scrollToPreviousRidesButton();
        wait.until(ExpectedConditions.elementToBeClickable(previousRidesButton)).click();
    }

    public boolean isRideHistoryScreenDisplayed() {
        return !driver.findElements(rideHistoryTitle).isEmpty();
    }

    public void tapLastRideHeaderToOpenDetails() {
        scrollToLastRideCard();
        wait.until(ExpectedConditions.elementToBeClickable(lastRideDetailsButton)).click();
    }

    public boolean isRideDetailsScreenDisplayed() {
        return !driver.findElements(rideDetailsTitle).isEmpty();
    }

    public void tapBackIfVisible() {
        List<WebElement> backs = driver.findElements(backIcon);
        if (!backs.isEmpty()) {
            backs.get(0).click();
        }
    }

    public boolean isUnknownLocationDisplayed() {
        scrollToLastRideCard();
        return !driver.findElements(unknownLocationLabel).isEmpty();
    }

    public int getUnknownLocationCount() {
        scrollToLastRideCard();
        return driver.findElements(unknownLocationLabel).size();
    }

}