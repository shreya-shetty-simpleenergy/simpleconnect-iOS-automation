package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class ProfilePage {
    IOSDriver driver;
    WebDriverWait wait;

    public ProfilePage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By profileBottomNav = AppiumBy.accessibilityId("bottom_navigation_my_account_button");
    By generalSettingsTitle = AppiumBy.accessibilityId("GENERAL SETTINGS");
    By notificationsSettingsCard = AppiumBy.accessibilityId("my_account_notifications_settings_button");
    By notificationsBellIcon = AppiumBy.accessibilityId("BellUnfilled");
    By navigationIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"forwordArrow\"`][2]");
    By notificationsHeaderText = AppiumBy.accessibilityId("notification_settings_toolbar_title_label");
    By backButton = AppiumBy.accessibilityId("BackButton");
    By subHeaderText = AppiumBy.accessibilityId("notification_settings_section_title_label");
    By allNotificationsCard = AppiumBy.accessibilityId("notification_settings_all_notifications_row");
    By allNotificationDescText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Never miss anything important\"`][1]");
    By allNotificationsToggle = AppiumBy.xpath("(//XCUIElementTypeSwitch[@value=\"0\"])[3]");
    By allNotificationsToggleOn = AppiumBy.xpath("(//XCUIElementTypeSwitch[@value=\"1\"])[4]");
    By chargingAlertsToggle = AppiumBy.xpath("(//XCUIElementTypeSwitch[@value=\"0\"])[7]");
    By chargingAlertsToggleOn = AppiumBy.xpath("(//XCUIElementTypeSwitch[@value=\"1\"])[4]");
    By chargingAlertsCard = AppiumBy.accessibilityId("notification_settings_charging_alerts_row");
    By chargingAlertsDescText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Never miss anything important\"`][2]");
    By saveButton = AppiumBy.accessibilityId("notification_settings_save_button");
    By allNotificationsRow = AppiumBy.accessibilityId("notification_settings_all_notifications_row");
    By appLockCard = AppiumBy.accessibilityId("my_account_app_lock_button");
    By lockIcon = AppiumBy.accessibilityId("UnlockIcon");
    By smartWatchCard = AppiumBy.accessibilityId("my_account_smartwatch_button");
    By watchIcon = AppiumBy.accessibilityId("SmartwatchIntegration");
    By simpleWatchHeaderText = AppiumBy.accessibilityId("simple_watch_toolbar_title_label");
    By watchScreenTitle = AppiumBy.accessibilityId("simple_watch_title_label");
    By watchDescText = AppiumBy.accessibilityId("simple_watch_subtitle_label");
    By simpleAppCard = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"simple_watch_installed_banner\"`][1]");
    By simpleAppCardTitle = AppiumBy.iOSNsPredicateString("name == \"simple_watch_installed_banner\" AND label == \"Simple app on your Apple watch\"");
    By simpleAppCardDesc = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"simple_watch_installed_banner\"`][2]");
    By simpleAppCardIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"simple_watch_installed_banner\"`]");
    By howItWorksCard = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"simple_watch_how_it_works_button\"`]");
    By howItWorksBottomSheetTitle = AppiumBy.accessibilityId("simple_watch_how_it_works_sheet_title_label");
    By howItWorksDesc = AppiumBy.accessibilityId("Your Bluetooth should be on all the time. The watch will auto-connect to your phone when its nearby.");
    By howItWorksPoint1 = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"1. Download the app on your mobile-\n" +
            "It will automatically get installed on your\n" +
            "watch with no extra steps needed.\"]");
    By howItWorksPoint2 = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"2. All Real time notifications are seamlessly\n" +
            "synced to your watch app.\"]");
    By understoodBtn = AppiumBy.accessibilityId("simple_watch_how_it_works_understood_button");
    By howItWorksBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By infoText = AppiumBy.accessibilityId("Simple Stack. All rights reserved ");
    By otaUpdatesCard = AppiumBy.accessibilityId("my_account_ota_button");
    By otaUpdatesCardIcon = AppiumBy.accessibilityId("CloudIcon");
    By otaUpdatesScreenTitle = AppiumBy.accessibilityId("SOFTWARE");
    By otaUpdatesBackIcon = AppiumBy.accessibilityId("BackButton");
    By superStackIcon = AppiumBy.iOSNsPredicateString("name == \"ota_screen\" AND label == \"SuperStackIcon\"");
    By otaSubtitleText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"ota_screen\"`][2]");
    By releaseNotesBtn = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"ota_screen\"`][3]");
    By otaTitleText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"ota_screen\"`][1]");
    By transferOwnershipCard = AppiumBy.accessibilityId("my_account_transfer_ownership_button");
    By transferOwnershipIcon = AppiumBy.accessibilityId("TransterOwnershipIcon");
    By followAtSimpleCard = AppiumBy.accessibilityId("my_account_follow_simple_button");
    By followAtSimpleCardIcon = AppiumBy.accessibilityId("InstagramLogo");
    By logoutCard = AppiumBy.accessibilityId("my_account_logout_button");
    By logoutConfirmationText = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"Sure you want\n" +
            "to Log out?\"]");
    By logoutYesBtn = AppiumBy.accessibilityId("Yes");
    By logoutCancelBtn = AppiumBy.accessibilityId("Cancel");
    By loginScreen = AppiumBy.accessibilityId("loginScreenBg");

















    public void tapProfileIconInBottomNavigation() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileBottomNav)).click();
    }

    public void isGeneralSettingsTitleDisplayed() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(generalSettingsTitle)).getText();
        System.out.println("Title : " +title);
    }
    public boolean isNotificationsCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notificationsSettingsCard)).isDisplayed();
    }
    public boolean isBellIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notificationsBellIcon)).isDisplayed();
    }
    public boolean isNavigationIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navigationIcon)).isDisplayed();
    }
    public void tapNavigationIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(navigationIcon)).click();
    }
    public void tapNotificationsSettings() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(notificationsSettingsCard)).click();
    }
    public boolean isNotificationsHeaderTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notificationsHeaderText)).isDisplayed();
    }
    public boolean isNotificationsBackBtnVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(backButton)).isDisplayed();
    }
    public void tapBackBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(backButton)).click();
    }
    public void isSubHeaderTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(subHeaderText)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isAllNotificationsCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(allNotificationsCard)).isDisplayed();
    }
    public void isAllNotificationsDescTextDisplayed() {
        String desc = wait.until(ExpectedConditions.visibilityOfElementLocated(allNotificationDescText)).getText();
        System.out.println("Text : " +desc);
    }
    public boolean isAllNotificationsToggleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(allNotificationsToggle)).isDisplayed();
    }
    public boolean isChargingAlertsCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingAlertsCard)).isDisplayed();
    }
    public void isChargingAlertsDescTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(chargingAlertsDescText)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isChargingAlertsToggleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingAlertsToggle)).isDisplayed();
    }
    public void enableAllNotifications() {

        WebElement toggle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(allNotificationsToggle));

        if ("0".equals(toggle.getAttribute("value"))) {
            toggle.click();
        }
    }
    public boolean isAllNotificationsToggleEnabled() {

        WebElement toggle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(allNotificationsRow));

        return "1".equals(toggle.getAttribute("value"));
    }

    public boolean isChargingAlertsToggleEnabled() {

        WebElement toggle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(chargingAlertsToggleOn));

        return "1".equals(toggle.getAttribute("value"));
    }
    public void disableAllNotifications() {

        WebElement toggle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(allNotificationsToggleOn));

        if ("1".equals(toggle.getAttribute("value"))) {
            toggle.click();
        }
    }
    public boolean isAllNotificationsToggleDisabled() {

        return "0".equals(
                wait.until(ExpectedConditions.visibilityOfElementLocated(allNotificationsToggle))
                        .getAttribute("value"));
    }
    public void enableChargingAlertsToggle() {

        WebElement toggle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(chargingAlertsToggle));

        if ("0".equals(toggle.getAttribute("value"))) {
            toggle.click();
        }
    }

    public void disableChargingAlertsToggle() {

        WebElement toggle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(chargingAlertsToggleOn));

        if ("1".equals(toggle.getAttribute("value"))) {
            toggle.click();
        }
    }

    public boolean isChargingAlertsToggleDisabled() {

        return "0".equals(
                wait.until(ExpectedConditions.visibilityOfElementLocated(chargingAlertsToggle))
                        .getAttribute("value"));
    }
    public void tapSaveButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(saveButton)).click();
    }
    public boolean isAppLockCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(appLockCard)).isDisplayed();
    }
    public void tapOnAppLockCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(appLockCard)).click();
    }
    public boolean isLockIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lockIcon)).isDisplayed();
    }
    public boolean isSmartWatchCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(smartWatchCard)).isDisplayed();
    }
    public boolean isWatchIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(watchIcon)).isDisplayed();
    }
    public void tapSmartWatchIntegrationCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(smartWatchCard)).click();
    }
    public boolean isSimpleWatchHeaderTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(simpleWatchHeaderText)).isDisplayed();
    }
    public void isScreenTitleDisplayed() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(watchScreenTitle)).getText();
        System.out.println("Title : " +title);
    }
    public void isDescTextDisplayedInWatchScreen() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(watchDescText)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isCarouselPageDisplayed(String pageId) {
        By pageLocator = AppiumBy.accessibilityId(pageId);

        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(pageLocator))
                .isDisplayed();
    }

    public void swipeCarouselLeft() {

        WebElement carousel = driver.findElement(
                AppiumBy.className("XCUIElementTypeCollectionView"));

        Rectangle rect = carousel.getRect();

        int startX = rect.x + (int)(rect.width * 0.95);
        int endX   = rect.x + (int)(rect.width * 0.05);
        int y      = rect.y + rect.height / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX, y));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(new Pause(finger, Duration.ofMillis(300)));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(800),
                PointerInput.Origin.viewport(),
                endX, y));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }
    public void swipeCarouselRight() {

        WebElement carousel = driver.findElement(
                AppiumBy.className("XCUIElementTypeCollectionView"));

        Rectangle rect = carousel.getRect();

        int startX = rect.x + (int) (rect.width * 0.05);
        int endX = rect.x + (int) (rect.width * 0.95);
        int y = rect.y + rect.height / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                y));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(new Pause(finger, Duration.ofMillis(300)));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(800),
                PointerInput.Origin.viewport(),
                endX,
                y));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }

    public boolean isSimpleAppCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(simpleAppCard)).isDisplayed();
    }
    public void isTitleDisplayedInSimpleAppCard() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(simpleAppCardTitle)).getText();
        System.out.println("Card Title : " +title );
    }
    public void isDescDisplayedForSimpleAppCard() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(simpleAppCardDesc)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isIconDisplayedForSimpleAppCard() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(simpleAppCardIcon)).isDisplayed();
    }
    public boolean isHowItWorksCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(howItWorksCard)).isDisplayed();
    }
    public void tapHowItWorksCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(howItWorksCard)).click();
    }
    public boolean isHowItWorksBottomSheetTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(howItWorksBottomSheetTitle)).isDisplayed();
    }
    public void isDescTextDisplayedInHowItWorksBS() {
        String descText = wait.until(ExpectedConditions.visibilityOfElementLocated(howItWorksDesc)).getText();
        System.out.println("Text : " +descText);
    }
    public void areHowItWorksPointsDisplayed() {
        String step1 = wait.until(ExpectedConditions.visibilityOfElementLocated(howItWorksPoint1)).getText();
        String step2 = wait.until(ExpectedConditions.visibilityOfElementLocated(howItWorksPoint2)).getText();

        System.out.println("Step1 : " +step1);
        System.out.println("Step2 : " +step2);
    }
    public boolean isUnderstoodButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(understoodBtn)).isDisplayed();
    }
    public void tapUnderstoodButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(understoodBtn)).click();
    }
    public boolean isCloseIconDisplayedInHowItWorksSheet() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(howItWorksBottomSheetClose)).isDisplayed();
    }
    public void tapHowItWorksBottomSheetClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(howItWorksBottomSheetClose)).click();
    }
    public boolean isInfoTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(infoText)).isDisplayed();
    }
    public boolean isOtaUpdatesCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(otaUpdatesCard)).isDisplayed();
    }
    public boolean isCloudIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(otaUpdatesCardIcon)).isDisplayed();
    }
    public void tapOtaUpdatesCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(otaUpdatesCard)).click();
    }
    public boolean isOtaScreenTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(otaUpdatesScreenTitle)).isDisplayed();
    }
    public boolean isOtaBackIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(otaUpdatesBackIcon)).isDisplayed();
    }
    public void tapOtaBackIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(otaUpdatesBackIcon)).click();
    }
    public boolean isSuperStackIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(superStackIcon)).isDisplayed();
    }
    public void isOtaScreenTitleTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(otaTitleText)).getText();
        System.out.println("Text : " +text);
    }
    public void isSubtitleDisplayed() {
        String subtitle = wait.until(ExpectedConditions.visibilityOfElementLocated(otaSubtitleText)).getText();
        System.out.println("Text : " +subtitle);
    }
    public boolean isReleaseNotesButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(releaseNotesBtn)).isDisplayed();
    }
    public boolean isTransferOwnershipCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(transferOwnershipCard)).isDisplayed();
    }
    public boolean isTransferOwnershipIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(transferOwnershipIcon)).isDisplayed();
    }
    public void tapOnTransferOwnershipCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(transferOwnershipCard)).click();
    }
    public boolean isFollowAtSimpleCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(followAtSimpleCard)).isDisplayed();
    }
    public void tapFollowAtSimpleCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(followAtSimpleCard)).click();
    }
    public boolean isInstagramIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(followAtSimpleCardIcon)).isDisplayed();
    }
    public void switchBackToSimpleConnect() {

        driver.activateApp("com.sepl.ios");
    }
    public boolean scrollCards() {

        try {

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

            Sequence swipe = new Sequence(finger, 1);

            swipe.addAction(finger.createPointerMove(Duration.ZERO,
                    PointerInput.Origin.viewport(), 200, 600));

            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

            swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
                    PointerInput.Origin.viewport(), 200, 250));

            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(swipe));

            System.out.println("Cards list scrolled successfully");

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
    public void tapLogoutCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutCard)).click();
    }
    public void isLogoutConfirmationTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(logoutConfirmationText)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isYesButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutYesBtn)).isDisplayed();
    }
    public boolean isCancelButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutCancelBtn)).isDisplayed();
    }
    public void tapLogoutCancelBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutCancelBtn)).click();
    }
    public void tapLogoutYesBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutYesBtn)).click();
    }
    public boolean isLoginScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginScreen)).isDisplayed();
    }







}
