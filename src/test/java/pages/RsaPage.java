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


public class RsaPage {


    IOSDriver driver;
    WebDriverWait wait;


    public RsaPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    // ==================== Navigation: Home -> My Garage -> Simple RSA ====================


    By homeSettingsOrGarageButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'SettingsIconFilled' OR name CONTAINS[c] 'garage' " +
                    "OR label CONTAINS[c] 'garage' OR name CONTAINS[c] 'settings' OR label CONTAINS[c] 'settings')"
    );


    By myGarageMenuOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'My Garage' OR name CONTAINS[c] 'My Garage')"
    );


    By myGarageHeader = AppiumBy.iOSNsPredicateString(
            "name == 'garage_toolbar_title_label' OR (type == 'XCUIElementTypeStaticText' AND label == 'MY GARAGE')"
    );


    // From your My Garage XML: <XCUIElementTypeButton name="Simple RSA" label="Simple RSA">
    By simpleRsaGarageCard = AppiumBy.iOSNsPredicateString(
            "(type == 'XCUIElementTypeButton' AND name == 'Simple RSA') OR " +
                    "(type == 'XCUIElementTypeStaticText' AND label == 'Simple RSA')"
    );


    // ==================== RSA Screen Locators (TC_RSA_002 - TC_RSA_016) ====================


    // TC_RSA_002 - "RSA" top navigation title
    By rsaScreenTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'RSA'"
    );


    // TC_RSA_003 & TC_RSA_004 - Top-left Back button
    By rsaBackButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'BackButton' OR label == 'Back' OR label == 'My Garage' " +
                    "OR (type == 'XCUIElementTypeButton' AND rect.x < 70 AND rect.y < 120))"
    );


    // TC_RSA_005 - Shield / Tow-truck RSA hero icon
    By rsaHeroShieldIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND rect.y > 120 AND rect.y < 340 " +
                    "AND (name CONTAINS[c] 'rsa' OR name CONTAINS[c] 'shield' OR rect.width > 50)"
    );


//    // TC_RSA_006 - Green "Active" badge below shield icon (Subscribed RSA state)
//    By rsaActiveBadge = AppiumBy.accessibilityId("Active");
//


    // TC_RSA_007 - Header text ("Simple RoadSide Assistance" / "Simple Roadside Assistance")
    By rsaHeaderText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeOther' AND visible == 1 " +
                    "AND name CONTAINS[c] 'rsa_title_label'"
    );


    // TC_RSA_008 - Description bullet 1 ("24x7 emergency assistance in case of accident, breakdown, puncture")
    By rsaEmergencyDescText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] '24x7 emergency assistance in case of accident, breakdown, puncture'"
    );


    // TC_RSA_008 - Description bullet 2 (Unsubscribed: "Get to a charging point safely..." / Subscribed: "when your Simple runs out of charge...")
    By rsaOutOfChargeDescText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'Get to a charging point safely when you run out of charge' " +
                    "OR label CONTAINS[c] 'when your Simple runs out of charge')"
    );


    By rsaLockPinIcon = AppiumBy.accessibilityId("LockUnfilledPin");
    By rsaLocationIcon = AppiumBy.accessibilityId("locationIcon");

    // TC_RSA_010 & TC_RSA_011 - "Find Nearest Dealer" button (Unsubscribed RSA state)
    By findNearestDealerButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Find Nearest Dealer' OR name == 'Find Nearest Dealer')"
    );


    // WebView or Simple Stores / website indicator if opened in-app
    By simpleWebsiteOrStoresView = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (type == 'XCUIElementTypeWebView' OR label CONTAINS[c] 'Simple' " +
                    "OR label CONTAINS[c] 'Dealer' OR label CONTAINS[c] 'Stores')"
    );


