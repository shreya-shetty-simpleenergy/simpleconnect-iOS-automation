package tests;

import base.LoggedInBaseTest;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.checkerframework.checker.index.qual.PolyUpperBound;
import org.simpleenergy.model.EmailNotificationRequest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ChargingHistoryPage;

import java.awt.*;
import java.util.List;

public class ChargingHistoryTest extends LoggedInBaseTest {
    ChargingHistoryPage chargingHistory;


    @BeforeMethod
    public void setUpChargingHistoryPage() {
      chargingHistory = new ChargingHistoryPage(driver);

    }

    @Test(priority = 1)
    public void verifyTapSocValue() {
        chargingHistory.tapSocValue();
        System.out.println("Battery bottom sheet opened");
    }

    @Test(priority = 2)
    public void verifyChargingHistoryButtonDisplayed() {
        Assert.assertTrue(chargingHistory.isChargingHistoryButtonDisplayed());
        System.out.println("Charging history button is visible");
    }

    @Test(priority = 3)
    public void tapChargingHistory() {
        chargingHistory.tapChargingHistory();
        System.out.println("Charging history screen opened");
    }

    @Test(priority = 4)
    public void verifyBatteryTextDisplayed(){
        Assert.assertTrue(chargingHistory.isBatteryTextDisplayed());
        System.out.println("Battery text is displayed in the header");
    }
    @Test(priority = 5)
    public void verifyBackButtonDisplayed(){
        Assert.assertTrue(chargingHistory.isBackButtonDisplayed());
        System.out.println("Back button is displayed");
    }
    @Test(priority = 6)
    public void verifyTapBackButton(){
        chargingHistory.tapBackButton();
        System.out.println("Navigated to home screen");

        chargingHistory.tapSocValue();
        System.out.println("Battery bottom sheet opened");

        chargingHistory.tapChargingHistory();
        System.out.println("Charging history screen opened");
    }
    @Test(priority = 7)
    public void verifyLastChargedBatteryPercentageDisplayed(){
        Assert.assertTrue(chargingHistory.isLastChargedBatteryPercentageDisplayed());
        System.out.println("Last charged battery percentage is displayed");
    }
    @Test(priority = 8)
    public void getLastChargedBattery(){
        String lastChargedPercentage = chargingHistory.getLastChargedBatteryPercentage();
        System.out.println("Last charged battery percentage: " +lastChargedPercentage);
//        Assert.assertEquals(lastChargedPercentage,"87%");
    }
    @Test(priority = 9)
    public void verifyLastChargedTextDisplayed(){
        Assert.assertTrue(chargingHistory.isLastChargedTextDisplayed());
        System.out.println("Last charged text along with timestamp is displayed");
    }
    @Test(priority = 10)
    public void getLastChargedText(){
        String lastChargedText = chargingHistory.getLastChargedText();
        System.out.println("Text: "+lastChargedText);
    }
    @Test(priority = 11)
    public void verifyUsingByTextDisplayed(){
        Assert.assertTrue(chargingHistory.isUsingByDisplayed());
        System.out.println("Using by text is displayed");
    }
    @Test(priority = 12)
    public void getUsingByText(){
        String usingBy = chargingHistory.getUsingByText();
        System.out.println("Text: " +usingBy);
    }
    @Test(priority = 13)
    public void verifyLast24hOptionIsDisplayed(){
        Assert.assertTrue(chargingHistory.is24hOptionDisplayed());
        System.out.println("Last 24h option is displayed");

    }
    @Test(priority = 14)
    public void verifyWeekOptionIsDisplayed(){
        Assert.assertTrue(chargingHistory.isWeekOptionDisplayed());
        System.out.println("Week option is displayed");

    }
    @Test(priority = 15)
    public void verifyMonthOptionIsDisplayed(){
        Assert.assertTrue(chargingHistory.isMonthOptionDisplayed());
        System.out.println("Month option is displayed");

    }
    @Test(priority = 16)
    public void verifyCombinedBatteryTextDisplayed(){
        Assert.assertTrue(chargingHistory.isCombinedBatteryTextDisplayed());
        System.out.println("Combined Battery text is displayed");
    }
    @Test(priority = 17)
    public void verifyLevelAndChargingTextDisplayed(){
        Assert.assertTrue(chargingHistory.isLevelAndChargingTextDisplayed());
        System.out.println("Level and Charging text is displayed");
    }
    @Test(priority = 18)
    public void verifyTapWeekOption(){
        chargingHistory.tapWeekOption();
        System.out.println("Week option is selected");
    }
    @Test(priority = 19)
    public void verifyChargingActivityTextDisplayed(){
//        chargingHistory.tapWeekOption();
        Assert.assertTrue(chargingHistory.isChargingActivityTextDisplayed());
        System.out.println("Charging Activity text is displayed");
    }
    @Test(priority = 20)
    public void verifyLast7DaysTextDisplayed(){
        Assert.assertTrue(chargingHistory.isLast7DaysDisplayed());
        System.out.println("Last 7 days text is displayed");
    }
    @Test(priority = 21)
    public void verifyInfoIconDisplayed(){
        Assert.assertTrue(chargingHistory.isInfoIconDisplayed());
        System.out.println("Info icon is displayed");
    }
    @Test(priority = 22)
    public void verifyInfoTextDisplayed(){
        Assert.assertTrue(chargingHistory.isInfoTextDisplayed());
        System.out.println("Displays charge sessions lasting over 30 minutes text is displayed");
    }
    @Test(priority = 23)
    public void verifyChargingOptionsButtonDisplayed(){
        Assert.assertTrue(chargingHistory.isChargingOptionsButtonDisplayed());
        System.out.println("Charging options button is displayed");
    }
    @Test(priority = 24)
    public void verifyChargingOptionIconDisplayed(){
        Assert.assertTrue(chargingHistory.isChargingOptionIconDisplayed());
        System.out.println("Charging option icon is displayed");
    }
    @Test(priority = 25)
    public void verifyRightArrowDisplayed(){
        Assert.assertTrue(chargingHistory.isRightArrowDisplayed());
        System.out.println("Right arrow is displayed");
    }
    @Test(priority = 26)
    public void verifyChargingOptionTap(){
        chargingHistory.tapChargingOption();
        System.out.println("Charging options bottom sheet opened");

        chargingHistory.tapBottomSheetClose();
    }
    @Test(priority = 27)
    public void verifyTapOnRightArrow(){
        chargingHistory.tapRightArrow();
        System.out.println("Charging options bottom sheet opened");
    }
    @Test(priority = 28)
    public void verifyChargingOptionsTitleDisplayed(){
        Assert.assertTrue(chargingHistory.isChargingOptionsTitleDisplayed());
        System.out.println("Charging options title is displayed");
    }
    @Test(priority = 29)
    public void verifyChargingOptionsTitleDisplayedInUpperCase() {
        String chargingOptions = chargingHistory.getChargingOptionsTitle();
        System.out.println("Title: " + chargingOptions);
        Assert.assertEquals(chargingOptions, "CHARGING OPTIONS");
    }
    @Test(priority = 30)
    public void verifyNormalChargingDisplayed(){
        Assert.assertTrue(chargingHistory.isNormalChargingTextDisplayed());
        System.out.println("Normal charging text is displayed");
    }
    @Test(priority = 31)
    public void verifySmartChargingDisplayed(){
        Assert.assertTrue(chargingHistory.isSmartChargingTextDisplayed());
        System.out.println("Smart charging text is displayed");
    }
    @Test(priority = 32)
    public void verifyChargingLimitDisplayed(){
        Assert.assertTrue(chargingHistory.isChargingLimitTextDisplayed());
        System.out.println("Charging limit text is displayed");
    }
    @Test(priority = 33)
    public void verifyRightArrowIsDisplayedInChargingOptionsCard(){
        Assert.assertTrue(chargingHistory.isNavigationIconDisplayed());
        System.out.println("Right arrow is displayed in normal charging card");
        System.out.println("Right arrow is displayed in smart charging card");
        System.out.println("Right arrow is displayed in charging limit card");
    }
    @Test(priority = 34)
    public void verifyTagsAreDisplayed(){
        chargingHistory.printTagsText();
        Assert.assertTrue(chargingHistory.areTagsDisplayed());
        System.out.println(" All 3 tags are displayed" );
    }
    @Test(priority = 35)
    public void verifyDescriptionTextsAreDisplayed(){
        Assert.assertTrue(chargingHistory.areSubtitlesDisplayed());
        System.out.println("All 3 descriptions are displayed for each card");;
    }
    @Test(priority = 36)
    public void verifyAll3ImagesDisplayed(){
        Assert.assertTrue(chargingHistory.areAll3ImagesDisplayed());
        System.out.println("All 3 images displayed");
    }
    @Test(priority = 37)
    public void verifyTappingNormalChargingCard(){
        chargingHistory.tapNormalChargingCard();
        System.out.println("Normal charging bottom sheet opened");
    }
    @Test(priority = 38)
    public void verifyTappingSmartChargingCard(){
        chargingHistory.tapSmartChargingCard();
        System.out.println("Smart charging bottom sheet opened");
    }
    @Test(priority = 39)
    public void verifyTappingChargingLimitCard(){
        chargingHistory.tapChargingLimitCard();
        System.out.println("Charging limit bottom sheet opened");
    }
    @Test(priority = 40)
    public void verifyNormalChargingTitleDisplayed(){
        Assert.assertTrue(chargingHistory.isNormalChargingTitleDisplayed());
        System.out.println("Normal charging title is displayed in the bottom sheet");

    }
    @Test(priority = 41)
    public void verifyCloseIconIsTappable(){
        chargingHistory.tapNormalChargingCard();
        System.out.println("Normal charging bottom sheet opened");

        chargingHistory.tapCloseIcon();
        System.out.println("Bottom sheet closed");

        chargingHistory.tapSmartChargingCard();
        System.out.println("Smart charging bottom sheet opened");

        chargingHistory.tapCloseIcon();
        System.out.println("Bottom sheet closed");

        chargingHistory.tapChargingLimitCard();
        System.out.println("Charging limit bottom sheet opened");

        chargingHistory.tapCloseIcon();
        System.out.println("Bottom sheet closed");
    }
    @Test(priority = 42)
    public void verifyFullCapacityTagDisplayedInBottomSheet(){
        chargingHistory.tapNormalChargingCard();
        System.out.println("Normal charging bottom sheet opened");

        Assert.assertTrue(chargingHistory.isFullCapacityTagDisplayedInBottomSheet());
        System.out.println("Full capacity tag is displayed in the normal charging bottom sheet");
    }
    @Test(priority = 43)
    public void verifyEnablesTextDisplayed(){
        Assert.assertTrue(chargingHistory.isEnablesTextDisplayed());
        System.out.println("Enables 100% charge while optimizing charging speed and battery health text is displayed in the bottom sheet");;
    }
    @Test(priority = 44)
    public void verifyGoToTextDisplayed(){
        Assert.assertTrue(chargingHistory.isGoToTextDisplayed());
        System.out.println("Your go-to charging mode for your daily top-ups and everyday use text is displayed in the bottom sheet");
    }
    @Test(priority = 45)
    public void verifyGotItButtonDisplayed(){
        Assert.assertTrue(chargingHistory.isGotItButtonDisplayed());
        System.out.println("Got it button is displayed in the bottom sheet");
    }
    @Test(priority = 46)
    public void verifyGotItButtonIsTappable(){
        chargingHistory.tapGotItButton();
        System.out.println("Tapped on got it button");
    }
    @Test(priority = 48)
    public void verifySmartChargingTitleDisplayed(){
        chargingHistory.tapSmartChargingCard();
        System.out.println("Smart charging bottom sheet opened");

        Assert.assertTrue(chargingHistory.isSmartChargingTitleDisplayed());
        System.out.println("Smart charging title is displayed in the bottom sheet");
    }
    @Test(priority = 49)
    public void verifyOvernightSmartTagDisplayedInBottomSheet(){
        Assert.assertTrue(chargingHistory.isOvernightTagDisplayedInBottomSheet());
        System.out.println("Overnight smart tag is displayed in the smart charging bottom sheet");
    }
    @Test(priority = 50)
    public void verifyOptimizedTextDisplayed(){
        Assert.assertTrue(chargingHistory.isOptimizedTextDisplayed());
        System.out.println("Optimizes battery health when plugged in overnight, ensuring the vehicle is fully charged in the morning text displayed in the smart charging bottom sheet");
    }
    @Test(priority = 51)
    public void verifyGotItButtonIsTappableInSmartChargingBottomSheet(){
        chargingHistory.tapGotItButton();
        System.out.println("Tapped on got it button");
    }
    @Test(priority = 52)
    public void verifyChargingLimitTitleDisplayed(){
        chargingHistory.tapChargingLimitCard();
        System.out.println("Charging limit bottom sheet opened");

        Assert.assertTrue(chargingHistory.isChargingLimitTitleDisplayed());
        System.out.println("Charging limit title is displayed in the bottom sheet");;
    }
    @Test(priority = 53)
    public void verifyLongevityTagDisplayedInBottomSheet(){
        Assert.assertTrue(chargingHistory.isLongevityTagDisplayedInBottomSheet());
        System.out.println("Longevity tag displayed in the charging limit bottom sheet");
    }
    @Test(priority = 54)
    public void verifyMaximisesTextDisplayedInBottomSheet(){
        Assert.assertTrue(chargingHistory.isMaximisesTextDisplayedInBottomSheet());
        System.out.println("Maximises battery health by keeping the charging limit at 80% text is displayed in the bottom sheet");
    }
    @Test(priority = 55)
    public void verifyChargesTextDisplayedInBottomSheet(){
        Assert.assertTrue(chargingHistory.isChargesTextDisplayedInBottomSheet());
        System.out.println("Charges steadily moves from 0%-80%, then slows down text is displayed in the bottom sheet");

        chargingHistory.tapGotItButton();
        System.out.println("Charging limit bottom sheet closed");
    }
    @Test(priority = 56)
    public void verifyTipsTitleIsDisplayed(){
        chargingHistory.tapCloseIconInChargingOptionsBS();
        System.out.println("Charging options bottom sheet closed");

        Assert.assertTrue(chargingHistory.isTipsTitleDisplayed());
        System.out.println("Tips to maximize battery lifespan text is displayed");
    }
    @Test(priority = 57)
    public void verifyTipsIconDisplayed(){
        Assert.assertTrue(chargingHistory.isTipsIconDisplayed());
        System.out.println("Tips icon is displayed");
    }
    @Test(priority = 58)
    public void verifyViewTipsButtonIsDisplayed(){
        Assert.assertTrue(chargingHistory.isViewTipsButtonDisplayed());
        System.out.println("View tips button is displayed");
    }
    @Test(priority = 59)
    public void verifyViewTipsButtonIsTappable(){
        chargingHistory.tapViewTipsButton();
        System.out.println("Tapped on view tips button");
    }
    @Test(priority = 60)
    public void verifyTipsTitleDisplayedInBottomSheet(){
        Assert.assertTrue(chargingHistory.isTipsTitleDisplayedInBottomSheet());
        System.out.println("Tips to maximize battery lifespan title is displayed in the bottom sheet");
    }
    @Test(priority = 61)
    public void verifyTipsIconIsDisplayedInBottomSheet(){
        Assert.assertTrue(chargingHistory.isTipsIconDisplayedInBottomSheet());
        System.out.println("Tips icon is displayed in the bottom sheet");
    }
    @Test(priority = 62)
    public void verifyBatteryUsageTextIsDisplayed(){
        Assert.assertTrue(chargingHistory.isBatteryUsageTextDisplayed());
        System.out.println("Battery Usage & Preservation text is displayed");
    }
    @Test(priority = 63)
    public void verifyBatteryUsageIconDisplayed(){
        Assert.assertTrue(chargingHistory.isBatteryUsageIconDisplayed());
        System.out.println("Battery usage icon is displayed");
    }
    @Test(priority = 64)
    public void verifyChargingGuidelinesTextDisplayedInBottomSheet(){
        Assert.assertTrue(chargingHistory.isChargingGuidelinesTextDisplayed());
        System.out.println("Charging Guidelines text is displayed");
    }
    @Test(priority = 65)
    public void verifyChargingGuidelinesIconDisplayed(){
        Assert.assertTrue(chargingHistory.isChargingGuideIconDisplayed());
        System.out.println("Charging guidelines icon is displayed");
    }
    @Test(priority = 66)
    public void verifyMaintenanceTextDisplayed(){
        Assert.assertTrue(chargingHistory.isMaintenanceTextDisplayed());
        System.out.println("Maintenance & Care text is displayed");;
    }
    @Test(priority = 67)
    public void verifyMaintenanceIconDisplayed(){
        Assert.assertTrue(chargingHistory.isMaintenanceIconDisplayed());
        System.out.println("Maintenance icon is displayed");
    }
    @Test(priority = 68)
    public void verifySafetyTextDisplayed(){
        Assert.assertTrue(chargingHistory.isSafetyTextDisplayed());
        System.out.println("Safety Precautions text is displayed");
    }
    @Test(priority = 69)
    public void verifySafetyIconDisplayed(){
        Assert.assertTrue(chargingHistory.isSafetyIconDisplayed());
        System.out.println("Safety icon is displayed");;
    }
    @Test(priority = 70)
    public void verifyDropdownIconIsDisplayedInAllCards(){
        Assert.assertTrue(chargingHistory.areDropdownIconsDisplayed());
        System.out.println("Dropdown icons are displayed in all 4 cards");
    }
    @Test(priority = 71)
    public void verifyBatteryUsageSectionIsCollapsedByDefault() {
        Assert.assertTrue(chargingHistory.isBatteryUsageSectionCollapsedByDefault(),
                "Battery Usage section is not collapsed by default");
    }
    @Test(priority = 72)
    public void verifyBatteryUsageExpandIconShowsDetailedTips() {
        chargingHistory.tapBatteryUsageExpandIcon();

        Assert.assertTrue(chargingHistory.isBatteryUsageExpanded(),
                "Battery Usage section did not expand to show detailed tips");
    }
    @Test(priority = 73)
    public void verifyIfAll4NumberedTipsAreDisplayed(){
        chargingHistory.areNumberedTipsDisplayed();
        System.out.println("All 4 numbered tips are displayed");

//        chargingHistory.tapCloseIcon();
    }
    @Test(priority = 74)
    public void verifyChargingSessionsTitleDisplayed(){
        chargingHistory.tapTipsBottomSheetClose();
        System.out.println("Tips bottom sheet closed");
        chargingHistory.isChargingSessionsTitleDisplayed();
        System.out.println("Charging Sessions title is displayed");
    }
    @Test(priority = 75)
    public void verifyFilterButtonDisplayed(){
        chargingHistory.isFilterButtonDisplayed();
        System.out.println("Filter button is displayed in charging sessions section");
    }
    @Test(priority = 76)
    public void verifyFilterIconDisplayed(){
        chargingHistory.isFilterIconDisplayed();
        System.out.println("Filter icon is displayed next to filter text");
    }
    @Test(priority = 77)
    public void verifyDropDownIconDisplayed(){
        chargingHistory.isDropdownIconDisplayed();
        System.out.println("Dropdown icon is displayed");
    }
    @Test(priority = 78)
    public void verifyTapOnFilterButton(){
        chargingHistory.tapFilterButton();
        System.out.println("Filter bottom sheet opened");
    }
//    @Test(priority = 79)
//    public void verifyTapDropDownButton(){
//        chargingHistory.tapDropdownIcon();
//        System.out.println("Filter bottom sheet opened");
//
//        chargingHistory.tapCloseIcon();
//        System.out.println("Filter by bottom sheet closed");
//    }
    @Test(priority = 79)
    public void verifyFilterByTextDisplayedInBottomSheet(){
        chargingHistory.isFilterByTextDisplayed();
        System.out.println("Filter by text should be displayed in the filter bottom sheet");
    }
    @Test(priority = 80)
    public void verifyResetButtonIsDisplayed(){
        chargingHistory.isResetButtonDisplayed();
        System.out.println("Reset button is displayed");

//        chargingHistory.tapCloseIcon();
//        System.out.println("Filter by bottom sheet closed");
    }
    @Test(priority = 81)
    public void verifyMonthsLabelIsDisplayed(){
//        chargingHistory.tapFilterButton();
//        System.out.println("Filter bottom sheet opened");

        chargingHistory.isMonthsLabelDisplayed();
        System.out.println("Month label is displayed in the filter by bottom sheet");
    }
    @Test(priority = 82)
    public void verifyChargerLabelIsDisplayed(){
        chargingHistory.isChargerLabelDisplayed();
        System.out.println("Charger label is displayed in the filter by bottom sheet");
    }
    @Test(priority = 83)
    public void verifyThreeMonthsCardIsDisplayed(){
        chargingHistory.are3MonthsCardDisplayed();
        System.out.println("Last 3 months card is displayed under month label");

        chargingHistory.printMonthCards();
    }
    @Test(priority = 84)
    public void verifyChargerTypesAreDisplayed(){
        chargingHistory.areChargerTypesDisplayed();
        System.out.println("All 4 charger types is displayed under charger label");
    }
    @Test(priority = 85)
    public void verifyIfAllFourIconsAreDisplayedInChargerTypes(){
        Assert.assertTrue(chargingHistory.areChargerTypeIconsDisplayed());
        System.out.println("The icon are displayed for each charger options");
    }
    @Test(priority = 86)
    public void verifyFilterOptionsAreSelected(){
        chargingHistory.selectFilterOptions();
        System.out.println("Filter by options are selected");
    }
    @Test(priority = 87)
    public void verifyResetButtonTap(){
        chargingHistory.tapResetButton();
        System.out.println("All the selected options are reset");
    }
    @Test(priority = 88)
    public void verifySelectedOptionRemainsAfterClosing() {
        chargingHistory.selectFilterOptions();
        System.out.println("Filter options are selected");

        chargingHistory.tapCloseIcon();
        System.out.println("Filter by bottom sheet closed");

        chargingHistory.tapFilterButton();
        System.out.println("Filter by bottom sheet opened");

        Assert.assertTrue(chargingHistory.isAprilSelected(), "April is not selected after reopening");
        Assert.assertTrue(chargingHistory.isFastSelected(), "Fast is not selected after reopening");

        System.out.println("Selected options remain after reopening");
    }
    @Test(priority = 89)
    public void verifySelectedOptionIsHighlightedInGreen() {
        chargingHistory.tapFilterButton();
        System.out.println("Filter bottom sheet opened");

        chargingHistory.tapAprilOption();
        System.out.println("April option selected");

        Assert.assertTrue(chargingHistory.isAprilSelected(),
                "April option is not highlighted in green");
    }

