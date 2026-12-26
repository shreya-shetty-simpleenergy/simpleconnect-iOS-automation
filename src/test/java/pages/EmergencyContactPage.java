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


public class EmergencyContactPage {


    IOSDriver driver;
    WebDriverWait wait;


    public EmergencyContactPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    // ==================== Navigation: Home -> My Garage -> Live Location / Emergency ====================


    By homeSettingsOrGarageButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'home_my_garage_button' OR name CONTAINS[c] 'garage' " +
                    "OR label CONTAINS[c] 'garage' OR name CONTAINS[c] 'settings' OR label CONTAINS[c] 'settings')"
    );


    By myGarageMenuOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'My Garage' OR name CONTAINS[c] 'My Garage')"
    );


    By myGarageHeader = AppiumBy.iOSNsPredicateString(
            "name == 'garage_toolbar_title_label' OR (type == 'XCUIElementTypeStaticText' AND label == 'MY GARAGE')"
    );


    // TC_Emergency_001, 002, 003 - Live Location / Emergency card in My Garage
    By liveLocationGarageText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'Live Location' OR label CONTAINS[c] 'Emergency')"
    );


    By forwardArrows = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name == 'forwordArrow' OR name CONTAINS[c] 'arrow' OR name CONTAINS[c] 'chevron')"
    );


    By garageRowIcons = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND rect.x < 90"
    );


    // ==================== Live Location Sharing Main Screen (TC_004 - TC_008, TC_032 - TC_033) ====================


    // TC_Emergency_004 - "LIVE LOCATION SHARING" / "Live Location Sharing" title
    By liveLocationScreenTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'LIVE LOCATION SHARING'"
    );


    // TC_Emergency_005 & 006 - Back navigation button
    By backButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'BackButton' OR label == 'Back' OR label == 'My Garage' " +
                    "OR (type == 'XCUIElementTypeButton' AND rect.x < 70 AND rect.y < 120))"
    );


    // TC_Emergency_007 - Read-only Name and Mobile Number labels/values on main screen
    By mainScreenNameLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Name' AND rect.y < 380"
    );
    By mainScreenMobileLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Mobile Number' AND rect.y < 450"
    );


    // TC_Emergency_008 - "Edit" button at the bottom of Live Location Sharing screen
    By editButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Edit' OR name == 'Edit')"
    );


    // TC_Emergency_032 - Note below Mobile Number field
    By emergencyNoteText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'This contact will be used for sending emergency updates'"
    );


    // TC_Emergency_033 - "Learn how it works" link
    By learnHowItWorksLink = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Learn how it works' OR name CONTAINS[c] 'Learn how it works')"
    );


    // ==================== Edit Contact Bottom Sheet (TC_009 - TC_019, TC_025 - TC_031) ====================


    // TC_Emergency_009 - "Edit Contact" bottom sheet header
    By editContactSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Edit Contact'"
    );


    // TC_Emergency_010 & TC_025..031 - Editable Name & Mobile Number text fields inside Edit Contact bottom sheet
    By bottomSheetTextFields = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeTextField' AND visible == 1"
    );


    // TC_Emergency_011 - Add Contacts icon inside Mobile Number field (right side of field)
    By addContactsIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND rect.y > 450 AND rect.x > 300 " +
                    "AND (name CONTAINS[c] 'contact' OR label CONTAINS[c] 'contact' " +
                    "OR name CONTAINS[c] 'person' OR type == 'XCUIElementTypeImage' OR type == 'XCUIElementTypeButton')"
    );


    // TC_Emergency_015, 016, 028, 029 - "Done" button in Edit Contact bottom sheet
    By doneButton = AppiumBy.iOSNsPredicateString(
            "(type == 'XCUIElementTypeButton' OR type == 'XCUIElementTypeOther' OR type == 'XCUIElementTypeStaticText') " +
                    "AND visible == 1 AND (label == 'Done' OR name == 'Done')"
    );


    // TC_Emergency_019 - Close (X) icon on Edit Contact / Add from your contacts bottom sheet
    By bottomSheetCloseIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND rect.y > 300 AND (name == 'CloseX' OR name == 'CloseXBlack' " +
                    "OR name CONTAINS[c] 'close' OR label CONTAINS[c] 'close')"
    );


    // ==================== Contacts Picker ("Add from your contacts" / System Contacts) (TC_012 - TC_017) ====================


    By contactsScreenIndicator = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Add from your contacts' OR label CONTAINS[c] 'Contacts' " +
                    "OR label == 'Search' OR type == 'XCUIElementTypeSearchField')"
    );


