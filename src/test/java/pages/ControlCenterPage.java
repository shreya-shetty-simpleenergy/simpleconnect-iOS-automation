package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class ControlCenterPage {
    IOSDriver driver;
    WebDriverWait wait;

    public ControlCenterPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By controlsText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"home_screen\"`][3]");
    By notificationIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"home_screen\"`]");
    By bottomSheetHandle = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"home_screen\"`][2]");
    By notificationsBackButton = AppiumBy.accessibilityId("BackButton");
    By muteSoundsButton = AppiumBy.accessibilityId("home_control_center_mute_sounds_button");
    By muteSoundsToast = AppiumBy.accessibilityId("Mute Sounds Updated");
    By incognitoButton = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"home_screen\"`][4]");
    By incognitoToastMessage = AppiumBy.accessibilityId("Incognito mode Updated");
    By dndButton = AppiumBy.iOSNsPredicateString("name == \"home_screen\" AND label == \"DndUnFilled\"");
    By dndToastMessage = AppiumBy.accessibilityId("DND Updated");
    By welcomeLightsBtn = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"home_screen\" and @label=\"Welcome\n" +
            "Lights\"]");
    By welcomeLightsIcon = AppiumBy.iOSNsPredicateString("name == \"home_screen\" AND label == \"WelcomeLights\"");
    By welcomeLightToast = AppiumBy.accessibilityId("Welcome Lights Updated");
    By exitLightsBtn = AppiumBy.accessibilityId("home_control_center_exit_lights_button");
    By exitLightsIcon = AppiumBy.iOSNsPredicateString("name == \"home_screen\" AND label == \"LightAssist\"");
    By exitLightsToast = AppiumBy.accessibilityId("Exit Lights Updated");
    By welcomeLightsIconBSheet = AppiumBy.iOSNsPredicateString("name == \"home_welcome_lights_sheet\" AND label == \"WelcomeLights\"");
    By welcomeLightsTitleBSheet = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"home_welcome_lights_sheet\" and @label=\"Welcome Lights\"]");
    By welcomeLightsSubtitle = AppiumBy.iOSNsPredicateString("name == \"home_welcome_lights_sheet\" AND label == \"Friendly flash of lights to welcome you aboard.\"");
    By enableLightsText = AppiumBy.iOSNsPredicateString("name == \"home_welcome_lights_sheet\" AND label == \"Enable Lights Flash\"");
    By enableWelcomeLightsToggle = AppiumBy.xpath("(//XCUIElementTypeSwitch[@value=\"0\"])[2]");
    By disableWelcomeLightsToggle = AppiumBy.xpath("(//XCUIElementTypeSwitch[@value=\"1\"])[2]");
    By welcomeLightsBSheetClose = AppiumBy.iOSNsPredicateString("name == \"home_welcome_lights_sheet\" AND label == \"CloseX\"");
    By welcomeLightsInfoText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"home_welcome_lights_sheet\"`][4]");
    By welcomeLightsInfoIcon = AppiumBy.iOSNsPredicateString("name == \"home_welcome_lights_sheet\" AND label == \"InfoIcon\"");
    By geofenceText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"home_screen\"`][14]");
    By locUnavailableToast = AppiumBy.accessibilityId("Vehicle location not available. Please try again later.");
    By geofenceIncogToastMessage = AppiumBy.accessibilityId("Incognito mode is enabled. Please disable it to set geo-fence.");
    By geofenceActiveText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"home_screen\"`][13]");
    By geofenceDescText = AppiumBy.iOSNsPredicateString("name == \"home_screen\" AND label == \"Get alerts when a zone is crossed\"");
    By superShareText = AppiumBy.iOSNsPredicateString("name == \"splash_screen\" AND label == \"Super Share\"");
    By superShareDescText = AppiumBy.iOSNsPredicateString("name == \"home_screen\" AND label == \"Real-time location tracking\"");
    By superShareCheckBox = AppiumBy.xpath("(//XCUIElementTypeButton[@name=\"super_share_screen\"])[1]");
    By shareButton = AppiumBy.iOSNsPredicateString("name == \"super_share_screen\" AND label == \"Share\"");
    By superSharingCloseBtn = AppiumBy.accessibilityId("header.closeButton");
    By superShareActiveText = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"splash_screen\"])[17]");
    By superShareIncogToastMessage = AppiumBy.iOSNsPredicateString("name == \"splash_screen\" AND label == \"Incognito mode is enabled!\"");
    By needsAttentionText = AppiumBy.iOSNsPredicateString("name == \"home_screen\" AND label == \"Needs Attention\"");
    By firstNotification = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"home_screen\"`][5]");
    By vehicleNotActiveToast = AppiumBy.accessibilityId("Vehicle is not active to update control settings");
    By exitLightsLabel = AppiumBy.iOSNsPredicateString("name == \"exit_lights_screen\" AND label == \"Exit Lights\"");
    By exitLightsDescText = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"exit_lights_screen\" and @label=\"Set how long the headlight stays on\n" +
            "once the scooter is off.\"]");
    By headlightOnText = AppiumBy.iOSNsPredicateString("name == \"exit_lights_screen\" AND label == \"Keep Headlight On\"");
    By headLightToggleOn = AppiumBy.xpath("(//XCUIElementTypeSwitch[@value=\"0\"])[4]");
    By headLightToggleOff = AppiumBy.xpath("(//XCUIElementTypeSwitch[@value=\"1\"])[2]");
    By controlsArrow = AppiumBy.iOSNsPredicateString("name == \"home_screen\" AND label == \"BackArrowWhite\"");
    By exitLightsInfoText = AppiumBy.iOSNsPredicateString("name == \"exit_lights_screen\" AND label == \"You can also adjust this from your scooter's control center\"");
    By exitLightsInfoIcon = AppiumBy.iOSNsPredicateString("name == \"exit_lights_screen\" AND label == \"InfoIconBold\"");
    By exitLightsBackButton = AppiumBy.accessibilityId("BackButton");
    By saveButton = AppiumBy.accessibilityId("exit_lights_save_button");
    By timePeriodSlider = AppiumBy.accessibilityId("exit_lights_time_value_label");
    By exitLightsVideo = AppiumBy.accessibilityId("ExitLightsVideoOverlay");






    public boolean isControlsTextDisplayedInTheBottomSheet() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(controlsText)).isDisplayed();
    }
    public boolean isNavigationIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notificationIcon)).isDisplayed();
    }
    public void tapOnNavigationIcon() {
        driver.findElement(notificationIcon).click();
    }
    public void dragControlCenterBottomSheetUp() {
        WebElement sheet = wait.until(
                ExpectedConditions.visibilityOfElementLocated(bottomSheetHandle)
        );

        Point point = sheet.getLocation();

        int startX = point.getX() + sheet.getSize().getWidth() / 2;
        int startY = point.getY() + 20;   // Drag from near the top of the sheet
        int endY = startY - 250;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600),
                PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));

    }
    public void backButtonTap() {
        driver.findElement(notificationsBackButton).click();
    }
    public boolean isMuteSoundsOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(muteSoundsButton)).isDisplayed();
    }
    public void tapOnMuteSounds() {
        driver.findElement(muteSoundsButton).click();
    }
    public void isMuteSoundsToastMessageDisplayed() {
        String toastMessage =  wait.until(ExpectedConditions.visibilityOfElementLocated(muteSoundsToast)).getText();
        System.out.println("Text: " + toastMessage);
    }
    public boolean isIncognitoOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoButton)).isDisplayed();
    }
    public void tapIncognitoOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoButton)).click();
    }
    public void isIncognitoToastMessageDisplayed() {
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoToastMessage)).getText();
        System.out.println("Text:" +toastMessage);
    }
    public boolean isDnDOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dndButton)).isDisplayed();
    }
    public void tapDnDOption() {
        driver.findElement(dndButton).click();
    }
    public void isDnDToastMessageDisplayed() {
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(dndToastMessage)).getText();
        System.out.println("Text:" +toastMessage);
    }
    public boolean isWelcomeLightsOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightsBtn)).isDisplayed();
    }
    public void isWelcomeLightsLabelDisplayed() {
        String welcomeLightsLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightsBtn)).getText();
        System.out.println("Label: " +welcomeLightsLabel);
    }
    public boolean isWelcomeLightsIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightsIcon)).isDisplayed();
    }
    public void tapWelcomeLightsBtn() {
        driver.findElement(welcomeLightsBtn).click();
    }
    public void isWelcomeLightsToastMessageDisplayed() {
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightToast)).getText();
        System.out.println("Text:" +toastMessage);
    }
    public boolean isExitLightsOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsBtn)).isDisplayed();
    }
    public void isExitLightsLabelDisplayed() {
        String exitLightsLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsBtn)).getText();
        System.out.println("Label: " +exitLightsLabel);
    }
    public boolean isExitLightsIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsIcon)).isDisplayed();
    }
    public void tapExitLightsBtn() {
        driver.findElement(exitLightsBtn).click();
    }
    public void isExitLightsToastMessageDisplayed() {
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsToast)).getText();
        System.out.println("Text:" +toastMessage);
    }
    public void longPressWelcomeLightsCard() {

        WebElement card = wait.until(
                ExpectedConditions.visibilityOfElementLocated(welcomeLightsBtn));

        longPress(card);
    }

    private void longPress(WebElement element) {

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence sequence = new Sequence(finger, 1);

        sequence.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.fromElement(element),
                0,
                0));

        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        sequence.addAction(new Pause(finger, Duration.ofSeconds(2)));
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(sequence));
    }
    public boolean isWelcomeLightsIconDisplayedInBottomSheet() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightsIconBSheet)).isDisplayed();
    }
    public void isWelcomeLightsTitleDisplayedInBottomSheet() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightsTitleBSheet)).getText();
        System.out.println("Title: " +title);
    }
    public void isWelcomeLightsSubtitleDisplayedInBottomSheet() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightsSubtitle)).getText();
        System.out.println("Title: " +title);
    }
    public void isEnabledTextDisplayed() {
        String enableText = wait.until(ExpectedConditions.visibilityOfElementLocated(enableLightsText)).getText();
        System.out.println("Title: " +enableText);
    }
    public void enableWelcomeLightToggle() {
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(enableWelcomeLightsToggle));

        if (toggle.getAttribute("value").equals("0")) { // OFF
            toggle.click();
        }
    }
    public void disableWelcomeLightToggle() {
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(disableWelcomeLightsToggle));

        if (toggle.getAttribute("value").equals("1")) { // OFF
            toggle.click();
        }
    }
    public void tapWelcomeLightsBottomSheetClose() {
        driver.findElement(welcomeLightsBSheetClose).click();
    }
    public void isInfoTextDisplayed() {
        String infoText = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightsInfoText)).getText();
        System.out.println("Text: " +infoText);
    }
    public boolean isInfoIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeLightsInfoIcon)).isDisplayed();
    }
    public boolean isGeofenceCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceText)).isDisplayed();
    }
    public void tapGeofenceCard() {
        driver.findElement(geofenceText).click();
    }
    public void isLocUnavailableToastMessageDisplayed() {
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(locUnavailableToast)).getText();
        System.out.println("Text:" +toastMessage);
    }
    public void isIncognitoEnabledToastMessageDisplayed() {
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceIncogToastMessage)).getText();
        System.out.println("Text:" +toastMessage);
    }
    public boolean isGeofenceActiveTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceActiveText)).isDisplayed();
    }
    public void isGeofenceDescriptionTextDisplayed() {
        String descText = wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceDescText)).getText();
        System.out.println("Text: " +descText);
    }
    public boolean isSuperShareCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(superShareText)).isDisplayed();
    }
    public void isSuperShareDescDisplayed() {
        String descText = wait.until(ExpectedConditions.visibilityOfElementLocated(superShareDescText)).getText();
        System.out.println("Text: " +descText);
    }
    public void tapOnSuperShareCard() {
        driver.findElement(superShareText).click();
    }

    public void swipeBackFromLeftEdge() {

        Dimension size = driver.manage().window().getSize();

        int startX = 5;                       // Left edge
        int startY = (int) (size.height * 0.85); // Near bottom
        int endX = (int) (size.width * 0.60);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(400),
                PointerInput.Origin.viewport(), endX, startY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
    public void setSuperShare() {
        driver.findElement(superShareCheckBox).click();
        driver.findElement(shareButton).click();
    }
    public void tapSharingScreenClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(superSharingCloseBtn)).click();
    }
    public boolean isSuperShareActive() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(superShareActiveText)).isDisplayed();
    }
    public void isIncognitoToastMessageDisplayedForSuperShare(){
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(superShareIncogToastMessage)).getText();
        System.out.println("Text: " +toastMessage);
    }
    public void isNeedAttentionTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(needsAttentionText)).getText();
        System.out.println("Text : " +text);
    }
    public void tapOnNotifications() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNotification)).click();
    }
    public void isVehicleNotActiveToastDisplayed() {
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleNotActiveToast)).getText();
        System.out.println("Text: " +toastMessage);
    }
    public void dragBottomSheetDown() {

        WebElement sheet = wait.until(
                ExpectedConditions.visibilityOfElementLocated(bottomSheetHandle)
        );

        int startX = sheet.getRect().getX() + sheet.getRect().getWidth() / 2;
        int startY = sheet.getRect().getY() + 20;   // Near the top of the sheet

        int endY = startY + 350;                    // Drag downward

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence drag = new Sequence(finger, 1);

        drag.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                startY));

        drag.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        drag.addAction(finger.createPointerMove(
                Duration.ofMillis(700),
                PointerInput.Origin.viewport(),
                startX,
                endY));

        drag.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(drag));
    }
    public void longPressExitLightsCard() {

        WebElement card = wait.until(
                ExpectedConditions.visibilityOfElementLocated(exitLightsBtn));

        longPress(card);
    }
    public boolean isExitLightsTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsLabel)).isDisplayed();
    }
    public void isExitLightsDescTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsDescText)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isToggleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(headLightToggleOn)).isDisplayed();
    }
    public void enableKeepHeadlight() {
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(headLightToggleOn));

        if (toggle.getAttribute("value").equals("0")) { // OFF
            toggle.click();
        }
    }
    public void disableKeepHeadlight() {
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(headLightToggleOff));

        if (toggle.getAttribute("value").equals("1")) { // OFF
            toggle.click();
        }
    }
