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


public class TimeFencePage {


    IOSDriver driver;
    WebDriverWait wait;


    public TimeFencePage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    // ==================== Navigation: Home -> My Garage -> Time Fence (TC_001 - TC_009) ====================


    By homeSettingsOrGarageButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'AccountSectionIcon' OR name CONTAINS[c] 'garage' " +
                    "OR label CONTAINS[c] 'garage' OR name CONTAINS[c] 'settings' OR label CONTAINS[c] 'settings')"
    );


    By myGarageMenuOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'My Garage' OR name CONTAINS[c] 'My Garage')"
    );


    By myGarageHeader = AppiumBy.iOSNsPredicateString(
            "name == 'garage_toolbar_title_label' OR (type == 'XCUIElementTypeStaticText' AND label == 'MY GARAGE')"
    );


    By securitySectionLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'SECURITY'"
    );


    By timeFenceGarageTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Time Fence'"
    );


    By garageRowIcons = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND rect.x < 90"
    );


    By garageEnabledBadge = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND (label == 'Enabled' OR label == 'ENABLED')"
    );


    By garageDisabledBadge = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND (label == 'Disabled' OR label == 'DISABLED')"
    );


    By garageTimeRangeText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS ' to '"
    );


    // ==================== Time Fence Welcome Screen (TC_010 - TC_022) ====================


    By timeFenceWelcomeTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Time Fence'"
    );


    By timeFenceHeroClockIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND rect.y > 100 AND rect.y < 320"
    );


    By welcomeSubtitleText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Set time limits for your vehicle'"
    );


    By defineHoursTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Define Hours'"
    );
    By defineHoursDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Select the time range when your vehicle can be used'"
    );


    By setFrequencyTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Set Frequency'"
    );
    By setFrequencyDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Choose the days to apply these hours'"
    );


    By saveScheduleTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Save Schedule'"
    );
    By saveScheduleDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Name your time fence and turn it on'"
    );


    By welcomeRowIcons = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND rect.x < 90 AND rect.y > 320 AND rect.y < 680"
    );


    By setTimeFenceButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Set Time Fence' OR name == 'Set Time Fence')"
    );


    // Dashboard / Summary screen indicator (when already configured)
    By summaryDashboardIndicator = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'ENABLED' OR label == 'DISABLED' OR label == 'Recent Events' OR label == 'Disable' OR label == 'Enable')"
    );


    // ==================== Step 1: Set Allowed Hours (TC_023 - TC_034, TC_055 - TC_064) ====================

    By enabledStateBackBtn = AppiumBy.accessibilityId("time_fence_active_top_bar_back_button");


    By backButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND label == 'BackArrowWhite'"
    );


    By infoIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name CONTAINS[c] 'Info' OR label CONTAINS[c] 'Info' " +
                    "OR (type == 'XCUIElementTypeButton' AND rect.x > 320 AND rect.y < 120))"
    );


    By scooterHeaderName = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND rect.y > 75 AND rect.y < 140 AND label != 'Time Fence'"
    );


    By scooterCenterImage = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND rect.height > 120 AND rect.y < 450"
    );


    By setAllowedHoursTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Set Allowed Hours'"
    );


    By setAllowedHoursDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Pick a time range (1–12 hours)'"
    );


    By step1Indicator = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Step 1 / 3'"
    );


    By fromFieldLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'From'"
    );


    By toFieldLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'To'"
    );


    By nextButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Next' OR name == 'Next')"
    );


    // Validation error banners / toasts (TC_059 - TC_062)
    By max12HoursErrorText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Max 12 hours' OR label CONTAINS[c] '12 hours exceeded')"
    );
    By min1HourErrorText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND label CONTAINS[c] 'Minimum 1 hour required'"
    );
    By sameStartEndErrorText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND label CONTAINS[c] 'Start time and End time cannot be the same'"
    );


    // ==================== Select Time Bottom Sheet & Picker Wheels (TC_035 - TC_054) ====================


    By selectTimeSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Select Time'"
    );


//    By selectTimeCloseIcon = AppiumBy.iOSNsPredicateString(
//            "visible == 1 AND rect.y > 320 AND (name == 'CloseX' OR name == 'CloseXBlack' " +
//                    "OR name CONTAINS[c] 'close' OR label CONTAINS[c] 'close')"
//    );


    // The two time wheels are XCUIElementTypeScrollView elements inside the Select Time sheet
    By pickerWheels = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeScrollView' AND visible == 1"
    );


//    By setNowButton = AppiumBy.iOSNsPredicateString(
//            "visible == 1 AND (label == 'Set now' OR name == 'Set now')"
//    );

    By fromFieldRow = AppiumBy.accessibilityId("time_fence_start_time_row");
    By toFieldRow = AppiumBy.accessibilityId("time_fence_end_time_row");
    By selectTimeCloseIcon = AppiumBy.accessibilityId("CloseX");
    By setNowButton = AppiumBy.accessibilityId("Set now");


    // ==================== Step 2: Set Frequency (TC_065 - TC_067) ====================


    By setFrequencyStepTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Set Frequency'"
    );


    By setFrequencyStepDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'Choose which days to monitor' OR label CONTAINS[c] 'Only Today')"
    );


    By step2Indicator = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Step 2 / 3'"
    );


    // Network Loss
    By noInternetText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'No Internet' OR label CONTAINS[c] 'No Connection' OR label CONTAINS[c] 'Offline')"
    );