//    // TC_RSA_012 & TC_RSA_013 - "Call +91..." row & right navigation chevron (Subscribed RSA state)
//    By callWithNumberRow = AppiumBy.iOSNsPredicateString(
//            "type == 'XCUIElementTypeButton' AND visible == 1 AND label CONTAINS 'Call +919037874787 '"
//    );
//
//
//    By callNavigationIcon = AppiumBy.iOSNsPredicateString(
//            "type == 'XCUIElementTypeImage' AND visible == 1 " +
//                    "AND (name == 'BackArrow' OR name CONTAINS[c] 'arrow' OR name CONTAINS[c] 'chevron') AND rect.y > 520"
//    );


    // iOS Phone call confirmation alert / system dialer prompt
    By iosCallConfirmationPrompt = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (type == 'XCUIElementTypeAlert' OR label CONTAINS 'Call ' OR name CONTAINS 'Call')"
    );


    // TC_RSA_014 - No Internet screen
    By noInternetText = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'No Internet' OR label CONTAINS[c] 'No Connection' OR label CONTAINS[c] 'Offline')"
    );

    // TC_RSA_006 - Match 'Active' regardless of whether SwiftUI exposes it on a StaticText, Button, or Other
    By rsaActiveBadge = AppiumBy.iOSNsPredicateString(
            "(label == 'Active' OR name == 'Active' OR value == 'Active') AND rect.y > 150 AND rect.y < 480"
    );

    // TC_RSA_012 & TC_RSA_013 - Match 'Call +91...' whether exposed as Button, Other, or StaticText
    By callWithNumberRow = AppiumBy.iOSNsPredicateString(
            "(label BEGINSWITH[c] 'Call' OR name BEGINSWITH[c] 'Call' OR value BEGINSWITH[c] 'Call') AND rect.y > 400"
    );

    // Match right chevron even if SwiftUI sets visible == false inside a parent Button
    By callNavigationIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND rect.y > 450 " +
                    "AND (name == 'forwordArrow' OR name == 'BackArrow' OR name CONTAINS[c] 'arrow' OR name CONTAINS[c] 'chevron')"
    );





    // ==================== Navigation & Scroll Helpers ====================


    public void navigateToMyGarage() {
        if (!driver.findElements(myGarageHeader).isEmpty()) {
            return;
        }
        // If already inside RSA screen, tap back to My Garage
        if (!driver.findElements(rsaScreenTitle).isEmpty()) {
            tapBackIcon();
            wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader));
            return;
        }
        wait.until(ExpectedConditions.elementToBeClickable(homeSettingsOrGarageButton)).click();
        if (!driver.findElements(myGarageMenuOption).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(myGarageMenuOption)).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader));
    }


    public void scrollGarageDown() {
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", size.width / 2);
        params.put("fromY", (int) (size.height * 0.78));
        params.put("toX", size.width / 2);
        params.put("toY", (int) (size.height * 0.28));
        driver.executeScript("mobile: dragFromToForDuration", params);
    }


    public void scrollGarageToTop() {
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", size.width / 2);
        params.put("fromY", (int) (size.height * 0.28));
        params.put("toX", size.width / 2);
        params.put("toY", (int) (size.height * 0.80));
        driver.executeScript("mobile: dragFromToForDuration", params);
    }


    public void swipeGarageScooterCarouselLeft() {
        Dimension size = driver.manage().window().getSize();
        int y = (int) (size.height * 0.32);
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


    public void tapSimpleRsaCardInGarage() {
        for (int i = 0; i < 4; i++) {
            List<WebElement> cards = driver.findElements(simpleRsaGarageCard);
            if (!cards.isEmpty() && cards.get(0).isDisplayed()) {
                cards.get(0).click();
                return;
            }
            scrollGarageDown();
        }
        wait.until(ExpectedConditions.elementToBeClickable(simpleRsaGarageCard)).click();
    }


    public void openRsaScreen() {
        if (!driver.findElements(rsaScreenTitle).isEmpty()) {
            return;
        }
        navigateToMyGarage();
        tapSimpleRsaCardInGarage();
        wait.until(ExpectedConditions.visibilityOfElementLocated(rsaScreenTitle));
    }


    /**
     Cycles through Garage vehicles until an Active / Subscribed RSA screen is found.
     */
//    public boolean openSubscribedRsaScreen() {
//        openRsaScreen();
//        if (isActiveBadgeDisplayed() || isCallWithNumberDisplayed()) {
//            return true;
//        }
//        for (int i = 0; i < 5; i++) {
//            tapBackIcon();
//            wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader));
//            scrollGarageToTop();
//            swipeGarageScooterCarouselLeft();
//            tapSimpleRsaCardInGarage();
//            wait.until(ExpectedConditions.visibilityOfElementLocated(rsaScreenTitle));
//            if (isActiveBadgeDisplayed() || isCallWithNumberDisplayed()) {
//                return true;
//            }
//        }
//        return false;
//    }


    /**
     Cycles through Garage vehicles until an Unsubscribed RSA screen ("Find Nearest Dealer") is found.
     */
    public boolean openUnsubscribedRsaScreen() {
        openRsaScreen();
        if (isFindNearestDealerButtonDisplayed()) {
            return true;
        }
        for (int i = 0; i < 5; i++) {
            tapBackIcon();
            wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader));
            scrollGarageToTop();
            swipeGarageScooterCarouselLeft();
            tapSimpleRsaCardInGarage();
            wait.until(ExpectedConditions.visibilityOfElementLocated(rsaScreenTitle));
            if (isFindNearestDealerButtonDisplayed()) {
                return true;
            }
        }
        return false;
    }


    // ==================== Verification & Action Methods (TC_RSA_001 - TC_RSA_016) ====================


    public boolean isRsaScreenTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rsaScreenTitle)).isDisplayed();
    }


    public boolean isBackIconVisibleAndClickable() {
        WebElement backBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(rsaBackButton));
        return backBtn.isDisplayed() && backBtn.isEnabled();
    }


    public void tapBackIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(rsaBackButton)).click();
    }


    public boolean isGarageScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader)).isDisplayed();
    }


    public boolean isRsaHeroIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rsaHeroShieldIcon)).isDisplayed();
    }


