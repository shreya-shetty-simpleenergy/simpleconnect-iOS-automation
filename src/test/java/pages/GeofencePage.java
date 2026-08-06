package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class GeofencePage {
    IOSDriver driver;
    WebDriverWait wait;

    public GeofencePage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    By bottomSheetHandle = AppiumBy.accessibilityId("home_control_center_drag_handle");
    By geofenceText = AppiumBy.accessibilityId("Geo-fence");
    By activeText = AppiumBy.accessibilityId("Active");
    By getAlertsText = AppiumBy.accessibilityId("Get alerts when a zone is crossed");
    By geofenceIcon = AppiumBy.accessibilityId("GeoFence");
    By geofenceForwardArrow = AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"forwordArrow\"])[1]");
    By welcomeScreen = AppiumBy.accessibilityId("geofence_screen");
    By incognitoButton = AppiumBy.accessibilityId("home_control_center_incognito_button");
    By incognitoToast = AppiumBy.accessibilityId("Incognito mode is enabled. Please disable it to set geo-fence.");
    By geofenceTitle = AppiumBy.accessibilityId("Geofence");
    By geo_fenceIcon = AppiumBy.accessibilityId("GeoFenceIcon");
    By welcomeScreenDesc = AppiumBy.accessibilityId("Set boundaries for places you choose. Get alerts when you enter or leave.");
    By pickALocationTile = AppiumBy.accessibilityId("Pick a Location");
    By setARadiusTile = AppiumBy.accessibilityId("Set a Radius");
    By saveLocationTile = AppiumBy.accessibilityId("Save Location");
    By tile1Icon = AppiumBy.accessibilityId("LocationPinIconBlack");
    By tile2Icon =  AppiumBy.accessibilityId("GeoFenceIconFilled");
    By tile3Icon = AppiumBy.accessibilityId("TickIconWithShapeFilled");
    By subText1 = AppiumBy.accessibilityId("Tap “Add Location” to search or drop a pin on the map.");
    By subText2 = AppiumBy.accessibilityId("Use the slider to define the size of your boundary.");
    By subText3 = AppiumBy.accessibilityId("Enter a name (e.g., Office or Home) and select Save.");
    By setGeofenceBtn = AppiumBy.accessibilityId("Set Geofence");
    By setYourZoneText = AppiumBy.accessibilityId("geofence_step1_title_label");
    By chooseRadiusText = AppiumBy.accessibilityId("geofence_step1_subtitle_label");
    By step1Text = AppiumBy.accessibilityId("geofence_step1_badge_label");
    By mapView = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"geofence_screen\"]/XCUIElementTypeOther/XCUIElementTypeOther");
    By vehicleIcon = AppiumBy.accessibilityId("//XCUIElementTypeOther[@name=\"Map\"]/XCUIElementTypeButton[2]");
    By areaSelectionInfoIcon = AppiumBy.accessibilityId("geofence_top_bar_info_button");
    By areaSelectionBackIcon = AppiumBy.accessibilityId("geofence_top_bar_back_button");
    By vehicleName = AppiumBy.accessibilityId("geofence_top_bar_vehicle_label");
    By vehicleLoc = AppiumBy.accessibilityId("geofence_top_bar_address_label");
    By radiusSlider = AppiumBy.accessibilityId("5 km");
    By nextBtn = AppiumBy.accessibilityId("geofence_step1_next_button");
    By geofenceDetailsText = AppiumBy.accessibilityId("geofence_step2_title_label");
    By step2Text = AppiumBy.accessibilityId("geofence_step2_badge_label");
    By placeHolderText = AppiumBy.accessibilityId("Enter Geofence title*");
    By saveButton = AppiumBy.accessibilityId("geofence_save_button");
    By geofenceTitleTextField = AppiumBy.className("XCUIElementTypeTextField");
    By keyBReturnBtn = AppiumBy.accessibilityId("Return");
    By keyboard = AppiumBy.accessibilityId("UIKeyboardLayoutStar Preview");
    By disableButton = AppiumBy.accessibilityId("Disable");
    By radiusActiveText = AppiumBy.accessibilityId("5 km Active");
    By activeGeofenceIcon = AppiumBy.accessibilityId("GeoFence");
    By geoFenceTitle = AppiumBy.accessibilityId("GEOFENCE");
    By editIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"EditButton\"`]");
    By removeText = AppiumBy.accessibilityId("Remove");
    By modifyText = AppiumBy.accessibilityId("Modify");
    By removeIcon =  AppiumBy.accessibilityId("DeleteIcon");
    By modifyIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"EditButton\"`]");
    By editBottomSheetTitle = AppiumBy.accessibilityId("Geofence");
    By editBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By removeGeofenceBottomSheet = AppiumBy.iOSClassChain("**/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther");
    By removeBottomSheetIcon = AppiumBy.accessibilityId("GeoFenceIcon");
    By removeGeofenceTitle = AppiumBy.accessibilityId("Remove Geofence");
    By removeBSDesc = AppiumBy.accessibilityId("This will remove the location-based restrictions for your vehicle.");
    By removeBtn = AppiumBy.accessibilityId("Remove");
    By removeBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By disableBottomSheet = AppiumBy.iOSClassChain("**/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther");
    By confirmationBottomSheetIcon = AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"GeoFence\"])[2]");
    By confirmationBSText = AppiumBy.accessibilityId("Are you sure you want to disable geo-fence?");
    By confirmationBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By confirmationBSDisableBtn = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"Disable\"`]");
    By geofenceStateTab = AppiumBy.accessibilityId("geofence_state_button");
    By enableBtn = AppiumBy.accessibilityId("Enable");
    By enableConfirmationText = AppiumBy.accessibilityId("Are you sure you want to enable geo-fence?");
    By enableBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By enableButtonBS = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"Enable\"`]");