//    // Remove ^ and $ anchors so it matches "(i.e. 12:00 AM)" as well as "12:00 AM"
//    By selectedTimeBelowWheelText = AppiumBy.iOSNsPredicateString(
//            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
//                    "AND label MATCHES '.*(0?[1-9]|1[0-2]):[0-5][0-9]\\\\s?(AM|PM).*'"
//    );

    // ==================== Step 2: Set Frequency Locators (TC_065 - TC_090) ====================


    // Labels & Default value
    By repeatsOnLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Repeats on'"
    );


    By frequencyDropdownValue = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label == 'Custom Days' OR label == 'Every weekday' OR label == 'Every Weekday' " +
                    "OR label == 'Only Today' OR label == 'Every Weekend')"
    );


    // Dropdown arrow / row to open "Repeats On" bottom sheet
    By repeatsOnDropdownButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND label CONTAINS[c] 'BackArrow'"

    );

    By repeatsOnSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Repeats on'"
    );


    By everyWeekdayOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Every weekday' OR name CONTAINS[c] 'Every weekday')"
    );


    By onlyTodayOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Only Today' OR name CONTAINS[c] 'Only Today')"
    );


    By everyWeekendOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Every Weekend' OR name CONTAINS[c] 'Every Weekend')"
    );


    By repeatsOnSheetCloseIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND label == 'CloseX'"
    );


    // Circular day buttons aligned horizontally: S, M, T, W, T, F, S (index 0..6)
    By dayCircleButtons = AppiumBy.iOSNsPredicateString(
            "(type == 'XCUIElementTypeButton' OR type == 'XCUIElementTypeStaticText') AND visible == 1 " +
                    "AND (label == 'S' OR label == 'M' OR label == 'T' OR label == 'W' OR label == 'F') " +
                    "AND rect.y > 550 AND rect.y < 760"
    );


    // ==================== Navigation Helpers ====================


    public void navigateToMyGarage() {
        if (!driver.findElements(myGarageHeader).isEmpty()) {
            return;
        }
        wait.until(ExpectedConditions.elementToBeClickable(homeSettingsOrGarageButton)).click();
        if (!driver.findElements(myGarageMenuOption).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(myGarageMenuOption)).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader));
    }


    public void scrollToTimeFenceCardInGarage() {
        navigateToMyGarage();
        for (int i = 0; i < 6; i++) {
            List<WebElement> items = driver.findElements(timeFenceGarageTitle);
            if (!items.isEmpty() && items.get(0).isDisplayed()) {
                return;
            }
            Dimension size = driver.manage().window().getSize();
            Map<String, Object> params = new HashMap<>();
            params.put("duration", 0.3);
            params.put("fromX", size.width / 2);
            params.put("fromY", (int) (size.height * 0.78));
            params.put("toX", size.width / 2);
            params.put("toY", (int) (size.height * 0.25));
            driver.executeScript("mobile: dragFromToForDuration", params);
        }
    }


    public void tapTimeFenceCardInGarage() {
        scrollToTimeFenceCardInGarage();
        wait.until(ExpectedConditions.elementToBeClickable(timeFenceGarageTitle)).click();
    }


//    public boolean openWelcomeScreenIfUnconfigured() {
//        if (!driver.findElements(setTimeFenceButton).isEmpty()) {
//            return true;
//        }
//        tapTimeFenceCardInGarage();
//        return !driver.findElements(setTimeFenceButton).isEmpty();
//    }

    public boolean openWelcomeScreenIfUnconfigured() {
        // Already on the Welcome screen
        if (!driver.findElements(setTimeFenceButton).isEmpty()) {
            return true;
        }
        // If the previous test left us on Step 1 (Set Allowed Hours), tap Back to return to Welcome
        if (!driver.findElements(backButton).isEmpty()
                && driver.findElements(timeFenceTitleHeading).isEmpty()) {
            driver.findElements(backButton).get(0).click();
            if (!driver.findElements(setTimeFenceButton).isEmpty()) {
                return true;
            }
        }
        // Otherwise navigate from Home -> My Garage -> Time Fence card
        tapTimeFenceCardInGarage();
        return !driver.findElements(setTimeFenceButton).isEmpty();
    }