//    public boolean isActiveBadgeDisplayed() {
//        return !driver.findElements(rsaActiveBadge).isEmpty();
//    }


    public boolean isHeaderTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rsaHeaderText)).isDisplayed();
    }


    public boolean isDescriptionTextDisplayed() {
        boolean hasFirstBullet = !driver.findElements(rsaEmergencyDescText).isEmpty();
        boolean hasSecondBullet = !driver.findElements(rsaOutOfChargeDescText).isEmpty();
        return hasFirstBullet && hasSecondBullet;
    }


    public boolean areDescriptionIconsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rsaLockPinIcon)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(rsaLocationIcon)).isDisplayed();
    }

    public boolean isFindNearestDealerButtonDisplayed() {
        return !driver.findElements(findNearestDealerButton).isEmpty();
    }


    public void tapFindNearestDealerButton() {
        wait.until(ExpectedConditions.elementToBeClickable(findNearestDealerButton)).click();
    }


    public boolean isNavigatedToSimpleEnergyWebsite() {
        // State 4 == RUNNING_IN_FOREGROUND
        boolean safariActive = driver.queryAppState("com.apple.mobilesafari").ordinal() == 4;
        boolean appBackgrounded = driver.queryAppState("com.sepl.ios").ordinal() != 4;
        boolean inAppWebView = !driver.findElements(simpleWebsiteOrStoresView).isEmpty()
                && driver.findElements(rsaScreenTitle).isEmpty();
        return safariActive || appBackgrounded || inAppWebView;
    }


    public void returnToSimpleConnectApp() {
        driver.activateApp("com.sepl.ios");
    }