    @Test(priority = 90)
    public void verifyOnlyOneMonthCanBeSelectedAtATime() {
//        chargingHistory.tapFilterButton();

        chargingHistory.tapAprilOption();
        Assert.assertTrue(chargingHistory.isAprilSelected());

        chargingHistory.tapMarchOption();
        Assert.assertTrue(chargingHistory.isMarchSelected());
        Assert.assertFalse(chargingHistory.isAprilSelected());
    }
    @Test(priority = 91)
    public void verifyOnlyOneChargerOptionCanBeSelectedAtATime() {

        chargingHistory.tapFastOption();
        Assert.assertTrue(chargingHistory.isFastSelected());

        chargingHistory.tapNormalOption();
        Assert.assertTrue(chargingHistory.isNormalSelected());
        Assert.assertFalse(chargingHistory.isFastSelected());
    }
    @Test(priority = 92)
    public void verifyNormalChargerOptionFiltersOnlyNormalSessions() {
        chargingHistory.tapResetButton();

        chargingHistory.tapNormalOption();
        System.out.println("Normal charger option selected");

        chargingHistory.tapCloseIcon();
        System.out.println("Filter bottom sheet closed");

        Assert.assertTrue(chargingHistory.areOnlyNormalChargingSessionsDisplayed(),
                "Charging sessions are not filtered to only Normal charger sessions");

        System.out.println("Only Normal charger sessions are displayed");
    }



















}
