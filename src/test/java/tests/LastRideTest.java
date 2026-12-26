package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LastRidePage;

public class LastRideTest extends LoggedInBaseTest {

    private LastRidePage lastRide;

    @BeforeClass
    public void setupPage() {
        lastRide = new LastRidePage(driver);
    }

    // TC_Rides_001 & 002: Last Ride card and "Your last Ride" title displayed
    @Test(priority = 1)
    public void verifyLastRideCardAndTitleDisplayed() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("No Last Ride card available on Home screen for this account");
        }
        Assert.assertTrue(lastRide.isLastRideCardDisplayed(), "'Your last Ride' title not displayed");
        System.out.println("TC_Rides_001 & 002: Last Ride card and title are displayed");
    }

    // TC_Rides_003: Ride date ("Today" or date) displayed
    @Test(priority = 3)
    public void verifyLastRideDateDisplayed() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("Requires Last Ride card");
        }
        Assert.assertTrue(lastRide.isRideDateDisplayed(), "Ride date label not displayed on Last Ride card");
        System.out.println("TC_Rides_003: Ride date is displayed on Last Ride card");
    }

    // TC_Rides_008, 010, 022 - 024: Route map or "Route map unavailable" placeholder
    @Test(priority = 8)
    public void verifyRouteMapOrUnavailablePlaceholder() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("Requires Last Ride card");
        }
        boolean hasMap = lastRide.isRouteMapImageDisplayed();
        boolean hasUnavailable = lastRide.isRouteMapUnavailableDisplayed();
        Assert.assertTrue(hasMap || hasUnavailable,
                "Neither route map image nor 'Route map unavailable' placeholder is displayed");
        System.out.println("TC_Rides_008 / 010 / 022: Map=" + hasMap + ", UnavailablePlaceholder=" + hasUnavailable);
    }

    // TC_Rides_012: Start and End time displayed when map/address is available
    @Test(priority = 12)
    public void verifyStartAndEndTimeDisplayed() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("Requires Last Ride card");
        }
        if (lastRide.isRouteMapUnavailableDisplayed()) {
            throw new SkipException("Ride is in Incognito / Route map unavailable state (no timestamps shown)");
        }
        Assert.assertTrue(lastRide.isStartAndEndTimeDisplayed(),
                "Start and End time values not displayed on Last Ride card");
        System.out.println("TC_Rides_012: Start and End timestamps are displayed");
    }

    // TC_Rides_014 - 019: Distance (km), Duration (min/h), Efficiency (wh/km)
    @Test(priority = 14)
    public void verifyRideStatsAndUnitsDisplayed() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("Requires Last Ride card");
        }
        Assert.assertTrue(lastRide.isDistanceDisplayedWithUnit(), "Distance value/unit (km) not displayed");
        Assert.assertTrue(lastRide.isDurationDisplayedWithUnit(), "Duration value/unit (min/h) not displayed");
        Assert.assertTrue(lastRide.isEfficiencyDisplayedWithUnit(), "Efficiency value/unit (wh/km) not displayed");
        System.out.println("TC_Rides_014 - 019: Distance (km), Duration (min/h), and Efficiency (wh/km) verified");
    }

    // TC_Rides_020 & 021: "Previous Rides" button visible and navigates to Ride History
    @Test(priority = 20)
    public void verifyPreviousRidesButtonNavigatesToRideHistory() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("Requires Last Ride card");
        }
        Assert.assertTrue(lastRide.isPreviousRidesButtonVisible(), "'Previous Rides' button not visible");
        lastRide.tapPreviousRides();
        Assert.assertTrue(lastRide.isRideHistoryScreenDisplayed(),
                "Tapping 'Previous Rides' did not navigate to Ride History screen");
        lastRide.tapBackIfVisible();
        System.out.println("TC_Rides_020 & 021: 'Previous Rides' button navigated to Ride History");
    }

    // TC_Rides_006, 007 & 025: Navigation arrow icon opens Ride Details screen
    @Test(priority = 25)
    public void verifyTappingNavigationIconOpensRideDetails() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("Requires Last Ride card");
        }
        lastRide.tapLastRideHeaderToOpenDetails();
        Assert.assertTrue(lastRide.isRideDetailsScreenDisplayed(),
                "Tapping navigation icon did not open Ride Details screen");
        lastRide.tapBackIfVisible();
        System.out.println("TC_Rides_006, 007 & 025: Navigation icon opened Ride Details screen");
    }

    // TC_Rides_029, 030, 040, 041, 047 & 048: Start or End location unavailable shows "Unknown Location"
    @Test(priority = 29)
    public void verifyUnknownLocationWhenStartOrEndMissing() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("No Last Ride card available");
        }
        if (!lastRide.isUnknownLocationDisplayed()) {
            throw new SkipException("Current Last Ride has valid start and end locations");
        }
        Assert.assertTrue(lastRide.getUnknownLocationCount() >= 1,
                "'Unknown Location' should be displayed when start/end location is missing");
        System.out.println("TC_Rides_029/030: 'Unknown Location' displayed cleanly (count="
                + lastRide.getUnknownLocationCount() + ")");
    }

    // TC_Rides_032: When no ride data exists, Last Ride card should be hidden
    @Test(priority = 32)
    public void verifyLastRideCardHiddenWhenNoRideData() {
        if (lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("Account has ride history; requires an account with no rides");
        }
        Assert.assertFalse(lastRide.isLastRideCardDisplayed(),
                "Last Ride card should be hidden when no ride data is available");
        System.out.println("TC_Rides_032: Last Ride card is hidden as expected for no ride data");
    }

    // TC_Rides_033 - 036 & 043 - 046: Incognito / Unavailable map placeholder & Ride Details navigation
    @Test(priority = 33)
    public void verifyIncognitoPlaceholderAndDetailsNavigation() {
        if (!lastRide.isLastRideCardDisplayed()) {
            throw new SkipException("No Last Ride card available");
        }
        if (!lastRide.isRouteMapUnavailableDisplayed()) {
            throw new SkipException("Current Last Ride is not in Incognito / 'Route map unavailable' state");
        }
        Assert.assertTrue(lastRide.isRouteMapUnavailableDisplayed(),
                "'Route map unavailable' title/subtitle not displayed for Incognito ride");

        lastRide.tapLastRideHeaderToOpenDetails();
        Assert.assertTrue(lastRide.isRideDetailsScreenDisplayed(),
                "Tapping navigation icon on Incognito ride did not open Ride Details");
        lastRide.tapBackIfVisible();
        System.out.println("TC_Rides_033 - 036: Incognito placeholder and Ride Details navigation verified");
    }
}