//    // Cancel / Close on Contacts Picker
//    By contactsCancelOrCloseButton = AppiumBy.iOSNsPredicateString(
//            "visible == 1 AND (label == 'Cancel' OR name == 'Cancel' " +
//                    "OR name == 'CloseX' OR name CONTAINS[c] 'close')"
//    );


    // Individual contact "Add" button (custom Figma sheet) or Contact cell (iOS CNContactPicker)
    By contactAddButtons = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Add' OR name == 'Add')"
    );
    By contactListCells = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeCell' AND visible == 1"
    );


    // System Contacts Permission Alert (if shown on first tap)
    By allowContactsPermissionBtn = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 " +
                    "AND (label == 'Allow' OR label == 'Continue' OR label == 'Allow Full Access' OR label == 'OK')"
    );


    // ==================== Validation Error / Toast Locators (TC_026, 027, 030, 031) ====================


    By nameLengthErrorToast = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'name must be between 3 and 250 characters.' OR label CONTAINS[c] 'at least 3' " +
                    "OR label CONTAINS[c] 'minimum 3' OR label CONTAINS[c] 'invalid')"
    );


    By invalidNameAlphabetToast = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'name must contain only letters.' OR label CONTAINS[c] 'letters only' " +
                    "OR label CONTAINS[c] 'valid name' OR label CONTAINS[c] 'special')"
    );


    By invalidPhoneToast = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'valid phone' OR label CONTAINS[c] 'valid mobile' " +
                    "OR label CONTAINS[c] 'invalid')"
    );


    // ==================== "Learn how it works" Bottom Sheet (TC_034 - TC_039) ====================


    By manualLiveLocationTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Manual Live location sharing'"
    );


    By scooterBackgroundImage = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 AND rect.height > 120"
    );


    By holdReverseOrTapPowerText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'Hold reverse(R) for 3 seconds to share' " +
                    "OR label CONTAINS[c] 'Tap power x3 times to share')"
    );


    By shareFromScooterSettingsText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'You can also share from scooter settings'"
    );


    By shareForOneHourText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Share your scooter’s live location with your emergency contact for an hour. You can stop sharing anytime from the scooter.'"
    );


    By notAvailableInIncognitoText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Not available in Incognito mode'"
    );

    // Cancel / Close ('X' button on top right of iOS 26/27 CNContactPickerViewController)
    By contactsCancelOrCloseButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Cancel' OR name == 'Cancel' " +
                    "OR label == 'Close' OR name == 'Close' " +
                    "OR name == 'CloseX' OR name CONTAINS[c] 'close' " +
                    "OR (type == 'XCUIElementTypeButton' AND rect.x > 330 AND rect.y < 160))"
    );

    // Match actual contact cells/buttons (excludes single-letter section headers like 'A', 'K', 'H' and 'Search')
    By contactItemsInPicker = AppiumBy.iOSNsPredicateString(
            "(type == 'XCUIElementTypeCell' OR type == 'XCUIElementTypeButton' OR type == 'XCUIElementTypeStaticText') " +
                    "AND visible == 1 AND rect.y > 160 AND rect.y < 760 " +
                    "AND label != 'Contacts' AND label != 'Search' AND NOT (label MATCHES '^[A-Z#]$')"
    );

    // If tapping a contact opens their detail card (because they have multiple phone numbers), tap the first phone number row
    By contactDetailPhoneRow = AppiumBy.iOSNsPredicateString(
            "(type == 'XCUIElementTypeCell' OR type == 'XCUIElementTypeButton' OR type == 'XCUIElementTypeStaticText') " +
                    "AND visible == 1 AND (label CONTAINS '888' OR label CONTAINS '555' OR label CONTAINS '+91' " +
                    "OR label MATCHES '.*\\\\d{5,}.*' OR name CONTAINS[c] 'phone' OR label CONTAINS[c] 'mobile')"
    );

    By closeIcon = AppiumBy.accessibilityId("CloseX");

    By mobileNumberField = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeTextField' AND visible == 1 " +
                    "AND value CONTAINS[c] '+919876543210'"
    );


    // ==================== Navigation & Scroll Helpers ====================


    public void navigateToMyGarage() {
        if (!driver.findElements(myGarageHeader).isEmpty()) {
            return;
        }
        // Dismiss any open bottom sheets first
        if (!driver.findElements(bottomSheetCloseIcon).isEmpty()) {
            driver.findElements(bottomSheetCloseIcon).get(0).click();
        }
        if (!driver.findElements(liveLocationScreenTitle).isEmpty()) {
            tapBackButton();
            wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader));
            return;
        }
        wait.until(ExpectedConditions.elementToBeClickable(homeSettingsOrGarageButton)).click();
        if (!driver.findElements(myGarageMenuOption).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(myGarageMenuOption)).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader));
    }


    public void scrollToLiveLocationCardInGarage() {
        navigateToMyGarage();
        for (int i = 0; i < 5; i++) {
            List<WebElement> items = driver.findElements(liveLocationGarageText);
            if (!items.isEmpty() && items.get(0).isDisplayed()) {
                return;
            }
            Dimension size = driver.manage().window().getSize();
            Map<String, Object> params = new HashMap<>();
            params.put("duration", 0.3);
            params.put("fromX", size.width / 2);
            params.put("fromY", (int) (size.height * 0.78));
            params.put("toX", size.width / 2);
            params.put("toY", (int) (size.height * 0.28));
            driver.executeScript("mobile: dragFromToForDuration", params);
        }
    }


    public void openLiveLocationSharingScreen() {
        if (!driver.findElements(liveLocationScreenTitle).isEmpty()) {
            // Ensure no bottom sheet is covering the main screen
            if (!driver.findElements(bottomSheetCloseIcon).isEmpty()) {
                driver.findElements(bottomSheetCloseIcon).get(0).click();
            }
            return;
        }
        scrollToLiveLocationCardInGarage();
        wait.until(ExpectedConditions.elementToBeClickable(liveLocationGarageText)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(liveLocationScreenTitle));
    }


    // ==================== Garage Card Checks (TC_001 - TC_003) ====================


    public boolean isGarageNavigationIconVisibleAndClickable() {
        WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(liveLocationGarageText));
        int labelY = label.getLocation().getY();
        for (WebElement arrow : driver.findElements(forwardArrows)) {
            if (Math.abs(arrow.getLocation().getY() - labelY) < 40) {
                return arrow.isDisplayed() && arrow.isEnabled();
            }
        }
        return false;
    }


    public void tapGarageNavigationIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(liveLocationGarageText)).click();
    }


    public boolean isGarageEmergencyIconDisplayedNextToText() {
        WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(liveLocationGarageText));
        int labelY = label.getLocation().getY();
        for (WebElement icon : driver.findElements(garageRowIcons)) {
            if (Math.abs(icon.getLocation().getY() - labelY) < 45) {
                return icon.isDisplayed();
            }
        }
        return false;
    }


    // ==================== Live Location Main Screen Checks (TC_004 - TC_008) ====================


    public boolean isLiveLocationTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(liveLocationScreenTitle)).isDisplayed();
    }


    public boolean isBackButtonVisibleAndClickable() {
        WebElement back = wait.until(ExpectedConditions.visibilityOfElementLocated(backButton));
        return back.isDisplayed() && back.isEnabled();
    }


    public void tapBackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
    }


    public boolean isMyGarageScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageHeader)).isDisplayed();
    }


    public boolean areMainScreenNameAndMobileFieldsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainScreenNameLabel)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(mainScreenMobileLabel)).isDisplayed();
    }


    public String getDisplayedContactNameOnMainScreen() {
        // Fetch static text value positioned directly below the 'Name' label
        WebElement nameHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(mainScreenNameLabel));
        int headerY = nameHeader.getLocation().getY();
        List<WebElement> texts = driver.findElements(AppiumBy.className("XCUIElementTypeStaticText"));
        for (WebElement t : texts) {
            int y = t.getLocation().getY();
            if (y > headerY && (y - headerY) < 45 && !t.getText().equals("Name")) {
                return t.getText().trim();
            }
        }
        // Fallback if rendered as disabled TextField
        List<WebElement> fields = driver.findElements(AppiumBy.className("XCUIElementTypeTextField"));
        return fields.isEmpty() ? "" : fields.get(0).getText().trim();
    }


    public boolean isEditButtonVisibleAndClickable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(editButton));
        return btn.isDisplayed() && btn.isEnabled();
    }


    public void tapEditButton() {
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
    }


    // ==================== Edit Contact Bottom Sheet Actions (TC_009 - TC_019, TC_025 - TC_031) ====================


    public boolean isEditContactBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editContactSheetTitle)).isDisplayed();
    }


    public WebElement getSheetNameField() {
        List<WebElement> fields = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bottomSheetTextFields));
        // If background screen also has text fields, pick the lower bottom-sheet ones
        return fields.get(fields.size() >= 2 ? fields.size() - 2 : 0);
    }


    public WebElement getSheetMobileField() {
        List<WebElement> fields = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bottomSheetTextFields));
        return fields.get(fields.size() - 1);
    }


    public boolean areSheetNameAndMobileFieldsVisibleAndClickable() {
        WebElement nameField = getSheetNameField();
        WebElement mobileField = getSheetMobileField();
        return nameField.isDisplayed() && nameField.isEnabled()
                && mobileField.isDisplayed() && mobileField.isEnabled();
    }


    public boolean isAddContactsIconVisibleAndClickable() {
        WebElement icon = wait.until(ExpectedConditions.visibilityOfElementLocated(addContactsIcon));
        return icon.isDisplayed() && icon.isEnabled();
    }


    public void tapAddContactsIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(addContactsIcon)).click();
        if (!driver.findElements(allowContactsPermissionBtn).isEmpty()) {
            driver.findElements(allowContactsPermissionBtn).get(0).click();
        }
    }


    public boolean isContactsScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(contactsScreenIndicator)).isDisplayed();
    }


    public void tapCancelOnContactsScreen() {
        wait.until(ExpectedConditions.elementToBeClickable(contactsCancelOrCloseButton)).click();
    }


