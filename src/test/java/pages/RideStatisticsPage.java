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

public class RideStatisticsPage {

    private final IOSDriver driver;
    private final WebDriverWait wait;

    public RideStatisticsPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ==================== Header Locators (TC_001 - TC_005) ====================

    By backButton = AppiumBy.accessibilityId("BackButton");
    By toolbarTitleContainer = AppiumBy.accessibilityId("ride_statistics_toolbar_title_label");
    By rideStatisticsTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'RIDE STATISTICS'"
    );
    By screenScrollView = AppiumBy.accessibilityId("ride_statistics_screen");

    // ==================== Total Distance & Graph Card (TC_008 - TC_033) ====================

    By graphCard = AppiumBy.accessibilityId("ride_statistics_graph_card");
    By totalDistanceValue = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '.*\\\\d+(\\\\.\\\\d+)?\\\\s*km.*'"
    );
    By in30DaysLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'in 30 days'"
    );

    // ==================== Trip Summary Card (TC_034 - TC_050) ====================

    By ridesSummaryCard = AppiumBy.accessibilityId("ride_statistics_rides_summary_card");
    By tripIcon = AppiumBy.accessibilityId("NearbyIcon");
    By totalRidesText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '\\\\d+\\\\s+Rides?'"
    );
    By inTotalThisMonthLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'in total this month'"
    );
    By longRidesText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '\\\\d+\\\\s+Long Rides?'"
    );
    By longRidesThreshold = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == '>15 km.'"
    );
    By shortRidesText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label MATCHES '\\\\d+\\\\s+Short Rides?'"
    );
    By shortRidesThreshold = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == '<15 km.'"
    );
    By summaryArrowIcon = AppiumBy.xpath(
            "//XCUIElementTypeOther[@name='ride_statistics_rides_summary_card']//XCUIElementTypeImage[@name='BackArrowWhite']"
    );

    // ==================== Amount Saved Card (TC_051 - TC_057) ====================

    By savingsCard = AppiumBy.accessibilityId("ride_statistics_savings_card");
    By rupeeIcon = AppiumBy.accessibilityId("RupeeIcon");
    By amountSavedText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'saved'"
    );
    By overLast30DaysLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'over the last 30 days'"
    );
    By yourSavingsLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Your Savings'"
    );
    By savingsForwardArrow = AppiumBy.xpath(
            "//XCUIElementTypeOther[@name='ride_statistics_savings_card']//XCUIElementTypeImage[@name='forwordArrow']"
    );

    // ==================== Modes Used Card (TC_058 - TC_077) ====================

    By modeCard = AppiumBy.accessibilityId("ride_statistics_mode_card");
    By modesUsedHeader = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'MODES USED'"
    );
    By modeHeroText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'Mode hero'"
    );
    By modeHeroIcon = AppiumBy.accessibilityId("RideModeIcon");
    By modePercentageSubtext = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'of your rides were in'"
    );
    By modeArrows = AppiumBy.xpath(
            "//XCUIElementTypeOther[@name='ride_statistics_mode_card']//XCUIElementTypeImage[@name='BackArrowWhite']"
    );

    // ==================== Lifetime Highlights & Download Report ====================

    By lifetimeHighlightsTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'LIFETIME HIGHLIGHTS'"
    );
    By longestRideLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Longest ride'"
    );
    By averageSpeedLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Average speed'"
    );
    By topSpeedLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Top speed achieved'"
    );
    By mostEfficientRideLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Most efficient ride'"
    );
    By downloadReportButton = AppiumBy.accessibilityId("ride_statistics_report_button");

    // ==================== Scroll & Navigation Helpers ====================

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

    public boolean isOnRideStatisticsScreen() {
        return !driver.findElements(rideStatisticsTitle).isEmpty()
                || !driver.findElements(screenScrollView).isEmpty();
    }

    public String getHeaderTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rideStatisticsTitle)).getText().trim();
    }

    public boolean isBackArrowVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(backButton));
        return btn.isDisplayed() && btn.isEnabled();
    }

    public void tapBackArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
    }

    // ==================== Total Distance & Graph Helpers ====================

    public boolean isGraphCardVisible() {
        return !driver.findElements(graphCard).isEmpty();
    }

    public String getTotalDistanceText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalDistanceValue)).getText().trim();
    }

    public boolean isIn30DaysTextDisplayed() {
        return !driver.findElements(in30DaysLabel).isEmpty();
    }

    // ==================== Trip Summary Helpers ====================

    public boolean isRidesSummaryCardDisplayed() {
        return !driver.findElements(ridesSummaryCard).isEmpty();
    }

    public boolean isTripIconDisplayed() {
        return !driver.findElements(tripIcon).isEmpty();
    }

    public String getTotalRidesText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalRidesText)).getText().trim();
    }

    public boolean isInTotalThisMonthDisplayed() {
        return !driver.findElements(inTotalThisMonthLabel).isEmpty();
    }

    public boolean isSummaryArrowDisplayed() {
        return !driver.findElements(summaryArrowIcon).isEmpty();
    }

    public void tapSummaryArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(summaryArrowIcon)).click();
    }

    public boolean areLongAndShortRidesDisplayed() {
        return !driver.findElements(longRidesText).isEmpty()
                && !driver.findElements(longRidesThreshold).isEmpty()
                && !driver.findElements(shortRidesText).isEmpty()
                && !driver.findElements(shortRidesThreshold).isEmpty();
    }

    public int extractLeadingNumber(String text) {
        String digits = text.replaceAll("[^0-9]", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }

    public int getTotalRidesCount() {
        return extractLeadingNumber(getTotalRidesText());
    }

    public int getLongRidesCount() {
        return extractLeadingNumber(driver.findElement(longRidesText).getText());
    }

    public int getShortRidesCount() {
        return extractLeadingNumber(driver.findElement(shortRidesText).getText());
    }

    // ==================== Amount Saved Helpers ====================

    public boolean isSavingsCardDisplayed() {
        return !driver.findElements(savingsCard).isEmpty();
    }

    public boolean isRupeeIconDisplayed() {
        return !driver.findElements(rupeeIcon).isEmpty();
    }

    public String getAmountSavedText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(amountSavedText)).getText().trim();
    }

    public boolean isOverLast30DaysDisplayed() {
        return !driver.findElements(overLast30DaysLabel).isEmpty();
    }

    public boolean isYourSavingsLinkDisplayed() {
        return !driver.findElements(yourSavingsLabel).isEmpty()
                && !driver.findElements(savingsForwardArrow).isEmpty();
    }

    public void tapSavingsCard() {
        wait.until(ExpectedConditions.elementToBeClickable(savingsCard)).click();
    }

    // ==================== Modes Used Helpers ====================

    public boolean isModeCardDisplayed() {
        return !driver.findElements(modeCard).isEmpty();
    }

    public boolean isModesUsedHeaderDisplayed() {
        return !driver.findElements(modesUsedHeader).isEmpty();
    }

    public boolean isModeHeroTextDisplayed() {
        return !driver.findElements(modeHeroText).isEmpty();
    }

    public boolean isModeHeroIconDisplayed() {
        return !driver.findElements(modeHeroIcon).isEmpty();
    }

    public boolean isModePercentageSubtextDisplayed() {
        return !driver.findElements(modePercentageSubtext).isEmpty();
    }

    public int getModeNavigationArrowCount() {
        return driver.findElements(modeArrows).size();
    }

    public boolean isModeLabelDisplayed(String modeName) {
        By loc = AppiumBy.iOSNsPredicateString(
                "type == 'XCUIElementTypeStaticText' AND name == '" + modeName + "'"
        );
        return !driver.findElements(loc).isEmpty();
    }

    // ==================== Lifetime Highlights & Download Helpers ====================

    public void scrollToLifetimeHighlights() {
        for (int i = 0; i < 4; i++) {
            List<WebElement> els = driver.findElements(lifetimeHighlightsTitle);
            if (!els.isEmpty() && els.get(0).isDisplayed()) {
                return;
            }
            swipeUp();
        }
    }

    public boolean areLifetimeHighlightsDisplayed() {
        scrollToLifetimeHighlights();
        return !driver.findElements(lifetimeHighlightsTitle).isEmpty()
                && !driver.findElements(longestRideLabel).isEmpty()
                && !driver.findElements(averageSpeedLabel).isEmpty()
                && !driver.findElements(topSpeedLabel).isEmpty()
                && !driver.findElements(mostEfficientRideLabel).isEmpty();
    }

    public boolean isDownloadReportButtonDisplayed() {
        swipeUp();
        return !driver.findElements(downloadReportButton).isEmpty();
    }

    // ==================== Modes Arrows (TC_078 - TC_080) ====================

    public void tapModeArrowByIndex(int index) {
        List<WebElement> arrows = driver.findElements(modeArrows);
        if (arrows.size() > index) {
            arrows.get(index).click();
        }
    }

    // ==================== Lifetime Highlights Units & Subtext (TC_081 - TC_095) ====================

    By lifetimeSubtext = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'effective to the current date'"
    );
    By inKmsUnit = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'in kms'"
    );
    By inKmHrUnit = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'in km/hr'"
    );
    By inKmUnit = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'in km/unit'"
    );

    // ==================== Report Section (TC_096 - TC_102) ====================

    By reportFileIcon = AppiumBy.accessibilityId("FileIcon");
    By getYourRideStatsText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Get your ride stats'"
    );
    By downloadReportLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label == 'Download Report'"
    );
    By downloadingText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'Downloading'"
    );
    By downloadedSuccessToast = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'Downloaded Successfully'"
    );

    // ==================== Helper Methods (TC_081 - TC_114) ====================

    public boolean isLifetimeSubtextDisplayed() {
        return !driver.findElements(lifetimeSubtext).isEmpty();
    }

    public boolean areLifetimeHighlightUnitsDisplayed() {
        return !driver.findElements(inKmsUnit).isEmpty()
                && driver.findElements(inKmHrUnit).size() >= 2
                && !driver.findElements(inKmUnit).isEmpty();
    }

    public void scrollToReportSection() {
        for (int i = 0; i < 4; i++) {
            List<WebElement> els = driver.findElements(downloadReportButton);
            if (!els.isEmpty() && els.get(0).isDisplayed()) {
                return;
            }
            swipeUp();
        }
    }

    public boolean isReportSectionDisplayed() {
        scrollToReportSection();
        return !driver.findElements(reportFileIcon).isEmpty()
                && !driver.findElements(getYourRideStatsText).isEmpty()
                && !driver.findElements(downloadReportButton).isEmpty();
    }

    public void tapDownloadReport() {
        scrollToReportSection();
        wait.until(ExpectedConditions.elementToBeClickable(downloadReportButton)).click();
    }

    public boolean isDownloadingStateDisplayed() {
        return !driver.findElements(downloadingText).isEmpty();
    }

    public boolean isDownloadedSuccessfullyDisplayed() {
        return !driver.findElements(downloadedSuccessToast).isEmpty();
    }

    public boolean isDownloadButtonInDefaultState() {
        return !driver.findElements(downloadReportLabel).isEmpty();
    }

    public void minimizeAndRestoreApp(int seconds) {
        driver.runAppInBackground(Duration.ofSeconds(seconds));
    }
}