//    public boolean isCallWithNumberDisplayed() {
//        List<WebElement> callLabels = driver.findElements(callWithNumberRow);
//        if (callLabels.isEmpty()) {
//            return false;
//        }
//        String text = callLabels.get(0).getText().trim();
//        boolean hasNumber = text.matches("Call\\s+\\+?\\d[\\d\\s-]{7,}");
//        boolean hasNavIcon = !driver.findElements(callNavigationIcon).isEmpty();
//        return callLabels.get(0).isDisplayed() && hasNumber && hasNavIcon;
//    }


    public void tapCallButton() {
        wait.until(ExpectedConditions.elementToBeClickable(callWithNumberRow)).click();
    }


    public boolean isNavigatedToCallAppOrPrompt() {
        boolean phoneAppActive = driver.queryAppState("com.apple.mobilephone").ordinal() == 4;
        boolean appBackgrounded = driver.queryAppState("com.sepl.ios").ordinal() != 4;
        boolean systemAlertShown = !driver.findElements(iosCallConfirmationPrompt).isEmpty();
        return phoneAppActive || appBackgrounded || systemAlertShown;
    }


    public boolean isNoInternetScreenDisplayed() {
        return !driver.findElements(noInternetText).isEmpty();
    }


    public void setAppearanceMode(String mode) {
        Map<String, Object> params = new HashMap<>();
        params.put("mode", mode);
        driver.executeScript("mobile: setAppearance", params);
    }

    private void waitForRsaBodyToLoad() {
        By anyRsaActionState = AppiumBy.iOSNsPredicateString(
                "label == 'Find Nearest Dealer' OR name == 'Find Nearest Dealer' " +
                        "OR label BEGINSWITH[c] 'Call' OR name BEGINSWITH[c] 'Call' " +
                        "OR label == 'Active'"
        );
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6))
                    .until(ExpectedConditions.presenceOfElementLocated(anyRsaActionState));
        } catch (Exception ignored) {
        }
    }

    public void swipeGarageScooterCarouselRight() {
        Dimension size = driver.manage().window().getSize();
        int y = (int) (size.height * 0.32);
        int startX = (int) (size.width * 0.15);
        int endX = (int) (size.width * 0.85);

        Map<String, Object> params = new HashMap<>();
        params.put("duration", 0.3);
        params.put("fromX", startX);
        params.put("fromY", y);
        params.put("toX", endX);
        params.put("toY", y);
        driver.executeScript("mobile: dragFromToForDuration", params);
    }


    private boolean isAtEndOfCarousel() {
        By endCounter = AppiumBy.iOSNsPredicateString(
                "type == 'XCUIElementTypeStaticText' AND (label == '6/6' OR label == '5/5' OR label == '4/4' OR label == '3/3' OR label == '2/2')"
        );
        return !driver.findElements(endCounter).isEmpty();
    }

    public boolean openSubscribedRsaScreen() {
        openRsaScreen();
        waitForRsaBodyToLoad();
        if (isActiveBadgeDisplayed() || isCallWithNumberDisplayed()) {
            return true;
        }

        boolean swipeRight = false;
        for (int i = 0; i < 6; i++) {
            tapBackIcon();
            wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader));
            scrollGarageToTop();

            if (i == 0 && isAtEndOfCarousel()) {
                swipeRight = true;
            }

            if (swipeRight) {
                swipeGarageScooterCarouselRight();
            } else {
                swipeGarageScooterCarouselLeft();
            }

            tapSimpleRsaCardInGarage();
            wait.until(ExpectedConditions.visibilityOfElementLocated(rsaScreenTitle));
            waitForRsaBodyToLoad();

            if (isActiveBadgeDisplayed() || isCallWithNumberDisplayed()) {
                return true;
            }
        }
        return false;
    }

    public boolean isActiveBadgeDisplayed() {
        waitForRsaBodyToLoad();
        return !driver.findElements(rsaActiveBadge).isEmpty();
    }

    public boolean isCallWithNumberDisplayed() {
        waitForRsaBodyToLoad();
        List<WebElement> callElements = driver.findElements(callWithNumberRow);
        if (callElements.isEmpty()) {
            return false;
        }

        String text = "";
        for (WebElement el : callElements) {
            String candidate = el.getAttribute("label");
            if (candidate != null && candidate.matches("(?i).*Call.*\\d{6,}.*")) {
                text = candidate.trim();
                break;
            }
        }
        if (text.isEmpty()) {
            text = callElements.get(0).getText().trim();
        }

        boolean hasPhoneDigits = text.replaceAll("[^0-9]", "").length() >= 8;
        // Check for explicit arrow image OR full-width clickable Call row/button container
        boolean hasNavArrowOrButton = !driver.findElements(callNavigationIcon).isEmpty()
                || callElements.get(0).getSize().getWidth() > 250;

        System.out.println("Detected Active RSA Call Row: " + text);
        return hasPhoneDigits && hasNavArrowOrButton;
    }
}