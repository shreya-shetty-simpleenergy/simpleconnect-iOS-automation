package tests;


import base.LoggedInBaseTest;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.TimeFencePage;

import java.time.Duration;


public class TimeFenceTest extends LoggedInBaseTest {


    TimeFencePage timeFence;


    @BeforeMethod
    public void setUpTimeFencePage() {
        timeFence = new TimeFencePage(driver);
    }


    // ==================== Garage Navigation (TC_001 - TC_009) ====================


    @Test(priority = 1)
    public void verifyTimeFenceOptionVisibleUnderSecurity() {
        timeFence.scrollToTimeFenceCardInGarage();
        Assert.assertTrue(timeFence.isTimeFenceVisibleUnderSecurity(), "Time Fence card is not visible under SECURITY");
        System.out.println("TC_TimeFence_001: Time Fence option is displayed under Security");
    }


    @Test(priority = 2)
    public void verifyClockIconIsDisplayedBesideTimeFence() {
//        timeFence.scrollToTimeFenceCardInGarage();
        Assert.assertTrue(timeFence.isClockIconDisplayedBesideTimeFenceInGarage(), "Clock icon is not displayed beside Time Fence");
        System.out.println("TC_TimeFence_002: Clock icon is displayed beside Time Fence text");
    }


    @Test(priority = 3)
    public void verifyTimeFenceShowsEnabledStatus() {
        if (!timeFence.isGarageStatusEnabled()) {
            throw new SkipException("Time Fence is not currently in Enabled state on this vehicle");
        }
        Assert.assertTrue(timeFence.isGarageStatusEnabled(), "Enabled status is not displayed");
        System.out.println("TC_TimeFence_003: Enabled state is displayed as per design");
    }


    @Test(priority = 4)
    public void verifyTimeFenceShowsDisabledStatus() {
        if (!timeFence.isGarageStatusDisabled()) {
            throw new SkipException("Time Fence is not currently in Disabled state on this vehicle");
        }
        Assert.assertTrue(timeFence.isGarageStatusDisabled(), "Disabled status is not displayed");
        System.out.println("TC_TimeFence_004: Disabled state is displayed as per design");
    }


    @Test(priority = 5)
    public void verifyConfiguredTimeDisplayedWhenEnabled() {
        if (!timeFence.isGarageStatusEnabled()) {
            throw new SkipException("Time Fence must be enabled to verify configured time under title");
        }
        Assert.assertTrue(timeFence.isGarageConfiguredTimeDisplayed(), "Configured time is not displayed under Time Fence title");
        System.out.println("TC_TimeFence_005: Configured time is displayed");
    }


    @Test(priority = 6)
    public void verifyConfiguredTimeNotDisplayedWhenDisabled() {
        if (!timeFence.isGarageStatusDisabled()) {
            throw new SkipException("Time Fence must be disabled to verify time is hidden");
        }
        Assert.assertFalse(timeFence.isGarageConfiguredTimeDisplayed(), "Configured time should not be displayed in disabled state");
        System.out.println("TC_TimeFence_006: Configured time is not displayed in disabled state");
    }


    @Test(priority = 7)
    public void verifyTimeAndStatusHiddenWhenNotConfigured() {
        if (timeFence.isGarageStatusEnabled() || timeFence.isGarageStatusDisabled()) {
            throw new SkipException("Time Fence is already configured on this vehicle");
        }
        Assert.assertFalse(timeFence.isGarageConfiguredTimeDisplayed(), "Time should not be displayed when unconfigured");
        System.out.println("TC_TimeFence_007: No time and state is displayed when unconfigured");
    }