//  By setFenceDetails = AppiumBy.xpath("//XCUIElementTypeScrollView/XCUIElementTypeOther");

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
    public boolean isGeofenceTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceText)).isDisplayed();
    }
    public boolean isActiveTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeText)).isDisplayed();
    }
//    public void isActiveTextNotDisplayed() {
//        wait.until(ExpectedConditions.visibilityOfElementLocated(activeText)).
//    }
    public void isGetAlertsTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(getAlertsText)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isGeofenceIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceIcon)).isDisplayed();
    }
    public boolean isNavigationIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceForwardArrow)).isDisplayed();
    }
    public void tapNavigationIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceForwardArrow)).click();
    }
    public void tapGeofenceCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceText)).click();
    }
    public boolean isWelcomeScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeScreen)).isDisplayed();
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
    public void tapIncognitoOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoButton)).click();
    }
    public void isIncognitoToastDisplayed() {
        String toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(incognitoToast)).getText();
        System.out.println("Toast Message: " +toastMessage);
    }
    public boolean isGeofenceTitleDisplayedInWelcomeScreen() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceTitle)).isDisplayed();
    }
    public boolean isGeofenceIconDisplayedInWS() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(geo_fenceIcon)).isDisplayed();
    }
    public void isWelcomeScreenDescTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeScreenDesc)).getText();
        System.out.println("Text:" +text);
    }
    public void areAll3TilesAreDisplayed() {
        String tile1 = wait.until(ExpectedConditions.visibilityOfElementLocated(pickALocationTile)).getText();
        String tile2 = wait.until(ExpectedConditions.visibilityOfElementLocated(setARadiusTile)).getText();
        String tile3 = wait.until(ExpectedConditions.visibilityOfElementLocated(saveLocationTile)).getText();

        System.out.println("Tile1: "+tile1);
        System.out.println("Tile2: "+tile2);
        System.out.println("Tile3: "+tile3);
    }
    public void areAll3IconsAreDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(tile1Icon)).isDisplayed();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tile2Icon)).isDisplayed();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tile3Icon)).isDisplayed();
    }
    public void areAll3SubtextsAreDisplayed() {
        String subtext1 = wait.until(ExpectedConditions.visibilityOfElementLocated(subText1)).getText();
        String subtext2 = wait.until(ExpectedConditions.visibilityOfElementLocated(subText2)).getText();
        String subtext3 = wait.until(ExpectedConditions.visibilityOfElementLocated(subText3)).getText();

        System.out.println("Tile1: "+subtext1);
        System.out.println("Tile2: "+subtext2);
        System.out.println("Tile3: "+subtext3);
    }
    public boolean isSetGeofenceButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(setGeofenceBtn)).isDisplayed();
    }
    public void tapOnSetGeofenceBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(setGeofenceBtn)).click();
    }
    public void isSetYourZoneTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(setYourZoneText)).getText();
        System.out.println("Text:" +text);
    }
    public boolean isChooseRadiusTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chooseRadiusText)).isDisplayed();
    }
    public void isStep1IndicatorTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(step1Text)).getText();
        System.out.println("Text: "+text);
    }
    public boolean isMapViewDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mapView)).isDisplayed();
    }
    public boolean isVehicleIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleIcon)).isDisplayed();
    }
    public boolean isAreaSelectionInfoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(areaSelectionInfoIcon)).isDisplayed();
    }
    public boolean isBackIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(areaSelectionBackIcon)).isDisplayed();
    }
    public void tapBackIconInAreaSelectionScreen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(areaSelectionBackIcon)).click();
    }
    public void isVehicleNameDisplayed() {
       String scooterName = wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleName)).getText();
        System.out.println("Vehicle Name: " +scooterName);
    }
    public void isVehicleLocationDisplayed() {
        String vehicleLocation = wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleLoc)).getText();
        System.out.println("Location: " +vehicleLocation);
    }
    public void dragRadiusSliderToMax() {

        WebElement value = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        radiusSlider));

        Rectangle rect = value.getRect();

        // Move to the triangle/thumb below the label
        int startX = rect.x + rect.width / 2;
        int startY = rect.y + 45;

        // Right end of the visible slider
        int endX = 340;
        int endY = startY;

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
                Duration.ofMillis(1000),
                PointerInput.Origin.viewport(),
                endX,
                endY));

        drag.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(drag));
    }
    public boolean isNextButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nextBtn)).isDisplayed();
    }
    public void tapNextButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nextBtn)).click();
    }
    public void isTitleDisplayedInAddDetailsScreen() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceDetailsText)).getText();
        System.out.println("Title: " +title);
    }
    public void isStep2IndicatorDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(step2Text)).getText();
        System.out.println("Text: "+text);
    }
    public String getGeofenceTitlePlaceholder() {

        WebElement textField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(placeHolderText));

        return textField.getAttribute("value");
    }
    public void tapOnSaveButton() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }
    public void tapTextField() {
        WebElement textField = wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceTitleTextField));

        textField.click();
    }
    public void enterGeofenceTitle(String title) {
        WebElement textField = wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceTitleTextField));

        textField.clear();
        textField.sendKeys("Home");
    }
    public void editGeofenceTitle(String newTitle) {
        WebElement textField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(geofenceTitleTextField));

        textField.clear();
        textField.sendKeys(newTitle);
    }
    public void tapOnKeyBoardReturnButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(keyBReturnBtn)).click();
    }
    public boolean isKeyBoardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(keyboard)).isDisplayed();
    }
    public boolean isActiveGeofenceIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeGeofenceIcon)).isDisplayed();
    }
    public boolean isActiveRadiusTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(radiusActiveText)).isDisplayed();
    }
    public boolean isDisableButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(disableButton)).isDisplayed();
    }
    public void isGeofenceTitleDisplayedInActiveScreen() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(geoFenceTitle)).getText();
        System.out.println("Title : " +title);
    }
    public boolean isEditIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editIcon)).isDisplayed();
    }
    public void tapOnEditIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(editIcon)).click();
    }
    public boolean isRemoveOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeText)).isDisplayed();
    }
    public boolean isModifyOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modifyText)).isDisplayed();
    }
    public boolean isRemoveIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeIcon)).isDisplayed();
    }
    public boolean isModifyIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modifyIcon)).isDisplayed();
    }
    public boolean isBottomSheetTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editBottomSheetTitle)).isDisplayed();
    }
    public boolean isCloseIconDisplayedInTheBottomSheet() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editBottomSheetClose)).isDisplayed();
    }
    public void tapBottomSheetClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(editBottomSheetClose)).click();
    }
    public void tapModifyOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(modifyIcon)).click();
    }
    public String getGeofenceTitle() {
        WebElement textField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(geofenceTitleTextField));

        String title = textField.getAttribute("value");

        if (title == null || title.isEmpty()) {
            title = textField.getText();
        }
        return title;
    }
    public void tapRemoveOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeIcon)).click();
    }
    public boolean isRemoveGeofenceBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeGeofenceBottomSheet)).isDisplayed();
    }
    public boolean isGeofenceIconDisplayedInRemoveBottomSheet() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeBottomSheetIcon)).isDisplayed();
    }
    public void isRemoveGeofenceTitleDisplayed() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(removeGeofenceTitle)).getText();
        System.out.println("Title : " +title);
    }
    public void isRemoveBottomSheetDescDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(removeBSDesc)).getText();
        System.out.println("Description : " +text);
    }
    public boolean isRemoveButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeBtn)).isDisplayed();
    }
    public void tapRemoveButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeBtn)).click();
    }
    public boolean isRemoveBottomSheetCloseDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(removeBottomSheetClose)).isDisplayed();
    }
    public void tapRemoveBottomSheetClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeBottomSheetClose)).click();
    }
    public void tapDisableButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(disableButton)).click();
    }
    public boolean isDisableBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(disableBottomSheet)).isDisplayed();
    }
    public boolean isConfirmationBSIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationBottomSheetIcon)).isDisplayed();
    }
    public void isConfirmationTextDisplayed() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationBSText)).getText();
        System.out.println("Text : " +text);
    }
    public boolean isConfirmationBottomSheetClose() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationBottomSheetClose)).isDisplayed();
    }
    public void tapConfirmationBottomSheetClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationBottomSheetClose)).click();
    }
    public boolean isDisabledButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationBSDisableBtn)).isDisplayed();
    }
    public void tapConfirmButtonSheetDisableBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationBSDisableBtn)).click();
    }
    public boolean isActiveTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(geofenceStateTab)).isDisplayed();
    }
    public boolean isEnableButtonDisplayedInActiveTab() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(enableBtn)).isDisplayed();
    }
    public void tapEnableButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(enableBtn)).click();
    }
    public boolean isGeofenceIconDisplayedInEnabledBS() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationBottomSheetIcon)).isDisplayed();
    }
    public void isEnableConfirmationTextDisplayed() {
        String enableText =  wait.until(ExpectedConditions.visibilityOfElementLocated(enableConfirmationText)).getText();
        System.out.println("Text : " +enableText);
    }
    public boolean isCloseIconDisplayedInEnableBottomSheet() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(enableBottomSheetClose)).isDisplayed();
    }
    public void tapEnableBottomSheetClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(enableBottomSheetClose)).click();
    }
    public boolean isEnableBtnDisplayedInEnableBS() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(enableButtonBS)).isDisplayed();
    }
    public void tapEnableButtonInBottomSheet() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(enableButtonBS)).click();
    }
//    public void isSetGeofenceDetailsTabDisplayed() {
//        String data = wait.until(ExpectedConditions.visibilityOfElementLocated(setFenceDetails)).getText();
//        System.out.println("Fence Details : " +data);
//    }
//    public boolean isSetGeofenceDetailsTabDisplayed() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(setFenceDetails)).isDisplayed();
//    }



}