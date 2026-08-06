package pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.*;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class SuperSharePage {

    IOSDriver driver;
    WebDriverWait wait;

    public SuperSharePage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    By bottomSheetHandle = AppiumBy.accessibilityId("home_control_center_drag_handle");
    By superShareCard = AppiumBy.accessibilityId("home_control_center_super_share_button");
    By subtitleText = AppiumBy.accessibilityId("Real-time location tracking");
    By superShareIcon = AppiumBy.accessibilityId("SuperShareIcon");
    By navigationIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"forwordArrow\"`][2]");
    By activeText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Active\"`][2]");
    By agreeCheckbox = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"super_share_screen\"`]/XCUIElementTypeButton[1]");
    By shareButton = AppiumBy.accessibilityId("super_share_share_button");
    By closeButtonInShare = AppiumBy.accessibilityId("header.closeButton");
    By incognitoButton = AppiumBy.accessibilityId("home_control_center_incognito_button");
    By superShareIncogToastMessage = AppiumBy.iOSNsPredicateString("name == \"splash_screen\" AND label == \"Incognito mode is enabled!\"");
    By mapScreen = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"Map\"`]");
    By scooterIcon = AppiumBy.accessibilityId("Vehicle Location");
    By vehicleName = AppiumBy.accessibilityId("super_share_vehicle_name_label");
    By vehicleLocation = AppiumBy.accessibilityId("super_share_location_label");
    By superShareTitleInBottomSheet = AppiumBy.accessibilityId("Super Share");
    By superShareIconInBS = AppiumBy.accessibilityId("SuperShareIcon");
    By bottomSheetDesc = AppiumBy.accessibilityId("Share your live location, speed, available range and battery stats.");
    By selectDurationField = AppiumBy.accessibilityId("super_share_duration_button");
    By defaultDuration = AppiumBy.accessibilityId("30 minutes");
    By dropDownIcon = AppiumBy.accessibilityId("BackArrowWhite");
    By selectDurationBottomSheet = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Select Duration\"])[2]");
    By superShareDurationOption1 = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"30 minutes\"])[2]");
    By superShareDurationOption2 = AppiumBy.accessibilityId("super_share_duration_option_60");
    By superShareDurationOption3 = AppiumBy.accessibilityId("super_share_duration_option_120");
    By selectDurationBottomSheetClose = AppiumBy.accessibilityId("super_share_duration_sheet_close_button");
    By selectDurationTickMark = AppiumBy.accessibilityId("TickMarkMango");
    By termsAndConditions = AppiumBy.accessibilityId("super_share_terms_button");
    By termsNConditionsRadioButton = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"super_share_screen\"`]/XCUIElementTypeButton[1]");
    By whatsAppShare = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"activityImageView\"`][4]");
    By selectContact = AppiumBy.accessibilityId("ForwardPicker_RecentChats_Cell_0");
    By sendButton = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"\u200ESend\"`]");
    By stopSharingButton = AppiumBy.accessibilityId("super_share_stop_sharing_button");
    By stopSharingBottomSheet = AppiumBy.iOSClassChain("**/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther");
    By confirmationText = AppiumBy.accessibilityId("Are you sure you want to stop Super Share?");
    By cancelButton = AppiumBy.accessibilityId("super_share_stop_sheet_cancel_button");
    By stopSharingBottomSheetClose = AppiumBy.accessibilityId("super_share_stop_sheet_close_button");
    By shareIcon = AppiumBy.accessibilityId("super_share_active_share_button");
    By shareScreen = AppiumBy.accessibilityId("activityCollectionView");
    By chromeIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"activityImageView\"`][4]");
    By openInChromeOption = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Open in Chrome\"`]");
    By userName = AppiumBy.className("XCUIElementTypeTextField");
    By password = AppiumBy.className("XCUIElementTypeSecureTextField");
    By signIn = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Sign In\"`]");
    By vehicleLocationWebView = AppiumBy.accessibilityId("Yelahanka, Bengaluru");
    By vehIconInWebView = AppiumBy.iOSClassChain("**/XCUIElementTypeWindow[`name == \"0\"`]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeWebView/XCUIElementTypeWebView/XCUIElementTypeWebView/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeImage[1]");
    By superShareTextInWebPage = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"SUPER SHARE\"`]");
    By liveUntilText = AppiumBy.accessibilityId("Live until");
    By liveUntilLocation = AppiumBy.accessibilityId("Live Location");


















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
    public void isSuperShareCardDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(superShareCard)).isDisplayed();

    }
    public void tapSuperShareCard(){
        driver.findElement(superShareCard).click();
    }
    public void isSubtitleDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(subtitleText)).isDisplayed();
    }
    public void isSuperShareIconDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(superShareIcon)).isDisplayed();
    }
    public boolean isNavigationIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navigationIcon)).isDisplayed();
    }
    public void tapNavigationIcon(){
        driver.findElement(navigationIcon).click();
    }
    public boolean isActiveTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeText)).isDisplayed();
    }
    public void tapIAgreeCheckbox(){
        driver.findElement(agreeCheckbox).click();
    }
    public void tapShareButton(){
        driver.findElement(shareButton).click();
    }
    public void tapCloseInShare(){wait.until(ExpectedConditions.visibilityOfElementLocated(closeButtonInShare)).click();
    }

    public void tapIncognitoOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoButton)).click();
    }
    public void isIncognitoToastMessageDisplayedForSuperShare(){
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(superShareIncogToastMessage)).getText();
        System.out.println("Text: " +toastMessage);
    }
    public boolean isMapViewDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mapScreen)).isDisplayed();
    }
    public boolean isVehicleIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterIcon)).isDisplayed();
    }
    public void isVehicleNameDisplayed() {
        String scooterName = wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleName)).getText();
        System.out.println("Vehicle Name : " +scooterName);
    }
    public void isVehicleLocationDisplayed() {
        String scooterLoc = wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleLocation)).getText();
        System.out.println("Vehicle Location : " +scooterLoc);
    }
    public boolean isSuperShareTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(superShareTitleInBottomSheet)).isDisplayed();
    }
    public boolean isSuperShareIconDisplayedInBS() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(superShareIconInBS)).isDisplayed();
    }
    public void isDescTextDisplayedInBottomSheet() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(bottomSheetDesc)).getText();
        System.out.println("Description : " +text);
    }
    public boolean isDurationFieldDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(selectDurationField)).isDisplayed();
    }
    public String getSelectedDuration() {

        WebElement duration = wait.until(
                ExpectedConditions.visibilityOfElementLocated(defaultDuration));

        return duration.getAttribute("value");
    }
    public boolean isDropDownIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownIcon)).isDisplayed();
    }
    public void tapDropDownIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownIcon)).click();
    }
    public void tapSelectDuration() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectDurationField)).click();
    }
    public boolean isSelectDurationBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(selectDurationBottomSheet)).isDisplayed();
    }
    public boolean isDurationInMinutesDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(superShareDurationOption1)).isDisplayed();
    }
    public boolean isDurationInHoursDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(superShareDurationOption2)).isDisplayed();
    }
    public boolean isSelectDurationBottomSheetCloseDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(selectDurationBottomSheetClose)).isDisplayed();
    }
    public void tapSelectDurationBottomSheetClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectDurationBottomSheetClose)).click();
    }
    public boolean isTermsAndConditionsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(termsAndConditions)).isDisplayed();
    }
    public void tapTermsAndConditions() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(termsAndConditions)).click();
    }
    public boolean isShareButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shareButton)).isDisplayed();
    }
    public void tapOnShareButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(shareButton)).click();
    }
    public void tapOnTnCRadioButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(termsNConditionsRadioButton)).click();
    }
    public void areAll3OptionsDisplayed() {
       String option1 = wait.until(ExpectedConditions.visibilityOfElementLocated(superShareDurationOption1)).getText();
       String option2 = wait.until(ExpectedConditions.visibilityOfElementLocated(superShareDurationOption2)).getText();
       String option3 = wait.until(ExpectedConditions.visibilityOfElementLocated(superShareDurationOption3)).getText();

        System.out.println("Option1 : " +option1);
        System.out.println("Option2 : " +option2);
        System.out.println("Option3 : " +option3);
    }
    public String getByDefaultSelectedDuration() {

        WebElement duration = wait.until(
                ExpectedConditions.visibilityOfElementLocated(superShareDurationOption1));

        return duration.getAttribute("value");
    }
    public void selectOption2InSelectDuration() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(superShareDurationOption2)).click();
    }
    public boolean isTickMarkDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(selectDurationTickMark)).isDisplayed();
    }
    public void tapWhatsAppOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(whatsAppShare)).click();
    }
    public void tapOnSharedContact() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectContact)).click();
    }
    public void tapSendButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(sendButton)).click();
    }
    public boolean isStopSharingButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(stopSharingButton)).isDisplayed();
    }
    public void tapStopSharingButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(stopSharingButton)).click();
    }
    public boolean isStopSharingBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(stopSharingBottomSheet)).isDisplayed();
    }
    public void isConfirmationTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationText)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isCancelButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cancelButton)).isDisplayed();
    }
    public void tapCancelButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cancelButton)).click();
    }
    public boolean isCloseIconDisplayedInStopSharingBS() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(stopSharingBottomSheetClose)).isDisplayed();
    }
    public void tapStopSharingBottomSheetClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(stopSharingBottomSheetClose)).click();
    }
    public void tapShareIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(shareIcon)).click();
    }
    public boolean isShareScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shareScreen)).isDisplayed();
    }
    public void swipeToChrome() {

        Dimension size = driver.manage().window().getSize();

        int startX = (int) (size.width * 0.85);
        int endX   = (int) (size.width * 0.25);
        int y      = (int) (size.height * 0.42);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500),
                PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
    public void openChrome() {

        for (int i = 0; i < 8; i++) {

            List<WebElement> chrome =
                    driver.findElements(AppiumBy.iOSNsPredicateString("label == 'Chrome'"));

            if (!chrome.isEmpty()) {
                chrome.get(0).click();
                return;
            }

            swipeToChrome();
        }

        throw new NoSuchElementException("Chrome not found");
    }
    public void tapOnOpenInChrome() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(openInChromeOption)).click();
    }
    public void switchBackToSimpleConnect() {

        driver.activateApp("com.sepl.ios");
    }
    public void enterInputsIntoUserNameAndPwdInBrowserView() {
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(userName));
        WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated(password));

        username.sendKeys("admin");
        pwd.sendKeys("simple123");
    }
    public void tapSignInWebView() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(signIn)).click();
    }
    public boolean isVehLocationDisplayedInWebView() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleLocationWebView)).isDisplayed();
    }
    public boolean isVehIconDisplayedInWebView() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehIconInWebView)).isDisplayed();
    }
    public void navigateToSuperShareWebView() {
        tapShareIcon();
        openChrome();
        tapOnOpenInChrome();
    }
    public boolean isSuperShareTextDisplayedInWebPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(superShareTextInWebPage)).isDisplayed();
    }
    public boolean isLiveUntilTextDisplayedInWebPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(liveUntilText)).isDisplayed();
    }
    public boolean isLiveUntilIconDisplayedInWebPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(liveUntilLocation)).isDisplayed();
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
        tapSuperShareCard();
        tapIAgreeCheckbox();
        tapShareButton();
        tapCloseInShare();
    }
    public void linkSharing() {
        tapOnTnCRadioButton();
        tapShareButton();
        tapWhatsAppOption();
        tapOnSharedContact();
        tapSendButton();
    }




}