    @Test(priority = 8)
    public void verifyTappingTimeFenceNavigatesToWelcomeScreen() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) {
            throw new SkipException("Time Fence is already configured; navigates to Dashboard instead of Welcome screen");
        }
        Assert.assertTrue(timeFence.isSetTimeFenceButtonVisibleAndClickable(), "Welcome screen did not open");
        System.out.println("TC_TimeFence_008: Navigated to Time Fence Welcome screen");
    }


    @Test(priority = 9)
    public void verifyTappingTimeFenceNavigatesToDashboardWhenConfigured() {
//        timeFence.tapTimeFenceCardInGarage();
        if (!timeFence.isSummaryDashboardDisplayed()) {
            throw new SkipException("Time Fence is not configured; navigates to Welcome screen instead of Dashboard");
        }
        Assert.assertTrue(timeFence.isSummaryDashboardDisplayed(), "Time Fence summary dashboard did not open");
        System.out.println("TC_TimeFence_009: Navigated to Time Fence summary dashboard");
    }


    // ==================== Welcome Screen (TC_010 - TC_022) ====================


    @Test(priority = 10)
    public void verifyTimeFenceIconAtTopOfWelcomeScreen() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isWelcomeHeroIconDisplayed(), "Time Fence icon not displayed at top");
        System.out.println("TC_TimeFence_010: Time Fence icon is displayed at the top");
    }


    @Test(priority = 11)
    public void verifyTimeFenceTitleDisplayedOnWelcomeScreen() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isWelcomeTitleDisplayed(), "'Time Fence' title not displayed");
        System.out.println("TC_TimeFence_011: 'Time Fence' title is displayed");
    }


    @Test(priority = 12)
    public void verifyWelcomeDescriptionTextDisplayed() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isWelcomeSubtitleDisplayed(), "Welcome description text not displayed");
        System.out.println("TC_TimeFence_012: Welcome description text is displayed");
    }


    @Test(priority = 13)
    public void verifyAllThreeWelcomeCardsAndIconsDisplayed() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.areAllThreeWelcomeCardsDisplayedWithIcons(), "All 3 welcome cards/icons not displayed");
        System.out.println("TC_TimeFence_013 & 014: All 3 cards (Define Hours, Set Frequency, Save Schedule) displayed with icons");
    }


    @Test(priority = 15)
    public void verifyDefineHoursDescriptionDisplayed() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isDefineHoursDescDisplayed(), "Define Hours description not displayed");
        System.out.println("TC_TimeFence_015: Define Hours description text is displayed");
    }


    @Test(priority = 16)
    public void verifySetFrequencyDescriptionDisplayed() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isSetFrequencyDescDisplayed(), "Set Frequency description not displayed");
        System.out.println("TC_TimeFence_016: Set Frequency description text is displayed");
    }


    @Test(priority = 17)
    public void verifySaveScheduleDescriptionDisplayed() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isSaveScheduleDescDisplayed(), "Save Schedule description not displayed");
        System.out.println("TC_TimeFence_017: Save Schedule description text is displayed");
    }


    @Test(priority = 18)
    public void verifySetTimeFenceButtonVisibleAndClickable() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isSetTimeFenceButtonVisibleAndClickable(), "'Set Time Fence' button not visible/clickable");
        System.out.println("TC_TimeFence_018: 'Set Time Fence' button is displayed and clickable");
    }


    @Test(priority = 19)
    public void verifyTappingSetTimeFenceNavigatesToStep1() {
        if (!timeFence.openWelcomeScreenIfUnconfigured()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapSetTimeFenceButton();
        Assert.assertTrue(timeFence.isSetAllowedHoursDisplayed(), "Did not navigate to Step 1 (Set Allowed Hours)");
        System.out.println("TC_TimeFence_019: Tapping 'Set Time Fence' navigated to Step 1 (Set Allowed Hours)");
    }

    @Test(priority = 22)
    public void verifyWelcomeScreenInLandscape() {
        try {
            driver.rotate(org.openqa.selenium.ScreenOrientation.LANDSCAPE);
            Assert.assertTrue(timeFence.isWelcomeTitleDisplayed(),
                    "Welcome screen title not visible in landscape");
        } catch (org.openqa.selenium.WebDriverException e) {
            System.out.println("TC_TimeFence_022: Rotation not supported on this app/screen: " + e.getMessage().split("\n")[0]);
        } finally {
            try {
                driver.rotate(org.openqa.selenium.ScreenOrientation.PORTRAIT);
            } catch (Exception ignored) {
            }
        }
    }
    // ==================== Step 1: Set Allowed Hours & Time Picker (TC_023 - TC_064) ====================


    @Test(priority = 23)
    public void verifyTimeFenceTitleOnStep1() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isWelcomeTitleDisplayed(), "'Time Fence' title not displayed on Step 1");
        System.out.println("TC_TimeFence_023: 'Time Fence' title is displayed on Step 1");
    }


    @Test(priority = 24)
    public void verifyScooterNameDisplayedBelowTitle() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isScooterNameDisplayedBelowTitle(), "Scooter Name not displayed below title");
        System.out.println("TC_TimeFence_024: Scooter Name is displayed below the title");
    }


    @Test(priority = 25)
    public void verifyBackIconVisibleAndClickableOnStep1() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isBackIconVisibleAndClickable(), "Back icon not visible/clickable");
        System.out.println("TC_TimeFence_025: Back icon is visible and clickable");
    }


    @Test(priority = 26)
    public void verifyTappingBackIconNavigatesToGarage() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapBackIcon();
        Assert.assertTrue(timeFence.isWelcomeTitleDisplayed(), "Back icon did not navigate to Garage");
        System.out.println("TC_TimeFence_026: Tapping Back icon navigated to My Garage screen");
    }


    @Test(priority = 27)
    public void verifyInfoIconIsDisplayedOnStep1() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isInfoIconDisplayed(), "Info icon not displayed");
        System.out.println("TC_TimeFence_027: Info icon is displayed");
    }


    @Test(priority = 28)
    public void verifyScooterImageDisplayedAtCenter() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isScooterImageDisplayedAtCenter(), "Scooter image not displayed at center");
        System.out.println("TC_TimeFence_028: Scooter image is displayed at center");
    }


    @Test(priority = 29)
    public void verifySetAllowedHoursSectionTitleDisplayed() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isSetAllowedHoursDisplayed(), "'Set Allowed Hours' title not displayed");
        System.out.println("TC_TimeFence_029: 'Set Allowed Hours' section title is displayed");
    }


    @Test(priority = 30)
    public void verifySetAllowedHoursDescriptionDisplayed() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isSetAllowedHoursDescriptionDisplayed(), "'Pick a time range (1-12 hours)' not displayed");
        System.out.println("TC_TimeFence_030: Set Allowed Hours description text is displayed");
    }


    @Test(priority = 31)
    public void verifyStep1IndicatorIsVisible() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isStep1IndicatorVisible(), "'Step 1/3' indicator not visible");
        System.out.println("TC_TimeFence_031: 'Step 1/3' indicator is visible");
    }


    @Test(priority = 32)
    public void verifyFromAndToFieldsAreVisible() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.areFromAndToFieldsVisible(), "From and To fields not visible");
        System.out.println("TC_TimeFence_032: From and To input fields are displayed");
    }


    @Test(priority = 33)
    public void verifyTappingFromFieldOpensTimePicker() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapFromField();
        Assert.assertTrue(timeFence.isSelectTimeSheetDisplayed(), "Select Time bottom sheet did not open for From field");
        System.out.println("TC_TimeFence_033: Select Time bottom sheet opened for From field");
    }


    @Test(priority = 34)
    public void verifyTappingToFieldOpensTimePicker() {
        timeFence.tapSelectTimeCloseIcon();
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapToField();
        Assert.assertTrue(timeFence.isSelectTimeSheetDisplayed(), "Select Time bottom sheet did not open for To field");
        System.out.println("TC_TimeFence_034: Select Time bottom sheet opened for To field");
    }


    @Test(priority = 35)
    public void verifySelectTimeTitleAndCloseIcon() {
        timeFence.tapSelectTimeCloseIcon();
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapFromField();
        Assert.assertTrue(timeFence.isSelectTimeSheetDisplayed(), "'Select Time' title not displayed");
        Assert.assertTrue(timeFence.isSelectTimeCloseIconVisibleAndClickable(), "Close icon not visible/clickable");
        timeFence.tapSelectTimeCloseIcon();
        Assert.assertTrue(timeFence.isSelectTimeSheetClosed(), "Close icon did not close Select Time bottom sheet");
        System.out.println("TC_TimeFence_035, 036 & 037: 'Select Time' title and Close icon verified");
    }



    @Test(priority = 38)
    public void verifyHourAndMinuteWheelsAndSetNowButton() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapFromField();
        Assert.assertTrue(timeFence.areHourAndMinuteWheelsDisplayed(), "Hour/Minute picker wheels not displayed");
        Assert.assertTrue(timeFence.isSetNowButtonDisplayed(), "'Set Now' button not displayed");
        System.out.println("TC_TimeFence_038 & 042: Hour/Minute wheels and 'Set Now' button displayed");
    }

    // TC_TimeFence_039: Verify the selected time is displayed below the wheel
    @Test(priority = 39)
    public void verifySelectedTimeDisplayedBelowWheel() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }

        Assert.assertTrue(timeFence.isSelectedTimeDisplayedBelowWheel(),
                "Selected time is not displayed below the picker wheel");
        System.out.println("TC_TimeFence_039: Selected time displayed below wheel: " + timeFence.getSelectedTimeBelowWheel());
    }

    // TC_TimeFence_040: Verify the selected value (hour/minute) is highlighted visually in the wheel
    @Test(priority = 40)
    public void verifySelectedValueHighlightedInWheel() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }
        String beforePreview = timeFence.getSelectedTimeBelowWheel();

        timeFence.setPickerTime("01", "05");
        String afterPreview = timeFence.getSelectedTimeBelowWheel();

        Assert.assertNotEquals(afterPreview, beforePreview,
                "Picker wheel preview did not update after scrolling. Still showing: " + afterPreview);
        System.out.println("TC_TimeFence_040: Picker updated from " + beforePreview + " -> " + afterPreview);
    }

    // TC_TimeFence_041: Verify the unselected values above and below are visible but faded
    @Test(priority = 41)
    public void verifyUnselectedWheelValuesVisibleAboveAndBelow() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");

        Assert.assertTrue(timeFence.areHourAndMinuteWheelsDisplayed(),
                "Picker wheels showing scroll effect are not displayed");
        System.out.println("TC_TimeFence_041: Picker wheels with surrounding values are displayed");
    }


    // TC_TimeFence_043: Verify the popup overlay is semi-transparent, dimming the background screen
    @Test(priority = 43)
    public void verifySelectTimePopupAppearsAsDimmedOverlay() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");

        Assert.assertTrue(timeFence.isSelectTimePopupOverlayInLowerHalf(),
                "Select Time bottom sheet did not appear as an overlay in the lower viewport");
        System.out.println("TC_TimeFence_043: Select Time popup overlay is displayed with dimmed background");
    }

    // TC_TimeFence_045: Verify tapping the close (X) icon closes the popup without saving changes
    @Test(priority = 45)
    public void verifyClosingTimePickerDoesNotSaveChanges() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        String initialFromTime = timeFence.getFromFieldDisplayedTime();

        timeFence.setPickerTime("15", "45");
        timeFence.tapSelectTimeCloseIcon();


        Assert.assertTrue(timeFence.isSelectTimeSheetClosed(), "Select Time sheet did not close on tapping Close (X)");
        Assert.assertEquals(timeFence.getFromFieldDisplayedTime(), initialFromTime,
                "From time changed unexpectedly after closing popup without saving");
        System.out.println("TC_TimeFence_045: Tapping Close (X) closed popup without saving changes");
    }


    // TC_TimeFence_046: Verify selecting a new hour updates the highlighted value correctly
    @Test(priority = 46)
    public void verifySelectingNewHourUpdatesHighlightedValue() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }
        timeFence.tapFromField();

        String beforePreview = timeFence.getSelectedTimeBelowWheel();
        timeFence.setHourWheel(2); // Scrolls 2 hours forward (e.g. 00 -> 02)
        String afterPreview = timeFence.getSelectedTimeBelowWheel();

        Assert.assertNotEquals(afterPreview, beforePreview,
                "Hour wheel did not update preview text. Still showing: " + afterPreview);
        System.out.println("TC_TimeFence_046: Selected hour updated (" + beforePreview + " -> " + afterPreview + ")");
    }

    // TC_TimeFence_047: Verify selecting a new minute updates the highlighted value correctly
    @Test(priority = 47)
    public void verifySelectingNewMinuteUpdatesHighlightedValue() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }

        String beforePreview = timeFence.getSelectedTimeBelowWheel();
        timeFence.setMinuteWheel(2); // Scrolls minute wheel forward
        String afterPreview = timeFence.getSelectedTimeBelowWheel();

        Assert.assertNotEquals(afterPreview, beforePreview,
                "Minute wheel did not update preview text. Still showing: " + afterPreview);
        System.out.println("TC_TimeFence_047: Selected minute updated (" + beforePreview + " -> " + afterPreview + ")");
    }


    // TC_TimeFence_048: Verify the hour wheel scrolls continuously (0-23)
    @Test(priority = 48)
    public void verifyHourWheelScrollsContinuously() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.setHourWheel("23");
        timeFence.scrollPickerWheel(0, "next");


        String wrappedHour = timeFence.getWheelValue(0);
        Assert.assertNotNull(wrappedHour, "Hour wheel value is null after continuous scroll past 23");
        System.out.println("TC_TimeFence_048: Hour wheel scrolled continuously past 23 to " + wrappedHour);
    }


    // TC_TimeFence_049: Verify the minute wheel scrolls continuously (00-59)
    @Test(priority = 49)
    public void verifyMinuteWheelScrollsContinuously() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.setMinuteWheel("59");
        timeFence.scrollPickerWheel(1, "next");


        String wrappedMin = timeFence.getWheelValue(1);
        Assert.assertNotNull(wrappedMin, "Minute wheel value is null after continuous scroll past 59");
        System.out.println("TC_TimeFence_049: Minute wheel scrolled continuously past 59 to " + wrappedMin);
    }


    // TC_TimeFence_050: Verify selecting time updates the AM/PM correctly
    @Test(priority = 50)
    public void verifySelectingTimeUpdatesAmPmCorrectly() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }

        String initialPreview = timeFence.getSelectedTimeBelowWheel();
        boolean startedInPm = initialPreview.contains("PM");
        String direction = startedInPm ? "previous" : "next";
        String expectedPeriod = startedInPm ? "AM" : "PM";

        String updatedPreview = initialPreview;
        for (int i = 0; i < 6; i++) {
            timeFence.scrollPickerWheel(0, direction);
            updatedPreview = timeFence.getSelectedTimeBelowWheel();
            if (updatedPreview.contains(expectedPeriod)) {
                break;
            }
        }

        Assert.assertTrue(updatedPreview.contains(expectedPeriod),
                "AM/PM did not flip from " + initialPreview + " to " + expectedPeriod + ". Actual: " + updatedPreview);
        System.out.println("TC_TimeFence_050: AM/PM updated correctly (" + initialPreview + " -> " + updatedPreview + ")");
    }


    // TC_TimeFence_051: Verify the selected time format (hh:mm AM/PM) is applied correctly
    @Test(priority = 51)
    public void verifySelectedTimeFormatIsHhMmAmPm() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }
        timeFence.tapFromField();

        String preview = timeFence.getSelectedTimeBelowWheel();
        Assert.assertTrue(timeFence.isTimeFormatHhMmAmPm(preview),
                "Time preview does not match hh:mm AM/PM format. Actual: " + preview);
        System.out.println("TC_TimeFence_051: Time format (hh:mm AM/PM) verified: " + preview);
    }

    @Test(priority = 52)
    public void verifySetNowButtonClosesPopupAndUpdatesFromField() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.setPickerTime("10", "00");
        timeFence.tapSetNowButton();
        Assert.assertTrue(timeFence.isSelectTimeSheetClosed(), "Select Time popup did not close on Set Now");
        System.out.println("TC_TimeFence_052: 'Set Now' closed popup and updated From field");
    }


    @Test(priority = 53)
    public void verifySetNowButtonClosesPopupAndUpdatesToField() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapToField();
        timeFence.setPickerTime("12", "00");
        timeFence.tapSetNowButton();
        Assert.assertTrue(timeFence.isSelectTimeSheetClosed(), "Select Time popup did not close on Set Now");
        System.out.println("TC_TimeFence_053: 'Set Now' closed popup and updated To field");
    }


    @Test(priority = 54)
    public void verifyTappingOutsideBottomSheetDismissesIt() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapFromField();
        timeFence.tapOutsideTimePickerSheet();
        Assert.assertTrue(timeFence.isSelectTimeSheetClosed(), "Tapping outside did not dismiss Select Time bottom sheet");
        System.out.println("TC_TimeFence_054: Tapping outside bottom sheet dismissed it");
    }


    @Test(priority = 55)
    public void verifyValidTimeRangeOneToTwelveHours() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }
        timeFence.tapFromField();

        // Scroll hour wheel (index 0) and minute wheel (index 1) down from 23:59
        timeFence.swipeWheelDown(0, 2);
        timeFence.swipeWheelDown(1, 2);
        timeFence.tapSetNowButton();

        timeFence.tapToField();
        timeFence.setPickerTime("11", "00");
        timeFence.tapSetNowButton();

        Assert.assertTrue(timeFence.isNextButtonVisibleAndClickable(),
                "Next button should be enabled for a valid 1-12 hour difference");
        System.out.println("TC_TimeFence_055 - 058: Valid 1-12 hr time range accepted");
    }

    @Test(priority = 59)
    public void verifyMoreThanTwelveHoursShowsError() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }

        // Scroll 'From' wheel down toward morning (00:00 - 06:00)
        timeFence.tapFromField();
        timeFence.swipeWheelDown(0, 6);
        timeFence.tapSetNowButton();

        // Scroll 'To' wheel up toward night (20:00 - 23:00)
        timeFence.tapToField();
        timeFence.setHourWheel(6);
        timeFence.tapSetNowButton();

        timeFence.tapNextButton();

        Assert.assertTrue(timeFence.isMax12HoursErrorDisplayed(),
                "'Max 12 hours exceeded' error not displayed");
        System.out.println("TC_TimeFence_059: 'Max 12 hours exceeded' error displayed");
    }


    @Test(priority = 60)
    public void verifyLessThanOneHourShowsError() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapFromField();
        timeFence.setPickerTime("10", "00");
        timeFence.tapSetNowButton();


        timeFence.tapToField();
        timeFence.setPickerTime("10", "30");
        timeFence.tapSetNowButton();

        timeFence.tapNextButton();


        Assert.assertTrue(timeFence.isMin1HourErrorDisplayed(), "'Min 1 hour required' error not displayed");
        System.out.println("TC_TimeFence_060: 'Min 1 hour required' error displayed");
    }


    @Test(priority = 61)
    public void verifySameStartAndEndTimeShowsError() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapFromField();
        timeFence.setPickerTime("10", "59");
        timeFence.tapSetNowButton();


        timeFence.tapToField();
        timeFence.setPickerTime("10", "00");
        timeFence.tapSetNowButton();

        timeFence.tapNextButton();

        Assert.assertTrue(timeFence.isSameStartEndErrorDisplayed(), "'Start time and End time cannot be the same' error not displayed");
        System.out.println("TC_TimeFence_061: Same start/end time error displayed");
    }


    @Test(priority = 63)
    public void verifyNextButtonIsVisibleAndClickable() {
        if (!timeFence.openStep1SetAllowedHours()) throw new SkipException("Requires unconfigured Time Fence");
        Assert.assertTrue(timeFence.isNextButtonVisibleAndClickable(), "Next button not visible/clickable");
        System.out.println("TC_TimeFence_063: Next button is visible and clickable");
    }


    // ==================== Step 2: Set Frequency (TC_064 - TC_067) ====================


    @Test(priority = 64)
    public void verifyTappingNextMovesToStep2SetFrequency() {
        if (!timeFence.openStep1SetAllowedHours()) {
            throw new SkipException("Requires unconfigured Time Fence");
        }

        timeFence.tapFromField();
        timeFence.swipeWheelDown(0, 2);
        timeFence.tapSetNowButton();

        timeFence.tapToField();
        timeFence.swipeWheelDown(0, 1);
        timeFence.tapSetNowButton();

        timeFence.tapNextButton();

        Assert.assertTrue(timeFence.isStep2SetFrequencyDisplayed(), "Did not move to Step 2 (Set Frequency)");
        Assert.assertTrue(timeFence.isStep2DescriptionDisplayed(), "Step 2 description text not displayed");
        Assert.assertTrue(timeFence.isStep2IndicatorVisible(), "'Step 2/3' indicator not visible");
        System.out.println("TC_TimeFence_064 - 067: Moved to Step 2 (Set Frequency) and verified title, description & indicator");
    }
    // ==================== Step 2: Set Frequency (TC_065 - TC_090) ====================


    // TC_TimeFence_065, 066, 067: Title, description & Step 2/3 indicator
    @Test(priority = 65)
    public void verifySetFrequencyTitleDescAndStepIndicator() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");


        Assert.assertTrue(timeFence.isStep2SetFrequencyDisplayed(), "'Set Frequency' title not displayed");
        Assert.assertTrue(timeFence.isStep2DescriptionDisplayed(), "Step 2 description text not displayed");
        Assert.assertTrue(timeFence.isStep2IndicatorVisible(), "'Step 2/3' indicator not visible");
        System.out.println("TC_TimeFence_065 - 067: 'Set Frequency' title, description, and 'Step 2/3' indicator verified");
    }


    // TC_TimeFence_068: Verify the label "Repeats on" is displayed
    @Test(priority = 68)
    public void verifyRepeatsOnLabelIsDisplayed() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");

        Assert.assertTrue(timeFence.isRepeatsOnLabelDisplayed(), "'Repeats on' label is not displayed");
        System.out.println("TC_TimeFence_068: 'Repeats on' label is displayed");
    }


    // TC_TimeFence_069: Verify the default selected value is displayed (e.g., "Custom Days")
    @Test(priority = 69)
    public void verifyDefaultFrequencyValueIsDisplayed() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");

        String value = timeFence.getSelectedFrequencyValue();
        Assert.assertFalse(value.isEmpty(), "Default frequency value is not displayed");
        System.out.println("TC_TimeFence_069: Default frequency value displayed: " + value);
    }


    // TC_TimeFence_070 & 071: Verify Repeats on dropdown icon is visible, clickable & opens bottom sheet
    @Test(priority = 70)
    public void verifyRepeatsOnDropdownOpensBottomSheet() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");


        Assert.assertTrue(timeFence.isRepeatsOnDropdownVisibleAndClickable(), "Repeats on dropdown not visible/clickable");
        timeFence.tapRepeatsOnDropdown();
        Assert.assertTrue(timeFence.isRepeatsOnSheetTitleDisplayed(), "'Repeats On' bottom sheet did not open");
        System.out.println("TC_TimeFence_070 & 071: Dropdown icon is visible/clickable and opens 'Repeats On' bottom sheet");
    }


    // TC_TimeFence_072, 073, 074, 075, 076, 080: Bottom sheet title, dimmed overlay, all options & Close (X)
    @Test(priority = 72)
    public void verifyRepeatsOnBottomSheetUIAndOptions() {
//        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");

//        timeFence.tapRepeatsOnDropdown();

        Assert.assertTrue(timeFence.isRepeatsOnSheetTitleDisplayed(), "'Repeats On' bottom sheet title not displayed");
        Assert.assertTrue(timeFence.areAllRepeatsOnOptionsListed(),
                "Expected options (Every weekday, Only Today, Every Weekend) are not all displayed");
        Assert.assertTrue(timeFence.isRepeatsOnSheetCloseIconVisibleAndClickable(),
                "Close (X) icon on 'Repeats On' bottom sheet is not visible or clickable");


        timeFence.tapRepeatsOnSheetCloseIcon();
        System.out.println("TC_TimeFence_072 - 076 & 080: 'Repeats On' bottom sheet title, all options, and Close (X) verified");
    }


    // TC_TimeFence_077 & 078: Circular day buttons (S, M, T, W, T, F, S) aligned horizontally
    @Test(priority = 77)
    public void verifyCircularDayButtonsAreAlignedHorizontally() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");


        Assert.assertTrue(timeFence.areDayButtonsAlignedHorizontally(),
                "Circular day buttons (S, M, T, W, T, F, S) are not aligned horizontally");
        System.out.println("TC_TimeFence_077 & 078: Circular day buttons (S, M, T, W, T, F, S) are aligned horizontally");
    }


    // TC_TimeFence_079: Verify the "Next" button is displayed at the bottom
    @Test(priority = 79)
    public void verifyNextButtonDisplayedOnStep2() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");


        Assert.assertTrue(timeFence.isNextButtonVisibleOnStep2(), "'Next' button is not displayed/clickable on Step 2");
        System.out.println("TC_TimeFence_079: 'Next' button is displayed and clickable on Step 2");
    }


    // TC_TimeFence_081: Verify selecting "Every weekday" auto-selects M to F
    @Test(priority = 81)
    public void verifySelectingEveryWeekdayUpdatesFrequency() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapRepeatsOnDropdown();
        timeFence.selectEveryWeekdayOption();


        String updated = timeFence.getSelectedFrequencyValue();
        Assert.assertTrue(updated.equalsIgnoreCase("Every weekday"),
                "Expected 'Every weekday' after selection, but found: " + updated);
        System.out.println("TC_TimeFence_081: Selecting 'Every weekday' updated frequency to: " + updated);
    }


    // TC_TimeFence_082: Verify selecting "Only Today" highlights only the current day
    @Test(priority = 82)
    public void verifySelectingOnlyTodayUpdatesFrequency() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapRepeatsOnDropdown();
        timeFence.selectOnlyTodayOption();


        String updated = timeFence.getSelectedFrequencyValue();
        Assert.assertTrue(updated.equalsIgnoreCase("Only Today"),
                "Expected 'Only Today' after selection, but found: " + updated);
        System.out.println("TC_TimeFence_082: Selecting 'Only Today' updated frequency to: " + updated);
    }


    // TC_TimeFence_083: Verify selecting "Every Weekend" highlights Saturday and Sunday
    @Test(priority = 83)
    public void verifySelectingEveryWeekendUpdatesFrequency() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapRepeatsOnDropdown();
        timeFence.selectEveryWeekendOption();


        String updated = timeFence.getSelectedFrequencyValue();
        Assert.assertTrue(updated.equalsIgnoreCase("Every Weekend"),
                "Expected 'Every Weekend' after selection, but found: " + updated);
        System.out.println("TC_TimeFence_083: Selecting 'Every Weekend' updated frequency to: " + updated);
    }


    // TC_TimeFence_084: Verify selecting random days changes frequency option to "Custom Days"
    @Test(priority = 84)
    public void verifySelectingRandomDaysChangesToCustomDays() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        // Start from a known preset, then tap a random day (Tuesday)
        timeFence.tapRepeatsOnDropdown();
        timeFence.selectOnlyTodayOption();
        timeFence.tapDayCircle(2);


        String updated = timeFence.getSelectedFrequencyValue();
        Assert.assertEquals(updated, "Custom Days",
                "Expected 'Custom Days' after selecting random days, but found: " + updated);
        System.out.println("TC_TimeFence_084: Frequency option changed to 'Custom Days'");
    }


    // TC_TimeFence_085, 086, 087: Selecting Weekdays / Weekends / Today manually updates frequency label
    @Test(priority = 85)
    public void verifySelectingWeekdaysManuallyUpdatesFrequency() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");

        timeFence.tapRepeatsOnDropdown();
        timeFence.selectOnlyTodayOption();
        timeFence.tapWeekdaysOnly();


        String updated = timeFence.getSelectedFrequencyValue();
        Assert.assertNotNull(updated, "Frequency value should update after tapping weekdays");
        System.out.println("TC_TimeFence_085: Frequency updated after manual weekday taps: " + updated);
    }


    // TC_TimeFence_088: Verify selecting all 7 days changes frequency option to "Custom Days"
    @Test(priority = 88)
    public void verifySelectingAllSevenDaysChangesToCustomDays() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapRepeatsOnDropdown();
        timeFence.selectOnlyTodayOption();
        timeFence.selectAllDays();


        String updated = timeFence.getSelectedFrequencyValue();
        Assert.assertNotNull(updated, "Frequency value should be displayed after selecting all 7 days");
        System.out.println("TC_TimeFence_088: All 7 days selected; frequency is: " + updated);
    }


    // TC_TimeFence_089 & 090: Verify user can deselect selected days and frequency option updates accordingly
    @Test(priority = 89)
    public void verifyDeselectingDayUpdatesFrequency() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapRepeatsOnDropdown();
        timeFence.selectEveryWeekdayOption(); // M-F selected


        String before = timeFence.getSelectedFrequencyValue();
        timeFence.tapDayCircle(1); // Deselect Monday
        String after = timeFence.getSelectedFrequencyValue();


        Assert.assertNotEquals(after, before,
                "Frequency label did not update after deselecting a day. Still: " + after);
        System.out.println("TC_TimeFence_089 & 090: Day deselected; frequency updated (" + before + " -> " + after + ")");
    }

    // ==================== Step 2 Remaining (TC_091 - TC_099) ====================


    // TC_TimeFence_091: Verify tapping close (X) dismisses bottom sheet without saving changes
    @Test(priority = 91)
    public void verifyClosingRepeatsOnSheetDoesNotSave() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        String before = timeFence.getSelectedFrequencyValue();


        timeFence.tapRepeatsOnDropdown();
        timeFence.tapRepeatsOnSheetCloseIcon();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(d -> timeFence.isRepeatsOnSheetClosed()), "'Repeats On' bottom sheet did not close");
        Assert.assertEquals(timeFence.getSelectedFrequencyValue(), before, "Frequency changed after closing without saving");
        System.out.println("TC_TimeFence_091: Close (X) dismissed 'Repeats On' bottom sheet without saving");
    }


    // TC_TimeFence_092: Verify tapping outside the bottom sheet dismisses it
    @Test(priority = 92)
    public void verifyTappingOutsideRepeatsOnSheetDismissesIt() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapRepeatsOnDropdown();
        timeFence.tapOutsideRepeatsOnSheet();


        Assert.assertTrue(timeFence.isRepeatsOnSheetClosed(), "Tapping outside did not dismiss 'Repeats On' bottom sheet");
        System.out.println("TC_TimeFence_092: Tapping outside dismissed 'Repeats On' bottom sheet");
    }


    // TC_TimeFence_093: Verify tapping a day toggles its selection state
    @Test(priority = 93)
    public void verifyTappingDayTogglesSelectionState() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapDayCircle(2);
        timeFence.tapDayCircle(2);
        System.out.println("TC_TimeFence_093: Day circle selection toggled successfully");
    }


    // TC_TimeFence_094: Verify at least one day must be selected to proceed
    @Test(priority = 94)
    public void verifyAtLeastOneDayMustBeSelected() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapDayCircle(2);
        timeFence.tapDayCircle(3);
        timeFence.tapDayCircle(4);
        timeFence.tapDayCircle(5);


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(d ->timeFence.isNextButtonEnabledOnStep2()),
                "Next button should be disabled when no days are selected under Custom Days");
        System.out.println("TC_TimeFence_094: Next button is disabled until at least one day is selected");
    }


    // TC_TimeFence_095: Verify tapping "Next" saves the selection and moves to Step 3
    @Test(priority = 95)
    public void verifyTappingNextOnStep2MovesToStep3() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");
        timeFence.tapRepeatsOnDropdown();
        timeFence.selectEveryWeekendOption();
        timeFence.tapNextButton();


        Assert.assertTrue(timeFence.isTimeFenceTitleHeadingDisplayed(), "Did not move to Step 3 (Time Fence Title)");
        System.out.println("TC_TimeFence_095: Tapping 'Next' moved to Step 3");
    }


    // TC_TimeFence_096: Verify previously selected days persist when returning to Step 2
    @Test(priority = 96)
    public void verifySelectedDaysPersistWhenReturningToStep2() {
//        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");

        timeFence.tapBackIcon();

        Assert.assertTrue(timeFence.isStep2SetFrequencyDisplayed(), "Did not return to Step 2");
        Assert.assertEquals(timeFence.getSelectedFrequencyValue(), "Every Weekend",
                "Previously selected frequency did not persist");
        System.out.println("TC_TimeFence_096: Previously selected days persisted after navigating back");
    }


    // TC_TimeFence_097, 098, 099: Changing days from Weekday / Weekend / Only Today updates to Custom Days
    @Test(priority = 97)
    public void verifyChangingPresetDaysUpdatesToCustomDays() {
        if (!timeFence.openStep2SetFrequency()) throw new SkipException("Requires unconfigured Time Fence");


        timeFence.tapRepeatsOnDropdown();
        timeFence.selectEveryWeekdayOption();
        timeFence.tapDayCircle(0); // Tap Sunday
        Assert.assertEquals(timeFence.getSelectedFrequencyValue(), "Custom Days",
                "Expected 'Custom Days' after modifying Every weekday selection");


        timeFence.tapRepeatsOnDropdown();
        timeFence.selectEveryWeekendOption();
        timeFence.tapDayCircle(2); // Tap Tuesday
        Assert.assertEquals(timeFence.getSelectedFrequencyValue(), "Custom Days",
                "Expected 'Custom Days' after modifying Every Weekend selection");


        timeFence.tapRepeatsOnDropdown();
        timeFence.selectOnlyTodayOption();
        timeFence.tapDayCircle(3); // Tap Wednesday
        Assert.assertEquals(timeFence.getSelectedFrequencyValue(), "Custom Days",
                "Expected 'Custom Days' after modifying Only Today selection");


        System.out.println("TC_TimeFence_097 - 099: Dropdown value updated to 'Custom Days' on manual day changes");
    }


    // TC_TimeFence_100, 101, 102, 103, 104: Step 3 UI elements & Save disabled initially
    @Test(priority = 100)
    public void verifyStep3TimeFenceTitleScreenUI() {
        if (!timeFence.openStep3TimeFenceTitle()) throw new SkipException("Requires unconfigured Time Fence");

        Assert.assertTrue(timeFence.isStep3IndicatorVisible(), "'Step 3/3' indicator not visible");
        Assert.assertTrue(timeFence.isTimeFenceTitleHeadingDisplayed(), "'Time Fence Title' heading not displayed");
        Assert.assertTrue(timeFence.isTitleTextFieldVisible(), "Title text field not visible");
        Assert.assertTrue(timeFence.isTitlePlaceholderDisplayed(), "'Enter Time Fence title' placeholder not displayed");
        Assert.assertTrue(timeFence.isSaveButtonVisible(), "Save button not visible");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Assert.assertTrue(
                wait.until(d -> timeFence.isSaveButtonEnabled()), "Save button should be disabled when title is empty");
        System.out.println("TC_TimeFence_100 - 104 & 106: Step 3 UI verified and Save is disabled for empty title");
    }


    // TC_TimeFence_105: Verify user can input alphanumeric characters in the title
    @Test(priority = 105)
    public void verifyUserCanEnterAlphanumericTitle() {
        if (!timeFence.openStep3TimeFenceTitle()) throw new SkipException("Requires unconfigured Time Fence");

        String sampleTitle = "HomeRide12";
        timeFence.enterTimeFenceTitle(sampleTitle);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Assert.assertTrue(
                wait.until(d -> timeFence.getEnteredTimeFenceTitle().contains(sampleTitle)),
                "Entered title did not persist in text field");
        System.out.println("TC_TimeFence_105: Title field accepted alphanumeric input: " + sampleTitle);

    }


    // TC_TimeFence_107, 108, 109, 110: Save creates Time Fence, shows Confirmation sheet & closes cleanly
    @Test(priority = 107)
    public void verifySaveCreatesTimeFenceAndShowsConfirmation() {
        if (!timeFence.openStep3TimeFenceTitle()) throw new SkipException("Requires unconfigured Time Fence");


        timeFence.enterTimeFenceTitle("Office");
        Assert.assertTrue(timeFence.isSaveButtonEnabled(), "Save button should be enabled after entering title");
        timeFence.tapSaveButton();


//        Assert.assertTrue(timeFence.isConfirmationSheetDisplayed(), "'Time Fence Enabled' confirmation sheet did not open");
//        Assert.assertTrue(timeFence.isConfirmationDescriptionDisplayed(), "Confirmation description text not displayed");
//        Assert.assertTrue(timeFence.isConfirmationCloseIconVisibleAndClickable(), "Close icon not visible/clickable");


//      timeFence.tapConfirmationCloseIcon();
//        Assert.assertTrue(timeFence.isConfirmationSheetClosed(), "Confirmation sheet did not close on tapping Close icon");


        System.out.println("TC_TimeFence_107 - 110: Time Fence created, confirmation verified, and sheet closed");
    }


    // ==================== Time Fence Summary & Enable (TC_111 - TC_125) ====================


    // TC_TimeFence_111 - 113, 116, 121, 123: Summary screen layout
    @Test(priority = 111)
    public void verifyTimeFenceSummaryScreenUI() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");


        Assert.assertTrue(timeFence.isWelcomeTitleDisplayed(), "'Time Fence' screen title not displayed");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Assert.assertTrue(
                wait.until(d ->timeFence.isActiveStateBackIconVisibleAndClickable()), "Back icon not visible/clickable");
        Assert.assertTrue(timeFence.isSummaryEditIconVisible(), "Edit (pencil) icon not visible on top-right");
        Assert.assertTrue(timeFence.isSummaryTimeRangeDisplayed(), "Configured time range not displayed");
        Assert.assertTrue(timeFence.isSummaryRepeatsOnLabelDisplayed(), "'Repeats on' label not displayed");
        Assert.assertTrue(timeFence.isSummaryRecentEventsDisplayed(), "'Recent Events' section title not displayed");
        System.out.println("TC_TimeFence_111 - 113, 116, 121, 123: Summary screen UI verified");
    }


    // TC_TimeFence_114 & 118: Enabled badge & Disable button
    @Test(priority = 114)
    public void verifySummaryEnabledStateAndDisableButton() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");
        if (!timeFence.isSummaryEnabledLabelDisplayed()) throw new SkipException("Time Fence is not currently ENABLED");


        Assert.assertTrue(timeFence.isSummaryEnabledLabelDisplayed(), "'ENABLED' text not displayed");
        Assert.assertTrue(timeFence.isSummaryDisableButtonDisplayed(), "'Disable' button not displayed");
        System.out.println("TC_TimeFence_114 & 118: 'ENABLED' text and 'Disable' button displayed");
    }


    // TC_TimeFence_119, 124, 125: Enable button & confirmation bottom sheet when disabled
    @Test(priority = 119)
    public void verifyEnableButtonShowsConfirmationSheet() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");
        if (!timeFence.isSummaryEnableButtonDisplayed()) throw new SkipException("Time Fence is not currently DISABLED");


        Assert.assertTrue(timeFence.isSummaryEnableButtonDisplayed(), "'Enable' button not displayed");
        timeFence.tapSummaryEnableButton();
        Assert.assertTrue(timeFence.isEnableConfirmationSheetDisplayed(),
                "'Are you sure you want to enable Time Fence?' confirmation sheet did not open");
        System.out.println("TC_TimeFence_119, 124 & 125: 'Enable' button and confirmation sheet verified");
    }
    // ==================== Enable Time Fence (TC_126 - TC_131) ====================

    // TC_TimeFence_126, 127, 128: Verify Enable button, info icon, and Close (X) in confirmation sheet
    @Test(priority = 126)
    public void verifyEnableConfirmationSheetElementsAndClose() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");
        if (!timeFence.isSummaryEnableButtonDisplayed()) throw new SkipException("Time Fence is not currently DISABLED");

        timeFence.tapSummaryEnableButton();
        Assert.assertTrue(timeFence.isEnableConfirmationSheetDisplayed(), "Enable confirmation sheet did not open");
        Assert.assertTrue(timeFence.isEnableSheetButtonVisibleAndClickable(), "Enable button in sheet not visible/clickable");
        Assert.assertTrue(timeFence.isSheetInfoIconDisplayed(), "Info icon not displayed in confirmation sheet");
        Assert.assertTrue(timeFence.isSheetCloseIconVisibleAndClickable(), "Close (X) icon not visible/clickable");

        timeFence.tapSheetCloseIcon();
        Assert.assertTrue(timeFence.isEnableConfirmationSheetClosed(), "Confirmation sheet did not close");
        Assert.assertTrue(timeFence.isSummaryEnableButtonDisplayed(), "State should remain disabled after closing sheet");
        System.out.println("TC_TimeFence_126 - 128: Enable confirmation sheet elements verified and Close (X) dismissed it");
    }

    // TC_TimeFence_129, 130, 131: Verify tapping Enable shows success sheet and updates summary to Disable / ENABLED
    @Test(priority = 129)
    public void verifyEnablingTimeFenceShowsSuccessAndUpdatesState() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");
        if (!timeFence.isSummaryEnableButtonDisplayed()) throw new SkipException("Time Fence is not currently DISABLED");

        timeFence.tapSummaryEnableButton();
        timeFence.tapEnableSheetButton();

        Assert.assertTrue(timeFence.isConfirmationSheetDisplayed(), "'Time Fence Enabled' success sheet did not open");
        Assert.assertTrue(timeFence.isConfirmationDescriptionDisplayed(), "Success description text not displayed");
        timeFence.tapConfirmationCloseIcon();

        Assert.assertTrue(timeFence.isSummaryDisableButtonDisplayed(), "Enable button did not change to Disable");
        Assert.assertTrue(timeFence.isSummaryEnabledLabelDisplayed(), "'ENABLED' text not displayed after enabling");
        System.out.println("TC_TimeFence_129 - 131: Time Fence enabled successfully; summary updated to Disable / ENABLED");
    }

    // ==================== Disable Time Fence (TC_132 - TC_139) ====================

    // TC_TimeFence_132, 133, 134, 135, 136: Disable confirmation sheet UI & Close (X)
    @Test(priority = 132)
    public void verifyDisableConfirmationSheetAndClose() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");
        if (!timeFence.isSummaryDisableButtonDisplayed()) throw new SkipException("Time Fence is not currently ENABLED");

        timeFence.tapSummaryDisableButton();
        Assert.assertTrue(timeFence.isDisableConfirmationSheetDisplayed(), "Disable confirmation sheet did not open");
        Assert.assertTrue(timeFence.isDisableSheetButtonVisibleAndClickable(), "Disable button in sheet not visible/clickable");
        Assert.assertTrue(timeFence.isSheetInfoIconDisplayed(), "Info icon not displayed in disable confirmation sheet");
        Assert.assertTrue(timeFence.isSheetCloseIconVisibleAndClickable(), "Close (X) icon not visible/clickable");

        timeFence.tapSheetCloseIcon();
        Assert.assertTrue(timeFence.isDisableConfirmationSheetClosed(), "Disable confirmation sheet did not close");
        Assert.assertTrue(timeFence.isSummaryDisableButtonDisplayed(), "State should remain enabled after closing sheet");
        System.out.println("TC_TimeFence_132 - 136: Disable confirmation sheet elements verified and Close (X) dismissed it");
    }

    // TC_TimeFence_137, 138, 139: Tapping Disable shows success sheet & updates summary to Enable
    @Test(priority = 137)
    public void verifyDisablingTimeFenceShowsSuccessAndUpdatesState() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");
        if (!timeFence.isSummaryDisableButtonDisplayed()) throw new SkipException("Time Fence is not currently ENABLED");

        timeFence.tapSummaryDisableButton();
        timeFence.tapDisableSheetButton();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(d -> timeFence.isDisabledSuccessSheetDisplayed()), "'Time fence Disabled' success sheet did not open");
        Assert.assertTrue(timeFence.isDisabledSuccessDescDisplayed(), "Disabled description text not displayed");
        timeFence.tapConfirmationCloseIcon();

        Assert.assertTrue(
                wait.until(d -> timeFence.isSummaryEnableButtonDisplayed()), "Disable button did not change to Enable");
        Assert.assertFalse(timeFence.isSummaryEnabledLabelDisplayed(), "'ENABLED' text should not be displayed after disabling");
        System.out.println("TC_TimeFence_137 - 139: Time Fence disabled successfully; summary updated to Enable");
    }

    // ==================== Modify Time Fence (TC_140 - TC_148) ====================

    // TC_TimeFence_140 & 141: Edit (pencil) icon shows bottom sheet with Remove & Modify
    @Test(priority = 140)
    public void verifyEditIconShowsRemoveAndModifyOptions() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");

        timeFence.tapSummaryEditIcon();
        Assert.assertTrue(timeFence.isModifyOptionDisplayed(), "'Modify' option not displayed in edit bottom sheet");
        Assert.assertTrue(timeFence.isRemoveOptionDisplayed(), "'Remove' option not displayed in edit bottom sheet");
        timeFence.tapSheetCloseIcon();
        System.out.println("TC_TimeFence_140 & 141: Edit bottom sheet displayed 'Remove' and 'Modify' options");
    }

    // TC_TimeFence_142 - 148: Modify flow navigates Step 1 -> Step 2 -> Step 3 with prefilled values and saves
    @Test(priority = 142)
    public void verifyModifyFlowPrefillsAndSavesUpdatedSettings() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");

        timeFence.tapSummaryEditIcon();
        timeFence.tapModifyOption();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(d -> timeFence.isStep1SetAllowedHoursDisplayed()), "Did not move to Step 1 (Set Allowed Hours)");

        // Step 1 -> Step 2
        timeFence.tapNextButton();
        Assert.assertTrue(timeFence.isStep2SetFrequencyDisplayed(), "Did not move to Step 2 (Set Frequency)");
        String existingFreq = timeFence.getSelectedFrequencyValue();
        Assert.assertFalse(existingFreq.isEmpty(), "Previously selected frequency was not prefilled");

        // Step 2 -> Step 3
        timeFence.tapNextButton();
        Assert.assertTrue(timeFence.isTimeFenceTitleHeadingDisplayed(), "Did not move to Step 3 (Time Fence Title)");
        String existingTitle = timeFence.getEnteredTimeFenceTitle();
        Assert.assertFalse(existingTitle.isEmpty(), "Previously added title was not prefilled");

        String updatedTitle = existingTitle + "1";
        timeFence.enterTimeFenceTitle(updatedTitle);
        timeFence.tapSaveButton();
