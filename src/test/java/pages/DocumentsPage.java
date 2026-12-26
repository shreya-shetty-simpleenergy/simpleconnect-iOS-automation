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


public class DocumentsPage {


    IOSDriver driver;
    WebDriverWait wait;


    public DocumentsPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    // ==================== Navigation to Documents -> Driving License ====================


    By settingsOrAccountIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'home_my_garage_button' OR name CONTAINS[c] 'home_my_garage_button' " +
                    "OR label CONTAINS[c] 'settings' OR name CONTAINS[c] 'garage' OR label CONTAINS[c] 'garage')"
    );


    By bootspaceSectionLabel = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'BOOTSPACE' OR label CONTAINS[c] 'BOOTSPACE')"
    );


    By drivingLicenseItem = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Driving, License' OR label CONTAINS[c] 'Driving Licence' " +
                    "OR name CONTAINS[c] 'Driving, License')"
    );


    // ==================== Driving License Screen Locators (TC_001 - TC_004) ====================


    // TC_001 - "DOCUMENTS" top bar title
    By documentsHeaderTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'DOCUMENTS'"
    );


    // TC_002 - "Driving License" / "Driving Licence" heading
    By drivingLicenseHeading = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label == 'Driving License' OR label == 'Driving Licence')"
    );


    // TC_003 - Instruction text ("Upload in PNG,JPEG or JPG format.")
    By uploadFormatInstructionText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND label CONTAINS[c] 'Please upload in PNG, JPEG, or JPG format.'"
    );


    // TC_004 & TC_005 - Upload Front card & "+" icon
    By uploadFrontCard = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Plus' OR name CONTAINS[c] 'Upload Front' " +
                    "OR name CONTAINS[c] 'upload_front')"
    );


    // TC_004 & TC_023 - Upload Back card & "+" icon
    By uploadBackCard = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Plus' OR name CONTAINS[c] 'Upload Back' " +
                    "OR name CONTAINS[c] 'upload_back')"
    );


    // "+" icons inside Upload Front & Back cards
    By uploadPlusIcons = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name CONTAINS[c] 'plus' OR label CONTAINS[c] 'plus' OR name CONTAINS[c] 'add')"
    );


    // ==================== "Select a Method" Bottom Sheet Locators (TC_005 - TC_029) ====================


    // TC_006 - Bottom sheet title for Driving Licence - (F)
    By drivingLicenceFrontSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label == 'DRIVING LICENSE  - (F)' OR label == 'DRIVING LICENSE - (F)')"
    );


    // TC_024 - Bottom sheet title for Driving Licence - (R)
    By drivingLicenceBackSheetTitle = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 " +
                    "AND (label == 'DRIVING LICENSE  - (R)' OR label == 'DRIVING LICENSE - (R)')"
    );


    // TC_007 & TC_025 - "Select a Method" text
    By selectAMethodText = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label == 'Select a Method'"
    );


    // TC_008 & TC_026 - Close icon in bottom sheet
    By methodSheetCloseIcon = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'CloseX' OR name == 'CloseXBlack' " +
                    "OR label CONTAINS[c] 'close' OR name CONTAINS[c] 'close') AND rect.y > 400"
    );


    // TC_009, TC_011, TC_027, TC_029 - Gallery option & icon
    By galleryOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Gallery' OR name == 'Gallery')"
    );
    By galleryIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name CONTAINS[c] 'Gallery' OR label CONTAINS[c] 'Gallery' OR name CONTAINS[c] 'photo')"
    );


    // TC_009, TC_017, TC_027 - Camera option & icon
    By cameraOption = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label == 'Camera' OR name == 'Camera')"
    );
    By cameraIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1 " +
                    "AND (name CONTAINS[c] 'Camera' OR label CONTAINS[c] 'Camera')"
    );


    // ==================== System Photo Picker, Camera & Upload Feedback (TC_011 - TC_031) ====================


    // TC_011 & TC_029 - iOS PHPickerViewController (System Gallery)
    By iosPhotoPickerGrid = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (type == 'XCUIElementTypeCollectionView' OR label CONTAINS[c] 'Photos' " +
                    "OR label CONTAINS[c] 'Recents' OR name CONTAINS[c] 'PXGGridLayout')"
    );


    // First selectable photo cell in iOS Gallery
    By firstGalleryPhotoCell = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND visible == 1"
    );


    // TC_012, TC_021, TC_030 - "Document Uploaded" toast
    By documentUploadedToast = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Document Uploaded' OR name CONTAINS[c] 'Document Uploaded')"
    );


    // TC_014, TC_016, TC_022 - "Upload Failed" bottom sheet
    By uploadFailedBottomSheet = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Upload Failed' OR name CONTAINS[c] 'Upload Failed')"
    );


    // TC_017 - iOS System Camera Permission Alert
    By cameraPermissionAlert = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeAlert' AND visible == 1 " +
                    "AND (label CONTAINS[c] 'Permission Required' OR name CONTAINS[c] 'Camera')"
    );
    By allowCameraPermissionButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 " +
                    "AND (label == 'Allow' OR label == 'OK')"
    );
    By denyCameraPermissionButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 " +
                    "AND (label == 'Don’t Allow' OR label == \"Don't Allow\")"
    );


    // TC_019 - "Camera Required" popup after denying permission
    By cameraRequiredPopup = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (label CONTAINS[c] 'Camera Required' OR name CONTAINS[c] 'Camera Required')"
    );


    // TC_018, TC_020, TC_021 - iOS Camera Viewfinder & Capture button
    By cameraShutterButton = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (name == 'PhotoCapture' OR label == 'Take Picture' OR name CONTAINS[c] 'Capture')"
    );
    By usePhotoButton = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND visible == 1 AND label == 'Use Photo'"
    );

    By infoIcon = AppiumBy.accessibilityId("");


    // ==================== Navigation & Scroll Helpers ====================


    public void navigateToDrivingLicense() {
        if (!driver.findElements(documentsHeaderTitle).isEmpty()) {
            return;
        }
        wait.until(ExpectedConditions.elementToBeClickable(settingsOrAccountIcon)).click();


        // Swipe up until Bootspace section is visible
        for (int i = 0; i < 5; i++) {
            if (!driver.findElements(bootspaceSectionLabel).isEmpty()
                    || !driver.findElements(drivingLicenseItem).isEmpty()) {
                break;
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


        wait.until(ExpectedConditions.elementToBeClickable(drivingLicenseItem)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(documentsHeaderTitle));
    }


    // ==================== Verification & Action Methods ====================


    public boolean isDocumentsTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(documentsHeaderTitle)).isDisplayed();
    }


    public boolean isDrivingLicenseHeadingDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(drivingLicenseHeading)).isDisplayed();
    }


    public boolean isInstructionTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(uploadFormatInstructionText)).isDisplayed();
    }


    public boolean areUploadFrontAndBackCardsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(uploadFrontCard)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(uploadBackCard)).isDisplayed()
                && !driver.findElements(uploadPlusIcons).isEmpty();
    }


    public void tapUploadFrontButton() {
        wait.until(ExpectedConditions.elementToBeClickable(uploadFrontCard)).click();
    }


    public void tapUploadBackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(uploadBackCard)).click();
    }


    public boolean isSelectMethodBottomSheetOpened() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(selectAMethodText)).isDisplayed();
    }


    public boolean isDrivingLicenceFrontTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(drivingLicenceFrontSheetTitle)).isDisplayed();
    }


    public boolean isDrivingLicenceBackTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(drivingLicenceBackSheetTitle)).isDisplayed();
    }


    public boolean isMethodSheetCloseIconVisibleAndFunctional() {
        WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(methodSheetCloseIcon));
        boolean visible = closeBtn.isDisplayed() && closeBtn.isEnabled();
        closeBtn.click();
        boolean closed = driver.findElements(selectAMethodText).isEmpty();
        return visible && closed;
    }


    public boolean areGalleryAndCameraOptionsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(galleryOption)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(cameraOption)).isDisplayed();
    }


    public boolean areGalleryAndCameraIconsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(galleryIcon)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(cameraIcon)).isDisplayed();
    }


    public void tapGalleryOption() {
        wait.until(ExpectedConditions.elementToBeClickable(galleryOption)).click();
    }


    public void tapCameraOption() {
        wait.until(ExpectedConditions.elementToBeClickable(cameraOption)).click();
    }


    public boolean isSystemGalleryOpened() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(iosPhotoPickerGrid)).isDisplayed();
    }


    public void selectPhotoFromGalleryByIndex(int index) {
        List<WebElement> photos = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(firstGalleryPhotoCell));
        int targetIndex = Math.min(index, photos.size() - 1);
        photos.get(targetIndex).click();
    }


    public boolean isDocumentUploadedToastDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(documentUploadedToast)).isDisplayed();
    }


    public boolean isUploadFailedBottomSheetDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(uploadFailedBottomSheet)).isDisplayed();
    }


    public boolean isCameraPermissionPopupDisplayed() {
        return !driver.findElements(cameraPermissionAlert).isEmpty();
    }


    public void allowCameraPermission() {
        wait.until(ExpectedConditions.elementToBeClickable(allowCameraPermissionButton)).click();
    }


    public void denyCameraPermission() {
        wait.until(ExpectedConditions.elementToBeClickable(denyCameraPermissionButton)).click();
    }


    public boolean isCameraRequiredPopupDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cameraRequiredPopup)).isDisplayed();
    }


    public boolean isCameraScreenDisplayed() {
        return !driver.findElements(cameraShutterButton).isEmpty();
    }


    public void capturePhotoAndConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(cameraShutterButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(usePhotoButton)).click();
    }

    public boolean isInfoIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(infoIcon)).isDisplayed();
    }
}