//    public boolean openStep1SetAllowedHours() {
//        if (!driver.findElements(setAllowedHoursTitle).isEmpty()) {
//            return true;
//        }
//        if (openWelcomeScreenIfUnconfigured()) {
//            wait.until(ExpectedConditions.elementToBeClickable(setTimeFenceButton)).click();
//            wait.until(ExpectedConditions.visibilityOfElementLocated(setAllowedHoursTitle));
//            return true;
//        }
//        return false;
//    }


    // ==================== Garage & Welcome Checks (TC_001 - TC_022) ====================


    public boolean isTimeFenceVisibleUnderSecurity() {
        scrollToTimeFenceCardInGarage();
        return !driver.findElements(securitySectionLabel).isEmpty()
                && !driver.findElements(timeFenceGarageTitle).isEmpty();
    }


    public boolean isClockIconDisplayedBesideTimeFenceInGarage() {
        WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceGarageTitle));
        int labelY = label.getLocation().getY();
        for (WebElement icon : driver.findElements(garageRowIcons)) {
            if (Math.abs(icon.getLocation().getY() - labelY) < 45) {
                return icon.isDisplayed();
            }
        }
        return false;
    }


    public boolean isGarageStatusEnabled() {
        return !driver.findElements(garageEnabledBadge).isEmpty();
    }


    public boolean isGarageStatusDisabled() {
        return !driver.findElements(garageDisabledBadge).isEmpty();
    }


    public boolean isGarageConfiguredTimeDisplayed() {
        return !driver.findElements(garageTimeRangeText).isEmpty();
    }


    public boolean isSummaryDashboardDisplayed() {
        return !driver.findElements(summaryDashboardIndicator).isEmpty();
    }


    public boolean isWelcomeHeroIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceHeroClockIcon)).isDisplayed();
    }


    public boolean isWelcomeTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceWelcomeTitle)).isDisplayed();
    }


    public boolean isWelcomeSubtitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeSubtitleText)).isDisplayed();
    }


    public boolean areAllThreeWelcomeCardsDisplayedWithIcons() {
        return !driver.findElements(defineHoursTitle).isEmpty()
                && !driver.findElements(setFrequencyTitle).isEmpty()
                && !driver.findElements(saveScheduleTitle).isEmpty()
                && driver.findElements(welcomeRowIcons).size() >= 3;
    }


    public boolean isDefineHoursDescDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(defineHoursDesc)).isDisplayed();
    }


    public boolean isSetFrequencyDescDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(setFrequencyDesc)).isDisplayed();
    }


    public boolean isSaveScheduleDescDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(saveScheduleDesc)).isDisplayed();
    }


    public boolean isSetTimeFenceButtonVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(setTimeFenceButton));
        return btn.isDisplayed() && btn.isEnabled();
    }


    public void tapSetTimeFenceButton() {
        wait.until(ExpectedConditions.elementToBeClickable(setTimeFenceButton)).click();
    }


    // ==================== Step 1 Checks & Time Picker Actions (TC_023 - TC_067) ====================


    public boolean isSetAllowedHoursDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(setAllowedHoursTitle)).isDisplayed();
    }


    public boolean isScooterNameDisplayedBelowTitle() {
        return !driver.findElements(scooterHeaderName).isEmpty();
    }

    public boolean isBackIconVisibleAndClickable() {
        WebElement back = wait.until(ExpectedConditions.visibilityOfElementLocated(backButton));
        return back.isDisplayed() && back.isEnabled();
    }

    public boolean isActiveStateBackIconVisibleAndClickable() {
        WebElement back = wait.until(ExpectedConditions.visibilityOfElementLocated(enabledStateBackBtn));
        return back.isDisplayed() && back.isEnabled();
    }


    public void tapBackIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
    }


    public boolean isMyGarageScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader)).isDisplayed();
    }


    public boolean isInfoIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(infoIcon)).isDisplayed();
    }


    public boolean isScooterImageDisplayedAtCenter() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterCenterImage)).isDisplayed();
    }


    public boolean isSetAllowedHoursDescriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(setAllowedHoursDesc)).isDisplayed();
    }


    public boolean isStep1IndicatorVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(step1Indicator)).isDisplayed();
    }


    public boolean areFromAndToFieldsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fromFieldLabel)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(toFieldLabel)).isDisplayed();
    }

//
//    public void tapFromField() {
//        wait.until(ExpectedConditions.elementToBeClickable(fromFieldLabel)).click();
//    }
//
//
//    public void tapToField() {
//        wait.until(ExpectedConditions.elementToBeClickable(toFieldLabel)).click();
//    }


    public boolean isSelectTimeSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(selectTimeSheetTitle)).isDisplayed();
    }


    public boolean isSelectTimeCloseIconVisibleAndClickable() {
        WebElement close = wait.until(ExpectedConditions.visibilityOfElementLocated(selectTimeCloseIcon));
        return close.isDisplayed() && close.isEnabled();
    }


    public void tapSelectTimeCloseIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(selectTimeCloseIcon)).click();
    }


    public boolean isSelectTimeSheetClosed() {
        return driver.findElements(selectTimeSheetTitle).isEmpty();
    }


    public boolean areHourAndMinuteWheelsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels)).size() >= 2;
    }


    public boolean isSetNowButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(setNowButton)).isDisplayed();
    }


    public void tapSetNowButton() {
        wait.until(ExpectedConditions.elementToBeClickable(setNowButton)).click();
    }

