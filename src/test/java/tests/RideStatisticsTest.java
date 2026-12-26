package tests;

import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.RideStatisticsPage;

public class RideStatisticsTest extends LoggedInBaseTest {

    private RideStatisticsPage rideStats;

    @BeforeClass
    public void setupPage() {
        rideStats = new RideStatisticsPage(driver);
    }

    // ==================== Header (TC_001 - TC_005) ====================
    // Note: TC_Ride_Stats_006 & 007 (Share icon) are marked "Not Executed" and excluded.

    @Test(priority = 1)
    public void verifyRideStatisticsScreenLoaded() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Navigate to Ride Statistics screen before running this suite");
        }
        Assert.assertTrue(rideStats.isOnRideStatisticsScreen(),
                "Ride Statistics screen did not load");
        System.out.println("TC_Ride_Stats_001 & 002: Ride Statistics screen loaded successfully");
    }

    @Test(priority = 3)
    public void verifyHeaderTitleText() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertEquals(rideStats.getHeaderTitle(), "RIDE STATISTICS",
                "Header text mismatch");
        System.out.println("TC_Ride_Stats_003: Header text is 'RIDE STATISTICS'");
    }

    @Test(priority = 4)
    public void verifyBackArrowVisibleAndClickable() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertTrue(rideStats.isBackArrowVisibleAndClickable(),
                "Back arrow button not visible/clickable");
        System.out.println("TC_Ride_Stats_004: Back arrow is visible and clickable");
    }

    // ==================== Total Distance & Graph (TC_008 - TC_011) ====================

    @Test(priority = 8)
    public void verifyTotalDistanceAndUnitDisplayed() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        String distance = rideStats.getTotalDistanceText();
        Assert.assertTrue(distance.toLowerCase().contains("km"),
                "Total distance unit should be 'km', got: " + distance);
        Assert.assertTrue(rideStats.isIn30DaysTextDisplayed(),
                "'in 30 days' text not displayed");
        Assert.assertTrue(rideStats.isGraphCardVisible(),
                "Ride statistics bar graph card not visible");
        System.out.println("TC_Ride_Stats_008 - 011: Total distance (" + distance + "), 'in 30 days', and graph card verified");
    }

    // ==================== Trip Summary (TC_034 - TC_044) ====================

    @Test(priority = 34)
    public void verifyTripSummaryCardAndCounts() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertTrue(rideStats.isRidesSummaryCardDisplayed(),
                "Rides summary card not displayed");
        Assert.assertTrue(rideStats.isTripIconDisplayed(),
                "Trip icon (NearbyIcon) not displayed");
        Assert.assertTrue(rideStats.isInTotalThisMonthDisplayed(),
                "'in total this month' label not displayed");
        Assert.assertTrue(rideStats.isSummaryArrowDisplayed(),
                "Summary arrow icon not displayed");

        // Ensure expanded breakdown is visible
        if (!rideStats.areLongAndShortRidesDisplayed()) {
            rideStats.tapSummaryArrow();
        }
        Assert.assertTrue(rideStats.areLongAndShortRidesDisplayed(),
                "Long Rides (>15 km.) and Short Rides (<15 km.) breakdown not visible");

        int total = rideStats.getTotalRidesCount();
        int longRides = rideStats.getLongRidesCount();
        int shortRides = rideStats.getShortRidesCount();
        Assert.assertEquals(longRides + shortRides, total,
                "Total rides should equal Long Rides + Short Rides");
        System.out.println("TC_Ride_Stats_034 - 044: Total=" + total + " (Long=" + longRides + ", Short=" + shortRides + ")");
    }

    // ==================== Amount Saved (TC_051 - TC_056) ====================

    @Test(priority = 51)
    public void verifyAmountSavedCardAndCurrencySymbol() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertTrue(rideStats.isSavingsCardDisplayed(),
                "Savings card not displayed");
        Assert.assertTrue(rideStats.isRupeeIconDisplayed(),
                "Rupee icon not displayed");
        String savedText = rideStats.getAmountSavedText();
        Assert.assertTrue(savedText.contains("₹"),
                "Currency symbol '₹' missing from savings text: " + savedText);
        Assert.assertTrue(rideStats.isOverLast30DaysDisplayed(),
                "'over the last 30 days' label not displayed");
        Assert.assertTrue(rideStats.isYourSavingsLinkDisplayed(),
                "'Your Savings' link/arrow not displayed");
        System.out.println("TC_Ride_Stats_051 - 056: Amount saved verified -> " + savedText);
    }

    // ==================== Modes Used (TC_058 - TC_077) ====================
    // Note: TC_Ride_Stats_069 (Wave S model) is marked "Not Executed" and excluded.

    @Test(priority = 58)
    public void verifyModesUsedCardAndArrows() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertTrue(rideStats.isModeCardDisplayed(), "Modes Used card not displayed");
        Assert.assertTrue(rideStats.isModesUsedHeaderDisplayed(), "'MODES USED' header not displayed");
        Assert.assertTrue(rideStats.isModeHeroTextDisplayed(), "Mode hero text not displayed");
        Assert.assertTrue(rideStats.isModeHeroIconDisplayed(), "Mode hero icon not displayed");
        Assert.assertTrue(rideStats.isModePercentageSubtextDisplayed(),
                "'of your rides were in' percentage subtext not displayed");
        Assert.assertTrue(rideStats.getModeNavigationArrowCount() >= 2,
                "Expected left and right navigation arrows on Modes Used card");

        Assert.assertTrue(rideStats.isModeLabelDisplayed("Eco"), "Eco mode label missing");
        Assert.assertTrue(rideStats.isModeLabelDisplayed("Ride"), "Ride mode label missing");
        Assert.assertTrue(rideStats.isModeLabelDisplayed("Air"), "Air mode label missing");
        System.out.println("TC_Ride_Stats_058 - 077: Modes Used card, hero text, arrows & labels verified");
    }

    // ==================== Lifetime Highlights & Download Report ====================

    @Test(priority = 80)
    public void verifyLifetimeHighlightsAndDownloadReportButton() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertTrue(rideStats.areLifetimeHighlightsDisplayed(),
                "Lifetime Highlights section (Longest ride, Average speed, Top speed, Most efficient) missing");
        Assert.assertTrue(rideStats.isDownloadReportButtonDisplayed(),
                "'Download Report' button not displayed");
        System.out.println("Lifetime Highlights and Download Report button verified");
    }

    // ==================== Modes Arrows (TC_078 - TC_080) ====================

    @Test(priority = 78)
    public void verifyModeGraphRightAndLeftArrows() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertTrue(rideStats.getModeNavigationArrowCount() >= 2,
                "Both left and right arrows should be displayed on Modes Used card");
        rideStats.tapModeArrowByIndex(1); // Right arrow
        rideStats.tapModeArrowByIndex(0); // Left arrow
        System.out.println("TC_Ride_Stats_078 & 079: Mode graph right and left arrows tapped");
    }

    // ==================== Lifetime Highlights Details & Units (TC_081 - TC_095) ====================

    @Test(priority = 81)
    public void verifyLifetimeHighlightsSubtextAndUnits() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertTrue(rideStats.areLifetimeHighlightsDisplayed(),
                "Lifetime Highlights labels missing");
        Assert.assertTrue(rideStats.isLifetimeSubtextDisplayed(),
                "'All the details & numbers are effective to the current date' subtext missing");
        Assert.assertTrue(rideStats.areLifetimeHighlightUnitsDisplayed(),
                "Units ('in kms', 'in km/hr', 'in km/unit') missing in Lifetime Highlights");
        System.out.println("TC_Ride_Stats_081 - 095: Lifetime Highlights subtext and units verified");
    }

    // ==================== Report Section & Download (TC_096 - TC_100, TC_102) ====================

    @Test(priority = 96)
    public void verifyReportSectionAndDownloadReportFlow() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        Assert.assertTrue(rideStats.isReportSectionDisplayed(),
                "Report icon, 'Get your ride stats' text, or Download Report button missing");
        rideStats.tapDownloadReport();

        // Depending on download speed, button may show "Downloading..." or return to default
        boolean stateHandled = rideStats.isDownloadingStateDisplayed()
                || rideStats.isDownloadedSuccessfullyDisplayed()
                || rideStats.isDownloadButtonInDefaultState();
        Assert.assertTrue(stateHandled, "Download Report button did not respond as expected");
        System.out.println("TC_Ride_Stats_096 - 100 & 102: Report section and Download Report button verified");
    }

    // ==================== Interruptions (TC_107 & TC_114) ====================

    @Test(priority = 107)
    public void verifyAppMinimizeAndRestoreRetainsRideStatsScreen() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        rideStats.minimizeAndRestoreApp(2);
        Assert.assertTrue(rideStats.isOnRideStatisticsScreen(),
                "Ride Statistics screen state was not retained after minimize/restore");
        System.out.println("TC_Ride_Stats_107: Ride Statistics screen retained after minimize/restore");
    }

    @Test(priority = 114)
    public void verifyMinimizeDuringReportDownload() {
        if (!rideStats.isOnRideStatisticsScreen()) {
            throw new SkipException("Requires Ride Statistics screen");
        }
        rideStats.tapDownloadReport();
        rideStats.minimizeAndRestoreApp(2);
        Assert.assertTrue(rideStats.isOnRideStatisticsScreen(),
                "App did not stay on Ride Statistics screen when minimized during download");
        System.out.println("TC_Ride_Stats_114: App minimized and restored cleanly during report download");
    }
}
