package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AirstickPage {

    IOSDriver driver;
    WebDriverWait wait;

    public AirstickPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By myGarageHeader = AppiumBy.iOSNsPredicateString(
            "name == 'My Garage' OR (type == 'XCUIElementTypeStaticText' AND label == 'MY GARAGE')"
    );

    By homeSettingsOrGarageButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name CONTAINS[c] 'garage' OR label CONTAINS[c] 'SettingsIconFilled' " +
                    "OR name CONTAINS[c] 'settings' OR label CONTAINS[c] 'settings' " +
                    "OR name == 'AccountSectionIcon')"
    );

    By myGarageMenuOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'SettingsIconFilled' OR name CONTAINS[c] 'SettingsIconFilled')"
    );


    // TC_001 - "TYRE PRESSURE" section label
    By tyrePressureLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'TYRE PRESSURE'"
    );

    // TC_002 - Default ideal PSI values & rider/pillion icons
    By withoutPillionIcon = AppiumBy.accessibilityId("withoutPillion");
    By withPillionIcon = AppiumBy.accessibilityId("withPillion");
    By unladenPsiText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'F 30, R 30'"
    );
    By ladenPsiText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'F 30, R 32'"
    );

    // TC_003 - Info icon & ideal tyre pressure note
    By tyrePressureInfoIcon = AppiumBy.accessibilityId("InfoIcon");
    By tyrePressureInfoText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS 'ideal tyre pressure'"
    );

    // TC_004, TC_005, TC_007, TC_008 - Unsubscribed "Unlock with Subscription" card
    By unlockWithSubscriptionTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Unlock with Subscription'"
    );
    By unlockWithSubscriptionDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label == 'Track real-time tyre pressure instantly with Simple SuperPack'"
    );

    // TC_006 - TpmsIcon / AirStick icon & forward arrow
    By tpmsIcon = AppiumBy.accessibilityId("TpmsIcon");
    By cardForwardArrow = AppiumBy.accessibilityId("forwordArrow");

    // TC_007 - Subscription screen header after tapping "Unlock with Subscription"
    By subscriptionScreenHeader = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'SUBSCRIPTION'"
    );

    // TC_009 - TC_021 - Subscribed "Air Stick" card in My Garage
    By airStickCardTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Air Stick" +
                    "'"
    );
    By airStickCardDesc = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS 'Stop guessing your tyre PSI'"
    );


    // TC_022 - "AIRSTICK" top bar title
    By airstickScreenHeader = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'AIRSTICK'"
    );

    // TC_023 & TC_024 - Top-left Back button
    By airstickBackButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'BackButton' OR label == 'Back' OR (type == 'XCUIElementTypeButton' AND rect.x < 60 AND rect.y < 120))"
    );

    // TC_025 & TC_026 - Top-right Support headset button
    By airstickSupportButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name CONTAINS[c] 'Support' OR label CONTAINS[c] 'Support' " +
                    "OR (type == 'XCUIElementTypeButton' AND rect.x > 320 AND rect.y < 120))"
    );
    By supportScreenIndicator = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Support' OR name CONTAINS[c] 'Support' OR label CONTAINS[c] 'Help')"
    );

    // TC_027 - Subtitle under AIRSTICK header
    By airstickSubtitleText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS 'Maintain optimal tyre pressure for maximum range'"
    );

    // TC_028, TC_029, TC_030, TC_031 - Three status cards (OPTIMUM, LOW / HIGH, CRITICAL)
    By optimumStatusLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'OPTIMUM'"
    );
    By lowHighStatusLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'LOW / HIGH'"
    );
    By criticalStatusLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'CRITICAL'"
    );

    // TC_035 & TC_036 - Laden & Unladen labels and PSI values inside OPTIMUM card
    By ladenLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'Laden'"
    );
    By unladenLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'Unladen'"
    );

    // TC_037 - Bottom footer instruction text
    By bottomInstructionText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS 'Lower/Higher the tyre pressure can reduce the range and performance'"
    );

    // TC_038 - No Internet screen
    By noInternetText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'No Internet' OR label CONTAINS[c] 'No Connection' OR label CONTAINS[c] 'Offline')"
    );

    // TC_009 - "AIRSTICK" uppercase card header (shown when AirStick hardware is paired)
    By airstickLiveCardHeader = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'AIRSTICK' AND rect.y > 450"
    );

    // TC_010 & TC_014 - Numeric PSI values (e.g., "34", "28", "12", "02")
    By livePsiNumericValues = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label MATCHES '^[0-9]{1,2}$' AND rect.y > 500"
    );

    // TC_011 - Checkmark circle icon shown beside each PSI
    By livePsiCheckmarkIcons = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name CONTAINS[c] 'tick' OR name CONTAINS[c] 'check' OR label CONTAINS[c] 'check') AND rect.y > 500"
    );

    // TC_012 - "PSI" unit labels shown for both front and back tyres
    By livePsiUnitLabels = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'PSI' AND rect.y > 500"
    );

    // TC_013 - "Front - ..." and "Back - ..." labels
    By frontTyreStatusLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label BEGINSWITH 'Front -'"
    );
    By backTyreStatusLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label BEGINSWITH 'Back -'"
    );

    // TC_016, TC_017, TC_018 - Specific threshold states ("OPTIMUM", "LOW", "CRITICAL")
    By optimumThresholdText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'OPTIMUM' AND rect.y > 500"
    );
    By lowThresholdText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'LOW' AND rect.y > 500"
    );
    By criticalThresholdText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'CRITICAL' AND rect.y > 500"
    );



    public void navigateToMyGarage() {
        if (!driver.findElements(myGarageMenuOption).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(myGarageMenuOption)).click();
        }
    }


    public void swipeScooterCarouselLeft() {
        Dimension size = driver.manage().window().getSize();
        int y = (int) (size.height * 0.35);
        int startX = (int) (size.width * 0.85);
        int endX = (int) (size.width * 0.15);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", startX);
        params.put("fromY", y);
        params.put("toX", endX);
        params.put("toY", y);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }

    public void ensureUnsubscribedScooterSelected() {
        navigateToMyGarage();
        for (int i = 0; i < 6; i++) {
            if (!driver.findElements(unlockWithSubscriptionTitle).isEmpty()) {
                return;
            }
            swipeScooterCarouselLeft();
        }
    }

    public void ensureSubscribedScooterSelected() {
        navigateToMyGarage();
        for (int i = 0; i < 6; i++) {
            if (!driver.findElements(airStickCardTitle).isEmpty()) {
                return;
            }
            swipeScooterCarouselLeft();
        }
    }

    public void openAirstickScreen() {
        ensureSubscribedScooterSelected();
        wait.until(ExpectedConditions.visibilityOfElementLocated(airStickCardTitle)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(airstickScreenHeader));
    }


    public boolean isTyrePressureLabelDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tyrePressureLabel)).isDisplayed();
    }

    public boolean areDefaultTyrePressureValuesAndIconsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(withoutPillionIcon)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(withPillionIcon)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(unladenPsiText)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(ladenPsiText)).isDisplayed();
    }

    public boolean isIdealTyrePressureInfoTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tyrePressureInfoIcon)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(tyrePressureInfoText)).isDisplayed();
    }

    public boolean isUnlockWithSubscriptionCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(unlockWithSubscriptionTitle)).isDisplayed();
    }

    public boolean isSubscriptionDescriptionTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(unlockWithSubscriptionDesc)).isDisplayed();
    }

    public boolean areAirstickAndNavigationIconsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tpmsIcon)).isDisplayed()
                && !driver.findElements(cardForwardArrow).isEmpty();
    }

    public void tapUnlockWithSubscriptionBanner() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(unlockWithSubscriptionTitle)).click();
    }

    public boolean isRedirectedToSubscriptionScreen() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionScreenHeader)).isDisplayed();
    }

    public boolean isAirstickCardDisplayedForSubscribedUser() {
        return !driver.findElements(airStickCardTitle).isEmpty();
    }

    public boolean isAirstickTopHeaderDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(airstickScreenHeader)).isDisplayed();
    }

    public boolean isBackIconVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(airstickBackButton)).isDisplayed();
    }

    public void tapBackIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(airstickBackButton)).click();
    }

    public boolean isMyGarageScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader)).isDisplayed();
    }

    public boolean isSupportIconVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(airstickSupportButton)).isDisplayed();
    }

    public void tapSupportIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(airstickSupportButton)).click();
    }

    public boolean isNavigatedToSupportScreen() {
        return !wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(supportScreenIndicator)).isEmpty();
    }

    public boolean isAirstickDescriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(airstickSubtitleText)).isDisplayed();
    }

    public boolean areAllThreeStatusCardsDisplayedInOrder() {
        WebElement opt = wait.until(ExpectedConditions.visibilityOfElementLocated(optimumStatusLabel));
        WebElement lowHigh = wait.until(ExpectedConditions.visibilityOfElementLocated(lowHighStatusLabel));
        WebElement critical = wait.until(ExpectedConditions.visibilityOfElementLocated(criticalStatusLabel));

        return opt.isDisplayed()
                && lowHigh.isDisplayed()
                && critical.isDisplayed()
                && opt.getLocation().getY() < lowHigh.getLocation().getY()
                && lowHigh.getLocation().getY() < critical.getLocation().getY();
    }

    public boolean isOptimumCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(optimumStatusLabel)).isDisplayed();
    }

    public boolean isLowHighCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lowHighStatusLabel)).isDisplayed();
    }

    public boolean isCriticalCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(criticalStatusLabel)).isDisplayed();
    }

    public boolean areLadenAndUnladenLabelsAndIconsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ladenLabel)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(unladenLabel)).isDisplayed()
                && !driver.findElements(withPillionIcon).isEmpty()
                && !driver.findElements(withoutPillionIcon).isEmpty();
    }

    public boolean isOptimumPsiShownForLadenAndUnladen() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ladenPsiText)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(unladenPsiText)).isDisplayed();
    }

    public boolean isBottomInstructionTextDisplayedWithInfoIcon() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bottomInstructionText)).isDisplayed()
                && !driver.findElements(tyrePressureInfoIcon).isEmpty();
    }

    public boolean isNoInternetScreenDisplayed() {
        return !driver.findElements(noInternetText).isEmpty();
    }

    public void setAppearanceMode(String mode) {
        Map<String, Object> params = new HashMap<>();
        params.put("mode", mode);
        driver.executeScript("mobile: setAppearance", params);
    }

    public boolean isLiveAirstickTelemetryCardDisplayed() {
        return !driver.findElements(airstickLiveCardHeader).isEmpty();
    }


    public boolean areBothLiveTyrePressuresDisplayed() {
        return driver.findElements(livePsiNumericValues).size() >= 2;
    }


    public boolean areCheckmarkIconsShownBesideBothPsi() {
        return driver.findElements(livePsiCheckmarkIcons).size() >= 2;
    }


    public boolean isPsiUnitShownForBothTyres() {
        return driver.findElements(livePsiUnitLabels).size() >= 2;
    }


    public boolean areFrontAndBackLabelsDisplayed() {
        return !driver.findElements(frontTyreStatusLabel).isEmpty()
                && !driver.findElements(backTyreStatusLabel).isEmpty();
    }


    public boolean isOptimumStatusDisplayedOnCard() {
        return !driver.findElements(optimumThresholdText).isEmpty();
    }


    public boolean isLowStatusDisplayedOnCard() {
        return !driver.findElements(lowThresholdText).isEmpty();
    }


    public boolean isCriticalStatusDisplayedOnCard() {
        return !driver.findElements(criticalThresholdText).isEmpty();
    }
}