//    public boolean isTimePeriodEnabled() {
//        WebElement slider = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(timePeriodSlider));
//
//        return slider.isEnabled();
//    }
    public void tapOnControlsUpArrow() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(controlsArrow)).click();
    }
    public boolean isExitLightsInfoIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsInfoIcon)).isDisplayed();
    }
    public void isExitLightInfoTextDisplayed() {
        String infoText = wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsInfoText)).getText();
        System.out.println("Text: " +infoText);
    }
    public void tapExitLightsBackButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsBackButton)).click();
    }
    public void setExitLightsTimePeriod(int seconds) {

        WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(timePeriodSlider));

        Rectangle rect = slider.getRect();

        int y = rect.y + rect.height + 35; // Adjust if required
        int x;

        switch (seconds) {
            case 5:
                x = rect.x + (int) (rect.width * 0.15);
                break;

            case 10:
                x = rect.x + (int) (rect.width * 0.50);
                break;

            case 15:
                x = rect.x + (int) (rect.width * 0.85);
                break;

            default:
                throw new IllegalArgumentException("Supported values are 5, 10 or 15 seconds.");
        }

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                x,
                y));

        tap.addAction(finger.createPointerDown(
                PointerInput.MouseButton.RIGHT.asArg()));

        tap.addAction(finger.createPointerUp(
                PointerInput.MouseButton.RIGHT.asArg()));

        driver.perform(List.of(tap));
    }
    public void tapSaveButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(saveButton)).click();
    }
    public boolean isExitLightsVideoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(exitLightsVideo)).isDisplayed();
    }
}