//
//    public void setPickerTime(String hour, String minute) {
//        List<WebElement> wheels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels));
//        wheels.get(0).sendKeys(hour);
//        wheels.get(1).sendKeys(minute);
//    }


    public void tapOutsideTimePickerSheet() {
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> tapParams = new HashMap<>();
        tapParams.put("x", size.width / 2);
        tapParams.put("y", (int) (size.height * 0.18));
        driver.executeScript("mobile: tap", tapParams);
    }


    public boolean isNextButtonVisibleAndClickable() {
        WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(nextButton));
        return next.isDisplayed() && next.isEnabled();
    }


    public void tapNextButton() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }


    public boolean isMax12HoursErrorDisplayed() {
        return !driver.findElements(max12HoursErrorText).isEmpty();
    }


    public boolean isMin1HourErrorDisplayed() {
        return !driver.findElements(min1HourErrorText).isEmpty();
    }


    public boolean isSameStartEndErrorDisplayed() {
        return !driver.findElements(sameStartEndErrorText).isEmpty();
    }


    public boolean isStep2SetFrequencyDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(setFrequencyStepTitle)).isDisplayed();
    }


    public boolean isStep2DescriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(setFrequencyStepDesc)).isDisplayed();
    }


    public boolean isStep2IndicatorVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(step2Indicator)).isDisplayed();
    }


    public boolean isNoInternetScreenDisplayed() {
        return !driver.findElements(noInternetText).isEmpty();
    }


    public void setAppearanceMode(String mode) {
        Map<String, Object> params = new HashMap<>();
        params.put("mode", mode);
        driver.executeScript("mobile: setAppearance", params);
    }
    // ==================== Select Time Wheel Locators & Helpers (TC_039 - TC_051) ====================


    // Selected time preview text displayed below the picker wheels (e.g., "1:30 PM" or "10:00 AM")
    By selectedTimeBelowWheelText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label MATCHES '.*(0?[1-9]|1[0-2]):[0-5][0-9]\\\\s?(AM|PM).*'"
    );

    // "From" input field value (to verify changes aren't saved on Close X)
    By fromFieldValueText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND rect.y > 420 AND rect.y < 600 " +
                    "AND label MATCHES '^(0?[1-9]|1[0-2]):[0-5][0-9]\\\\s?(AM|PM)$'"
    );


    public boolean isSelectedTimeDisplayedBelowWheel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(selectedTimeBelowWheelText)).isDisplayed();
    }


    public String getSelectedTimeBelowWheel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(selectedTimeBelowWheelText)).getText().trim();
    }


    public String getFromFieldDisplayedTime() {
        List<WebElement> times = driver.findElements(fromFieldValueText);
        return times.isEmpty() ? "" : times.get(0).getText().trim();
    }


    public String getWheelValue(int wheelIndex) {
        List<WebElement> wheels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels));
        WebElement wheel = wheels.get(wheelIndex);

        String val = wheel.getAttribute("value");
        if (val == null || val.trim().isEmpty()) {
            val = wheel.getAttribute("label");
        }
        if (val == null || val.trim().isEmpty()) {
            val = wheel.getAttribute("name");
        }
        if (val == null || val.trim().isEmpty()) {
            val = wheel.getText();
        }
        return val != null ? val.trim() : "";
    }

    public void setHourWheel(String hour) {
        List<WebElement> wheels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels));
        wheels.get(0).sendKeys(hour);
    }


    public void setMinuteWheel(String minute) {
        List<WebElement> wheels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels));
        wheels.get(1).sendKeys(minute);
    }

    public boolean isSelectTimePopupOverlayInLowerHalf() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(selectTimeSheetTitle));
        return title.isDisplayed() && title.getLocation().getY() > 300;
    }


    public boolean isTimeFormatHhMmAmPm(String timeText) {
        return timeText != null && timeText.trim().matches(".*(0?[1-9]|1[0-2]):[0-5][0-9]\\s?(AM|PM).*");
    }


    public boolean openStep1SetAllowedHours() {
        // Already on Select Time sheet or Step 1 (Set Allowed Hours)
        if (!driver.findElements(selectTimeSheetTitle).isEmpty()
                || !driver.findElements(setAllowedHoursTitle).isEmpty()) {
            return true;
        }

        if (openWelcomeScreenIfUnconfigured()) {
            wait.until(ExpectedConditions.elementToBeClickable(setTimeFenceButton)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(setAllowedHoursTitle));
            return true;
        }
        return false;
    }

    /**
     * Sets the picker wheel time. Uses sendKeys first, and if the preview text
     * doesn't change (custom SwiftUI wheel), falls back to vertical swiping on the wheel.
     */
    public void setPickerTime(String hour, String minute) {
        String beforePreview = getSelectedTimeBelowWheel();
        List<WebElement> wheels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels));

        // 1. Try standard sendKeys first
        try {
            wheels.get(0).sendKeys(hour);
            wheels.get(1).sendKeys(minute);
        } catch (Exception ignored) {
        }

        // 2. If preview didn't move, swipe each wheel vertically until the target shows or it updates
        if (getSelectedTimeBelowWheel().equals(beforePreview)) {
            int targetHour = Integer.parseInt(hour);
            int targetMin = Integer.parseInt(minute);

            // Swipe hour wheel up (negative Y moves wheel forward: 00 -> 01 -> 02...)
            for (int i = 0; i < targetHour && i < 24; i++) {
                swipeWheelUp(wheels.get(0));
            }
            // Swipe minute wheel up
            for (int i = 0; i < targetMin && i < 60; i++) {
                swipeWheelUp(wheels.get(1));
            }
        }
    }

    private void swipeWheelUp(WebElement wheel) {
        org.openqa.selenium.Rectangle rect = wheel.getRect();
        int centerX = rect.getX() + (rect.getWidth() / 2);
        int startY = rect.getY() + (int) (rect.getHeight() * 0.65);
        int endY = rect.getY() + (int) (rect.getHeight() * 0.35);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.15);
        params.put("fromX", centerX);
        params.put("fromY", startY);
        params.put("toX", centerX);
        params.put("toY", endY);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public void swipeWheelDown(WebElement wheel) {
        org.openqa.selenium.Rectangle rect = wheel.getRect();
        int centerX = rect.getX() + (rect.getWidth() / 2);
        int startY = rect.getY() + (int) (rect.getHeight() * 0.35);
        int endY = rect.getY() + (int) (rect.getHeight() * 0.65);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.15);
        params.put("fromX", centerX);
        params.put("fromY", startY);
        params.put("toX", centerX);
        params.put("toY", endY);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public void swipeWheelDown(int wheelIndex) {
        List<WebElement> wheels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels));
        swipeWheelDown(wheels.get(wheelIndex));
    }

    public void swipeWheelDown(int wheelIndex, int times) {
        List<WebElement> wheels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels));
        WebElement wheel = wheels.get(wheelIndex);
        for (int i = 0; i < times; i++) {
            swipeWheelDown(wheel);
        }
    }

    public void tapFromField() {
        if (!driver.findElements(selectTimeSheetTitle).isEmpty()) {
            return;
        }
        wait.until(ExpectedConditions.elementToBeClickable(fromFieldRow)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectTimeSheetTitle));
    }

    public void tapToField() {
        if (!driver.findElements(selectTimeSheetTitle).isEmpty()) {
            return;
        }
        wait.until(ExpectedConditions.elementToBeClickable(toFieldRow)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectTimeSheetTitle));
    }

    /**
     * Scrolls the hour (index 0) or minute (index 1) ScrollView wheel using vertical drag.
     * direction: "next" (scrolls up: 00 -> 01 -> 02) or "previous" (scrolls down)
     */
    public void scrollPickerWheel(int wheelIndex, String direction) {
        List<WebElement> wheels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pickerWheels));
        org.openqa.selenium.Rectangle rect = wheels.get(wheelIndex).getRect();
        int centerX = rect.getX() + (rect.getWidth() / 2);

        int startY = direction.equals("next")
                ? rect.getY() + (int) (rect.getHeight() * 0.70)
                : rect.getY() + (int) (rect.getHeight() * 0.30);
        int endY = direction.equals("next")
                ? rect.getY() + (int) (rect.getHeight() * 0.30)
                : rect.getY() + (int) (rect.getHeight() * 0.70);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.2);
        params.put("fromX", centerX);
        params.put("fromY", startY);
        params.put("toX", centerX);
        params.put("toY", endY);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public void setHourWheel(int stepsForward) {
        for (int i = 0; i < stepsForward; i++) {
            scrollPickerWheel(0, "next");
        }
    }

    public void setMinuteWheel(int stepsForward) {
        for (int i = 0; i < stepsForward; i++) {
            scrollPickerWheel(1, "next");
        }
    }


    // ==================== Step 2: Set Frequency Helpers ====================

    public boolean openStep2SetFrequency() {
        if (!driver.findElements(setFrequencyStepTitle).isEmpty()) {
            return true;
        }
        if (!openStep1SetAllowedHours()) {
            return false;
        }
        // Set a valid range (scroll hour wheel forward) so Next is enabled
        tapFromField();
        setHourWheel(2);
        tapSetNowButton();


        tapToField();
        setHourWheel(4);
        tapSetNowButton();


        tapNextButton();
        return !driver.findElements(setFrequencyStepTitle).isEmpty();
    }


    public boolean isRepeatsOnLabelDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(repeatsOnLabel)).isDisplayed();
    }


    public String getSelectedFrequencyValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(frequencyDropdownValue)).getText().trim();
    }


    public boolean isRepeatsOnDropdownVisibleAndClickable() {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(repeatsOnDropdownButton));
        return dropdown.isDisplayed() && dropdown.isEnabled();
    }

    public boolean isRepeatsOnSheetTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(repeatsOnSheetTitle)).isDisplayed();
    }


    public boolean areAllRepeatsOnOptionsListed() {
        return !driver.findElements(everyWeekdayOption).isEmpty()
                && !driver.findElements(onlyTodayOption).isEmpty()
                && !driver.findElements(everyWeekendOption).isEmpty();
    }


    public void selectEveryWeekdayOption() {
        wait.until(ExpectedConditions.elementToBeClickable(everyWeekdayOption)).click();
    }


    public void selectOnlyTodayOption() {
        wait.until(ExpectedConditions.elementToBeClickable(onlyTodayOption)).click();
    }


    public void selectEveryWeekendOption() {
        wait.until(ExpectedConditions.elementToBeClickable(everyWeekendOption)).click();
    }


    public boolean isRepeatsOnSheetCloseIconVisibleAndClickable() {
        WebElement close = wait.until(ExpectedConditions.visibilityOfElementLocated(repeatsOnSheetCloseIcon));
        return close.isDisplayed() && close.isEnabled();
    }


    public void tapRepeatsOnSheetCloseIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(repeatsOnSheetCloseIcon)).click();
    }


    public boolean areDayButtonsAlignedHorizontally() {
        List<WebElement> days = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dayCircleButtons));
        if (days.size() < 7) {
            return false;
        }
        int baseY = days.get(0).getLocation().getY();
        for (int i = 1; i < 7; i++) {
            if (Math.abs(days.get(i).getLocation().getY() - baseY) > 15) {
                return false;
            }
        }
        return true;
    }


    /**
     Taps a day circle by index: 0=Sun, 1=Mon, 2=Tue, 3=Wed, 4=Thu, 5=Fri, 6=Sat.
     */
    public void tapDayCircle(int index) {
        List<WebElement> days = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dayCircleButtons));
        // Sort left-to-right by X coordinate so 0=Sun .. 6=Sat consistently
        days.sort((a, b) -> Integer.compare(a.getLocation().getX(), b.getLocation().getX()));
        days.get(index).click();
    }


    public void selectAllDays() {
        List<WebElement> days = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dayCircleButtons));
        days.sort((a, b) -> Integer.compare(a.getLocation().getX(), b.getLocation().getX()));
        for (int i = 0; i < Math.min(7, days.size()); i++) {
            days.get(i).click();
        }
    }


    public void tapWeekdaysOnly() {
        // Select Mon (1) through Fri (5)
        for (int i = 1; i <= 5; i++) {
            tapDayCircle(i);
        }
    }


    public void tapWeekendsOnly() {
        // Select Sun (0) and Sat (6)
        tapDayCircle(0);
        tapDayCircle(6);
    }


    public boolean isNextButtonVisibleOnStep2() {
        WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(nextButton));
        return next.isDisplayed() && next.isEnabled();
    }

    // ==================== Step 2 Remaining Locators (TC_091 - TC_099) ====================


    By customDaysOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Custom Days' OR name CONTAINS[c] 'Custom Days')"
    );


    // ==================== Step 3: Time Fence Title & Confirmation (TC_100 - TC_110) ====================


    By step3Indicator = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Step 3'"
    );


    By timeFenceTitleHeading = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'TimeFence\\nTitle'"
    );


    By timeFenceTitleTextField = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeTextField' AND visible == 1"
    );


    By enterTimeFenceTitlePlaceholder = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Enter Timefence title*'"
    );


    By saveButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND (label == 'Save' OR name == 'Save')"
    );


    By confirmationEnabledTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Time Fence Enabled'"
    );


    By confirmationEnabledDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'notified if your vehicle is used outside the allowed hours'"
    );


    By confirmationCloseIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'CloseX' OR name == 'CloseXBlack' " +
                    "OR name CONTAINS[c] 'close' OR label CONTAINS[c] 'close')"
    );


    // ==================== Time Fence Summary & Enable (TC_111 - TC_125) ====================


    By summaryEditIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name CONTAINS[c] 'edit' OR name CONTAINS[c] 'pencil' " +
                    "OR (type == 'XCUIElementTypeButton' AND rect.x > 320 AND rect.y < 140))"
    );


    By summaryEnabledLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND (label == 'ENABLED' OR label == 'Enabled')"
    );


    By summaryTimeRangeText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label MATCHES '.*\\\\d{1,2}:\\\\d{2}.*'"
    );

    By summaryDisableButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND (label == 'Disable' OR name == 'Disable')"
    );


    By summaryEnableButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND (label == 'Enable' OR name == 'Enable')"
    );


    By summaryRepeatsOnLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Repeats on'"
    );


    By summaryRecentEventsTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Recent Events'"
    );


    By enableConfirmSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Are you sure you want to enable Time Fence?'"
    );


    public void tapOutsideRepeatsOnSheet() {
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> tapParams = new HashMap<>();
        tapParams.put("x", size.width / 2);
        tapParams.put("y", (int) (size.height * 0.18));
        driver.executeScript("mobile: tap", tapParams);
    }


    public void selectCustomDaysOption() {
        wait.until(ExpectedConditions.elementToBeClickable(customDaysOption)).click();
    }


    public boolean isNextButtonEnabledOnStep2() {
        List<WebElement> nextBtns = driver.findElements(nextButton);
        return !nextBtns.isEmpty() && nextBtns.get(0).isEnabled();
    }


    public boolean openStep3TimeFenceTitle() {
        if (!driver.findElements(timeFenceTitleHeading).isEmpty()) {
            return true;
        }
        if (!openStep2SetFrequency()) {
            return false;
        }
        tapRepeatsOnDropdown();
        selectEveryWeekendOption();
        tapNextButton();
        wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceTitleHeading));
        return true;
    }


    public boolean isStep3IndicatorVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(step3Indicator)).isDisplayed();
    }


    public boolean isTimeFenceTitleHeadingDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceTitleHeading)).isDisplayed();
    }


    public boolean isTitleTextFieldVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceTitleTextField)).isDisplayed();
    }


    public boolean isTitlePlaceholderDisplayed() {
        return !driver.findElements(enterTimeFenceTitlePlaceholder).isEmpty();
    }


    public boolean isSaveButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(saveButton)).isDisplayed();
    }


    public boolean isSaveButtonEnabled() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(saveButton)).isEnabled();
    }


    public void enterTimeFenceTitle(String title) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceTitleTextField));
        field.click();
        field.clear();
        field.sendKeys(title);
    }


    public String getEnteredTimeFenceTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceTitleTextField)).getText().trim();
    }


    public void tapSaveButton() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }


    public boolean isConfirmationSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationEnabledTitle)).isDisplayed();
    }


    public boolean isConfirmationDescriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationEnabledDesc)).isDisplayed();
    }


    public boolean isConfirmationCloseIconVisibleAndClickable() {
        WebElement close = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationCloseIcon));
        return close.isDisplayed() && close.isEnabled();
    }


    public void tapConfirmationCloseIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmationCloseIcon)).click();
    }


    public boolean isConfirmationSheetClosed() {
        return driver.findElements(confirmationEnabledTitle).isEmpty();
    }


    public boolean openSummaryScreenIfConfigured() {
        if (isSummaryDashboardDisplayed()) {
            return true;
        }
        tapTimeFenceCardInGarage();
        return isSummaryDashboardDisplayed();
    }


    public boolean isSummaryEditIconVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(summaryEditIcon)).isDisplayed();
    }


    public boolean isSummaryEnabledLabelDisplayed() {
        return !driver.findElements(summaryEnabledLabel).isEmpty();
    }


    public boolean isSummaryTimeRangeDisplayed() {
        return !driver.findElements(summaryTimeRangeText).isEmpty();
    }


    public boolean isSummaryDisableButtonDisplayed() {
        return !driver.findElements(summaryDisableButton).isEmpty();
    }


    public boolean isSummaryEnableButtonDisplayed() {
        return !driver.findElements(summaryEnableButton).isEmpty();
    }


    public void tapSummaryEnableButton() {
        wait.until(ExpectedConditions.elementToBeClickable(summaryEnableButton)).click();
    }


    public boolean isSummaryRepeatsOnLabelDisplayed() {
        return !driver.findElements(summaryRepeatsOnLabel).isEmpty();
    }


    public boolean isSummaryRecentEventsDisplayed() {
        return !driver.findElements(summaryRecentEventsTitle).isEmpty();
    }


    public boolean isEnableConfirmationSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(enableConfirmSheetTitle)).isDisplayed();
    }


    public void tapRepeatsOnDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(repeatsOnDropdownButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(everyWeekdayOption));
    }

    public boolean isRepeatsOnSheetClosed() {
        return driver.findElements(everyWeekdayOption).isEmpty()
                && driver.findElements(everyWeekendOption).isEmpty()
                && driver.findElements(repeatsOnSheetCloseIcon).isEmpty();
    }

    // ==================== Enable Time Fence Bottom Sheet (TC_126 - TC_131) ====================

    By enableSheetButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND rect.y > 450 AND (label == 'Enable' OR name == 'Enable')"
    );

    By sheetInfoIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND rect.y > 300 AND (name CONTAINS[c] 'info' OR name CONTAINS[c] 'shield' " +
                    "OR name CONTAINS[c] 'warning' OR name CONTAINS[c] 'alert')"
    );

    By sheetCloseIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND rect.y > 300 AND (name == 'CloseX' OR name == 'CloseXBlack' " +
                    "OR name CONTAINS[c] 'close' OR label CONTAINS[c] 'close')"
    );

    // ==================== Disable Time Fence Bottom Sheet (TC_132 - TC_139) ====================

    By disableConfirmSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Are you sure you want to disable Time Fence?'"
    );

    By disableSheetButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND rect.y > 450 AND (label == 'Disable' OR name == 'Disable')"
    );

    By disabledSuccessSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Time Fence\\nDisabled'"
    );

    By disabledSuccessDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'You won’t receive alerts if your vehicle is used outside the allowed hours.'"
    );

    // ==================== Modify & Remove Bottom Sheets (TC_140 - TC_156) ====================

    By editOptionsModifyButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Modify' OR name == 'Modify')"
    );

    By editOptionsRemoveButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Remove' OR name == 'Remove')"
    );

    By removeSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Remove\\nTime Fence'"
    );

    By removeSheetDescription = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'This time fence will be deleted'"
    );

    By removeSheetConfirmButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND rect.y > 450 AND (label == 'Remove' OR name == 'Remove')"
    );

    // ==================== Helper Methods (TC_126 - TC_157) ====================

    public boolean isEnableSheetButtonVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(enableSheetButton));
        return btn.isDisplayed() && btn.isEnabled();
    }

    public void tapEnableSheetButton() {
        wait.until(ExpectedConditions.elementToBeClickable(enableSheetButton)).click();
    }

    public boolean isSheetInfoIconDisplayed() {
        return !driver.findElements(sheetInfoIcon).isEmpty();
    }

    public boolean isSheetCloseIconVisibleAndClickable() {
        WebElement close = wait.until(ExpectedConditions.visibilityOfElementLocated(sheetCloseIcon));
        return close.isDisplayed() && close.isEnabled();
    }

    public void tapSheetCloseIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(sheetCloseIcon)).click();
    }

    public boolean isEnableConfirmationSheetClosed() {
        return driver.findElements(enableConfirmSheetTitle).isEmpty();
    }

    public void tapSummaryDisableButton() {
        wait.until(ExpectedConditions.elementToBeClickable(summaryDisableButton)).click();
    }

    public boolean isDisableConfirmationSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(disableConfirmSheetTitle)).isDisplayed();
    }

    public boolean isDisableSheetButtonVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(disableSheetButton));
        return btn.isDisplayed() && btn.isEnabled();
    }

    public void tapDisableSheetButton() {
        wait.until(ExpectedConditions.elementToBeClickable(disableSheetButton)).click();
    }

    public boolean isDisableConfirmationSheetClosed() {
        return driver.findElements(disableConfirmSheetTitle).isEmpty();
    }

    public boolean isDisabledSuccessSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(disabledSuccessSheetTitle)).isDisplayed();
    }

    public boolean isDisabledSuccessDescDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(disabledSuccessDesc)).isDisplayed();
    }

    public void tapSummaryEditIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(summaryEditIcon)).click();
    }

    public boolean isModifyOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editOptionsModifyButton)).isDisplayed();
    }

    public boolean isRemoveOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editOptionsRemoveButton)).isDisplayed();
    }

    public void tapModifyOption() {
        wait.until(ExpectedConditions.elementToBeClickable(editOptionsModifyButton)).click();
    }

    public void tapRemoveOption() {
        wait.until(ExpectedConditions.elementToBeClickable(editOptionsRemoveButton)).click();
    }

    public boolean isRemoveSheetTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeSheetTitle)).isDisplayed();
    }

    public boolean isRemoveSheetDescriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeSheetDescription)).isDisplayed();
    }

    public boolean isRemoveSheetConfirmButtonVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(removeSheetConfirmButton));
        return btn.isDisplayed() && btn.isEnabled();
    }

    public void tapRemoveSheetConfirmButton() {
        wait.until(ExpectedConditions.elementToBeClickable(removeSheetConfirmButton)).click();
    }

    public boolean isRemoveSheetClosed() {
        return driver.findElements(removeSheetTitle).isEmpty();
    }

    public boolean isSetTimeFenceButtonDisplayed() {
        return !driver.findElements(setTimeFenceButton).isEmpty();
    }

    public boolean isStep1SetAllowedHoursDisplayed() {
        return !driver.findElements(setAllowedHoursTitle).isEmpty();
    }

    // ==================== Recent Events Locators (TC_159 - TC_166) ====================

    By recentEventNames = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'Scooter used'"
    );

    By recentEventDescriptions = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS[c] 'off-duty'"
    );

    By recentEventTimestamps = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'Today' OR label CONTAINS[c] 'Yesterday' OR label MATCHES '.*\\\\d{1,2}:\\\\d{2}.*')"
    );

    By recentEventIcons = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND rect.y > 550"
    );

    // ==================== Recent Events Helpers (TC_159 - TC_166) ====================

    public boolean hasRecentEvents() {
        return !driver.findElements(recentEventNames).isEmpty();
    }

    public int getRecentEventNameCount() {
        return driver.findElements(recentEventNames).size();
    }

    public int getRecentEventDescriptionCount() {
        return driver.findElements(recentEventDescriptions).size();
    }

    public int getRecentEventTimestampCount() {
        return driver.findElements(recentEventTimestamps).size();
    }

    public int getRecentEventIconCount() {
        return driver.findElements(recentEventIcons).size();
    }

    public boolean areRecentEventsAlignedVertically() {
        List<WebElement> names = driver.findElements(recentEventNames);
        if (names.size() < 2) {
            return true;
        }
        int baseX = names.get(0).getLocation().getX();
        for (int i = 1; i < names.size(); i++) {
            if (Math.abs(names.get(i).getLocation().getX() - baseX) > 20) {
                return false;
            }
        }
        return true;
    }

    public void scrollRecentEventsDown() {
        Dimension size = driver.manage().window().getSize();
        int x = size.width / 2;
        int startY = (int) (size.height * 0.80);
        int endY = (int) (size.height * 0.45);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.35);
        params.put("fromX", x);
        params.put("fromY", startY);
        params.put("toX", x);
        params.put("toY", endY);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

}