//    public void selectContactByIndex(int index) {
//        List<WebElement> addBtns = driver.findElements(contactAddButtons);
//        if (!addBtns.isEmpty()) {
//            addBtns.get(Math.min(index, addBtns.size() - 1)).click();
//            return;
//        }
//        List<WebElement> cells = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(contactListCells));
//        cells.get(Math.min(index, cells.size() - 1)).click();
//    }


    public void enterNameInSheet(String name) {
        WebElement field = getSheetNameField();
        field.click();
        field.clear();
        if (!name.isEmpty()) {
            field.sendKeys(name);
        }
        dismissKeyboardIfPresent();
    }


    public void enterMobileInSheet(String mobile) {
        WebElement field = getSheetMobileField();
        field.click();
        field.clear();
        if (!mobile.isEmpty()) {
            field.sendKeys(mobile);
        }
        dismissKeyboardIfPresent();
    }


    public void dismissKeyboardIfPresent() {
        try {
            // Tap on 'Edit Contact' sheet header to dismiss iOS keyboard without closing the sheet
            driver.findElement(editContactSheetTitle).click();
        } catch (Exception ignored) {
        }
    }


    public void tapDoneButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(doneButton)).click();
    }


    public boolean isDoneButtonDisabled() {
        WebElement done = wait.until(ExpectedConditions.visibilityOfElementLocated(doneButton));
        return !done.isEnabled();
    }


    public void tapCloseOnEditSheet() {
        wait.until(ExpectedConditions.elementToBeClickable(bottomSheetCloseIcon)).click();
    }


    public boolean isNameLengthValidationTriggered() {
        return !driver.findElements(nameLengthErrorToast).isEmpty() || !driver.findElements(editContactSheetTitle).isEmpty();
    }


    public boolean isInvalidAlphabetNameValidationTriggered() {
        return !driver.findElements(invalidNameAlphabetToast).isEmpty() || !driver.findElements(editContactSheetTitle).isEmpty();
    }


    public boolean isInvalidPhoneValidationTriggered() {
        return !driver.findElements(invalidPhoneToast).isEmpty() || isDoneButtonDisabled()
                || !driver.findElements(editContactSheetTitle).isEmpty();
    }


    // ==================== Note & "Learn how it works" Checks (TC_032 - TC_039) ====================


    public boolean isEmergencyNoteDisplayedBelowMobileField() {
        WebElement mobile = wait.until(ExpectedConditions.visibilityOfElementLocated(mainScreenMobileLabel));
        WebElement note = wait.until(ExpectedConditions.visibilityOfElementLocated(emergencyNoteText));
        return note.isDisplayed() && note.getLocation().getY() > mobile.getLocation().getY();
    }


    public boolean isLearnHowItWorksLinkVisibleAndClickable() {
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(learnHowItWorksLink));
        return link.isDisplayed() && link.isEnabled();
    }


    public void tapLearnHowItWorksLink() {
        wait.until(ExpectedConditions.elementToBeClickable(learnHowItWorksLink)).click();
    }


    public boolean isManualLiveLocationSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(manualLiveLocationTitle)).isDisplayed();
    }


    public boolean isScooterBackgroundImageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterBackgroundImage)).isDisplayed();
    }


    public boolean isHoldReverseOrTapPowerTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(holdReverseOrTapPowerText)).isDisplayed();
    }


    public boolean isShareFromScooterSettingsDisplayedBelowTriggerText() {
        WebElement trigger = wait.until(ExpectedConditions.visibilityOfElementLocated(holdReverseOrTapPowerText));
        WebElement sub = wait.until(ExpectedConditions.visibilityOfElementLocated(shareFromScooterSettingsText));
        return sub.isDisplayed() && sub.getLocation().getY() > trigger.getLocation().getY();
    }


    public boolean isShareForOneHourTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shareForOneHourText)).isDisplayed();
    }


    public boolean isNotAvailableInIncognitoNoteDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notAvailableInIncognitoText)).isDisplayed();
    }

    public void selectContactByIndex(int index) {
        // 1. Wait for the Contacts picker list to finish rendering
        wait.until(ExpectedConditions.visibilityOfElementLocated(contactsScreenIndicator));

        // 2. If custom Figma 'Add' buttons exist, use them
        List<WebElement> addBtns = driver.findElements(contactAddButtons);
        if (!addBtns.isEmpty()) {
            addBtns.get(Math.min(index, addBtns.size() - 1)).click();
            return;
        }

        // 3. Otherwise, find actual contact rows in iOS native CNContactPickerViewController
        List<WebElement> contacts = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(contactItemsInPicker));

        // Filter out rows with empty labels or subtitle-only company names
        java.util.List<WebElement> validContacts = new java.util.ArrayList<>();
        for (WebElement el : contacts) {
            String lbl = el.getAttribute("label");
            if (lbl != null && lbl.trim().length() > 2 && !lbl.equalsIgnoreCase("Creative Consulting")
                    && !lbl.equalsIgnoreCase("Financial Services Inc.")) {
                validContacts.add(el);
            }
        }

        WebElement target = validContacts.get(Math.min(index, validContacts.size() - 1));
        System.out.println("Tapping contact in picker: " + target.getAttribute("label"));
        target.click();

        // 4. If the picker navigated into the contact's detail card (multi-number contact), tap a phone number!
        try {
            Thread.sleep(800);
            if (!driver.findElements(contactsCancelOrCloseButton).isEmpty()
                    && driver.findElements(editContactSheetTitle).isEmpty()) {
                List<WebElement> phoneRows = driver.findElements(contactDetailPhoneRow);
                if (!phoneRows.isEmpty()) {
                    phoneRows.get(0).click();
                }
            }
        } catch (InterruptedException ignored) {
        }

        // 5. Wait until the Contacts picker dismisses and returns to Edit Contact sheet
        wait.until(ExpectedConditions.visibilityOfElementLocated(editContactSheetTitle));
    }

    public void closeManualLiveLocationSheetIfOpen() {
        if (!driver.findElements(manualLiveLocationTitle).isEmpty()
                && !driver.findElements(closeIcon).isEmpty()) {
            driver.findElements(closeIcon).get(0).click();
        }
        openLiveLocationSharingScreen();
    }


    public void editMobileNumberField(String newTenDigitNumber) {
        WebElement mobileField = getSheetMobileField();
        mobileField.click();
        mobileField.clear();

        // Fallback if SwiftUI TextField retains characters after .clear()
        String remaining = mobileField.getText();
        if (remaining != null && !remaining.trim().isEmpty() && !remaining.equalsIgnoreCase("Mobile Number")) {
            StringBuilder backspaces = new StringBuilder();
            for (int i = 0; i < remaining.length() + 3; i++) {
                backspaces.append("\b");
            }
            mobileField.sendKeys(backspaces.toString());
        }

        mobileField.sendKeys(newTenDigitNumber);
        dismissKeyboardIfPresent();
    }


    public String getDisplayedMobileNumberOnMainScreen() {
        WebElement mobileHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(mainScreenMobileLabel));
        int headerY = mobileHeader.getLocation().getY();

        List<WebElement> texts = driver.findElements(AppiumBy.className("XCUIElementTypeStaticText"));
        for (WebElement t : texts) {
            int y = t.getLocation().getY();
            if (y > headerY && (y - headerY) < 50 && !t.getText().equals("Mobile Number")) {
                return t.getText().trim();
            }
        }

        List<WebElement> fields = driver.findElements(AppiumBy.className("XCUIElementTypeTextField"));
        if (fields.size() >= 2) {
            return fields.get(1).getText().trim();
        }
        return "";
    }
}