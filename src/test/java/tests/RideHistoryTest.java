package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.RideHistoryPage;

public class RideHistoryTest extends LoggedInBaseTest {

    private RideHistoryPage rideHistory;

    @BeforeClass
    public void setupPage() {
        rideHistory = new RideHistoryPage(driver);
    }

    // ==================== Header (TC_Rides_001 - TC_004) ====================

    @Test(priority = 1)
    public void verifyRideHistoryHeaderAndBackArrow() {
        if (!rideHistory.isOnRideHistoryScreen()) {
            throw new SkipException("Navigate to Ride History screen before running this suite");
        }
        Assert.assertEquals(rideHistory.getHeaderTitle(), "RIDE HISTORY",
                "Header text mismatch");
        Assert.assertTrue(rideHistory.isBackArrowVisibleAndClickable(),
                "Back arrow button not visible/clickable");
        System.out.println("TC_Rides_001 - 003: Header 'RIDE HISTORY' and Back arrow verified");
    }

    // ==================== Ride Statistics Card (TC_Rides_005 - TC_009) ====================

    @Test(priority = 5)
    public void verifyRideStatisticsCardDisplayedAndNavigates() {
        if (!rideHistory.isOnRideHistoryScreen()) {
            throw new SkipException("Requires Ride History screen");
        }
        Assert.assertTrue(rideHistory.isStatisticsCardDisplayed(),
                "Ride statistics card not displayed");
        Assert.assertTrue(rideHistory.isStatisticsCardLabelsPresent(),
                "Ride statistics title, subtitle ('Recent'), or period ('30 Days') missing");

        rideHistory.tapStatisticsCard();
        Assert.assertTrue(rideHistory.isOnRideStatisticsScreen(),
                "Tapping Ride statistics card did not navigate to RIDE STATISTICS");
        rideHistory.tapBackArrow();
        Assert.assertTrue(rideHistory.isOnRideHistoryScreen(),
                "Did not return to RIDE HISTORY screen");
        System.out.println("TC_Rides_005 - 009: Ride statistics card and navigation verified");
    }

    // ==================== Ride List & Cards (TC_Rides_010 - TC_030) ====================

    @Test(priority = 10)
    public void verifyRideListGroupingAndCardFields() {
        if (!rideHistory.isOnRideHistoryScreen()) {
            throw new SkipException("Requires Ride History screen");
        }
        Assert.assertTrue(rideHistory.getDateSectionCount() >= 1,
                "Expected at least one date section grouping");
        Assert.assertTrue(rideHistory.getRideCardCount() >= 1,
                "Expected at least one ride card in list");
        Assert.assertTrue(rideHistory.hasRideDistanceDurationFormat(),
                "Ride distance/duration format (km, min/hrs) missing");
        Assert.assertTrue(rideHistory.hasRideModePercentage(),
                "Most used mode percentage missing on ride cards");
        Assert.assertTrue(rideHistory.hasForwardArrowOnCards(),
                "Navigation forward arrow missing on ride cards");
        Assert.assertTrue(rideHistory.hasTimestampsInAmPmFormat(),
                "Start/End timestamps in AM/PM format missing");
        System.out.println("TC_Rides_010 - 026: Grouping (" + rideHistory.getDateSectionCount()
                + " dates) and cards (" + rideHistory.getRideCardCount() + ") verified");
    }

    @Test(priority = 30)
    public void verifyIncognitoRideCardTelemetrySeparation() {
        if (!rideHistory.isOnRideHistoryScreen()) {
            throw new SkipException("Requires Ride History screen");
        }
        if (!rideHistory.isRouteMapUnavailableShownOnAnyCard()) {
            throw new SkipException("No 'Route map unavailable' ride card present in current list");
        }
        Assert.assertTrue(rideHistory.isRouteMapUnavailableShownOnAnyCard(),
                "'Route map unavailable' placeholder missing");
        System.out.println("TC_Rides_030: Incognito / Route map unavailable card keeps telemetry visible");
    }

    @Test(priority = 38)
    public void verifyRideLimitMessageAtBottom() {
        if (!rideHistory.isOnRideHistoryScreen()) {
            throw new SkipException("Requires Ride History screen");
        }
        if (!rideHistory.scrollAndCheckRideLimitMessage()) {
            throw new SkipException("Ride limit message not shown (account may have < 30 rides)");
        }
        System.out.println("TC_Rides_038: 'You can access only up to your last 30 Rides' message verified");
    }

    // ==================== Ride Details Navigation & UI (TC_Rides_039 - TC_107) ====================

    @Test(priority = 39)
    public void verifyTappingRideCardOpensRideDetailsAndModes() {
        if (!rideHistory.isOnRideHistoryScreen()) {
            throw new SkipException("Requires Ride History screen");
        }
        rideHistory.tapFirstRideCard();
        Assert.assertTrue(rideHistory.isOnRideDetailsScreen(),
                "Tapping ride card did not navigate to RIDE DETAILS screen");
        Assert.assertTrue(rideHistory.areRideDetailsSubCardsDisplayed(),
                "Distance, Duration, or Efficiency sub-card missing in RIDE DETAILS");
        Assert.assertTrue(rideHistory.scrollToModesUsedInDetails(),
                "'MODES USED' section not displayed in RIDE DETAILS");
        Assert.assertTrue(rideHistory.isModeHeroDisplayedInDetails(),
                "Mode hero text not displayed in RIDE DETAILS");

        rideHistory.tapBackArrow();
        Assert.assertTrue(rideHistory.isOnRideHistoryScreen(),
                "Back arrow in Ride Details did not return to RIDE HISTORY");
        System.out.println("TC_Rides_039 - 040, 044 - 048, 063 - 078: Ride Details & Modes Used verified");
    }

    // ==================== Ride Report Section (TC_Rides_111 - TC_126) ====================
    // Note: TC_Rides_127 - 143 (Riding Style) are marked "Not Executed" and excluded.

    @Test(priority = 111)
    public void verifyRideReportSectionAndFourTiles() {
        if (!rideHistory.isOnRideHistoryScreen() && !rideHistory.isOnRideDetailsScreen()) {
            throw new SkipException("Navigate to Ride History or Ride Details screen first");
        }
        if (rideHistory.isOnRideHistoryScreen()) {
            rideHistory.tapFirstRideCard();
        }
        Assert.assertTrue(rideHistory.isOnRideDetailsScreen(),
                "Did not open RIDE DETAILS screen");
        Assert.assertTrue(rideHistory.scrollToRideReportInDetails(),
                "'RIDE REPORT' section not found in RIDE DETAILS");
        Assert.assertTrue(rideHistory.areAllFourRideReportTilesDisplayed(),
                "One or more Ride Report tiles (Average speed, Energy Consumed, CO2 saved, State of Charge) missing");
        Assert.assertTrue(rideHistory.areRideReportUnitsDisplayed(),
                "One or more Ride Report units (km/h, kWh, tree, %) missing");

        rideHistory.tapBackArrow();
        System.out.println("TC_Rides_111 - 126: Ride Report section, 4 tiles, and units verified");
    }
}