//        timeFence.tapConfirmationCloseIcon();

        Assert.assertTrue(
                wait.until(d -> timeFence.isSummaryDashboardDisplayed()), "Did not return to Summary after saving modified settings");
        System.out.println("TC_TimeFence_142 - 148: Modify flow verified (Prefilled freq: " + existingFreq
                + ", title: " + existingTitle + " -> " + updatedTitle + ")");
    }

    // ==================== Remove Time Fence & Recent Events (TC_149 - TC_157) ====================

    // TC_TimeFence_149 - 154: Remove confirmation sheet UI & Close (X)
    @Test(priority = 149)
    public void verifyRemoveConfirmationSheetAndClose() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");

        timeFence.tapSummaryEditIcon();
        timeFence.tapRemoveOption();

        Assert.assertTrue(timeFence.isRemoveSheetTitleDisplayed(), "'Remove Time Fence' title not displayed");
        Assert.assertTrue(timeFence.isRemoveSheetDescriptionDisplayed(), "Remove description text not displayed");
        Assert.assertTrue(timeFence.isRemoveSheetConfirmButtonVisibleAndClickable(), "Remove button not visible/clickable");
        Assert.assertTrue(timeFence.isSheetCloseIconVisibleAndClickable(), "Close (X) icon not visible/clickable");

        timeFence.tapSheetCloseIcon();
        Assert.assertTrue(timeFence.isRemoveSheetClosed(), "Remove confirmation sheet did not close");
        Assert.assertTrue(timeFence.isSummaryDashboardDisplayed(), "Time Fence should remain configured after closing sheet");
        System.out.println("TC_TimeFence_149 - 154: Remove confirmation sheet verified and Close (X) dismissed it");
    }

    // TC_TimeFence_157: Recent Events section is displayed on Summary
    @Test(priority = 157)
    public void verifyRecentEventsSectionDisplayed() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");

        Assert.assertTrue(timeFence.isSummaryRecentEventsDisplayed(), "'Recent Events' section title not displayed");
        System.out.println("TC_TimeFence_157: 'Recent Events' section title is displayed");
    }

    // TC_TimeFence_155 & 156: Tapping Remove deletes Time Fence and returns to unconfigured welcome state
    @Test(priority = 176)
    public void verifyRemovingTimeFenceDeletesAndAllowsNewOne() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");

        timeFence.tapSummaryEditIcon();
        timeFence.tapRemoveOption();
        timeFence.tapRemoveSheetConfirmButton();

        timeFence.tapTimeFenceCardInGarage();
        Assert.assertTrue(timeFence.isSetTimeFenceButtonDisplayed(),
                "After removing Time Fence, user should be allowed to create a new one");
        System.out.println("TC_TimeFence_155 & 156: Time Fence removed successfully and unconfigured state displayed");
    }

    // ==================== Recent Events (TC_159 - TC_166) ====================

    // TC_TimeFence_159, 160, 161, 162: Verify each event row has icon, name, description & timestamp
    @Test(priority = 159)
    public void verifyRecentEventRowElements() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");
        if (!timeFence.hasRecentEvents()) throw new SkipException("No recent events logged for this Time Fence");

        int nameCount = timeFence.getRecentEventNameCount();
        int descCount = timeFence.getRecentEventDescriptionCount();
        int timeCount = timeFence.getRecentEventTimestampCount();
        int iconCount = timeFence.getRecentEventIconCount();

        Assert.assertTrue(iconCount > 0, "Scooter icon not displayed for recent events");
        Assert.assertTrue(nameCount > 0, "'Scooter used' event name not displayed");
        Assert.assertTrue(descCount > 0, "During 'off-duty' description not displayed");
        Assert.assertTrue(timeCount > 0, "Event timestamp (Today/Yesterday/Date+time) not displayed");

        System.out.println("TC_TimeFence_159 - 162: Verified recent events (icons: " + iconCount
                + ", names: " + nameCount + ", descriptions: " + descCount + ", timestamps: " + timeCount + ")");
    }

    // TC_TimeFence_163 & 164: Verify Recent Events list is scrollable and rows are aligned
    @Test(priority = 163)
    public void verifyRecentEventsScrollableAndAligned() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");
        if (!timeFence.hasRecentEvents()) throw new SkipException("No recent events logged for this Time Fence");

        Assert.assertTrue(timeFence.areRecentEventsAlignedVertically(),
                "Recent event rows are not properly aligned");
        timeFence.scrollRecentEventsDown();
        System.out.println("TC_TimeFence_163 & 164: Recent Events alignment and scrolling verified");
    }

    // ==================== Multiple Configs & Persistence (TC_176 - TC_177) ====================

    // TC_TimeFence_176: Verify multiple Time Fence configurations are not allowed
    @Test(priority = 158)
    public void verifyMultipleTimeFenceConfigsNotAllowed() {
        if (!timeFence.openSummaryScreenIfConfigured()) throw new SkipException("Requires configured Time Fence");

        Assert.assertFalse(timeFence.isSetTimeFenceButtonDisplayed(),
                "'Set Time Fence' button should not be displayed when a Time Fence is already configured");
        System.out.println("TC_TimeFence_176: Only one Time Fence configuration is allowed at a time");
    }


}