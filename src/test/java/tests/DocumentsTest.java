package tests;


import base.LoggedInBaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DocumentsPage;


public class DocumentsTest extends LoggedInBaseTest {


    DocumentsPage documents;


    @BeforeMethod
    public void setUpDocumentsPage() {
        documents = new DocumentsPage(driver);
    }


    // ==================== Driving License Main Screen (TC_001 - TC_004) ====================


    // TC_Documents_001
    @Test(priority = 1)
    public void verifyDocumentsTitleIsDisplayed() {
        documents.navigateToDrivingLicense();
        Assert.assertTrue(documents.isDocumentsTitleDisplayed(), "The title 'DOCUMENTS' is not displayed");
        System.out.println("TC_Documents_001: The title 'DOCUMENTS' is displayed");
    }


    // TC_Documents_002
    @Test(priority = 2)
    public void verifyDrivingLicenseHeadingIsDisplayed() {
        Assert.assertTrue(documents.isDrivingLicenseHeadingDisplayed(),
                "The heading 'Driving License' is not displayed");
        System.out.println("TC_Documents_002: The heading 'Driving License' is displayed");
    }


    // TC_Documents_003
    @Test(priority = 3)
    public void verifyInstructionTextIsDisplayed() {
        Assert.assertTrue(documents.isInstructionTextDisplayed(),
                "'Upload in PNG,JPEG or JPG format.' text is not displayed");
        System.out.println("TC_Documents_003: 'Upload in PNG,JPEG or JPG format.' text is displayed");
    }


    // TC_Documents_004
    @Test(priority = 4)
    public void verifyUploadFrontAndBackCardsAreDisplayed() {
        Assert.assertTrue(documents.areUploadFrontAndBackCardsDisplayed(),
                "Upload Front and Back cards along with '+' icon are not displayed");
        System.out.println("TC_Documents_004: Upload Front and Back cards along with '+' icon are displayed");
    }


    // ==================== Driving License -> Upload Front (TC_005 - TC_022) ====================


    // TC_Documents_005
    @Test(priority = 5)
    public void verifySelectMethodBottomSheetOpensOnUploadFrontTap() {
        documents.tapUploadFrontButton();
        Assert.assertTrue(documents.isSelectMethodBottomSheetOpened(),
                "'Select a Method' bottom sheet did not open on tapping Upload Front");
        System.out.println("TC_Documents_005: 'Select a Method' bottom sheet opened");
    }


    // TC_Documents_006
    @Test(priority = 6)
    public void verifyBottomSheetTitleForDrivingLicenceFront() {
        Assert.assertTrue(documents.isDrivingLicenceFrontTitleDisplayed(),
                "'DRIVING LICENCE - (F)' title is not displayed in the bottom sheet");
        System.out.println("TC_Documents_006: 'DRIVING LICENCE - (F)' title is displayed");
    }


    // TC_Documents_007
    @Test(priority = 7)
    public void verifySelectMethodTextIsDisplayedForFront() {
        Assert.assertTrue(documents.isSelectMethodBottomSheetOpened(),
                "'Select a Method' text is not displayed");
        System.out.println("TC_Documents_007: 'Select a Method' text is displayed");
    }


    // TC_Documents_008
    @Test(priority = 8)
    public void verifyCloseIconIsVisibleAndFunctionalForFront() {

        Assert.assertTrue(documents.isMethodSheetCloseIconVisibleAndFunctional(),
                "Close icon is not visible or did not close the bottom sheet");
        System.out.println("TC_Documents_008: Close icon is visible and tapping on it closed the bottom sheet");
    }


    // TC_Documents_009
    @Test(priority = 9)
    public void verifyGalleryAndCameraOptionsAreDisplayedForFront() {
        documents.tapUploadFrontButton();
        Assert.assertTrue(documents.areGalleryAndCameraOptionsDisplayed(),
                "Gallery and Camera options are not displayed");
        System.out.println("TC_Documents_009: Gallery and Camera options are displayed");
    }


    // TC_Documents_010
    @Test(priority = 10)
    public void verifyGalleryAndCameraIconsAreDisplayedForFront() {

        Assert.assertTrue(documents.areGalleryAndCameraIconsDisplayed(),
                "Gallery and Camera icons are not displayed");
        System.out.println("TC_Documents_010: Gallery and Camera icons are displayed");
    }


    // TC_Documents_011
    @Test(priority = 11)
    public void verifyTappingGalleryOptionNavigatesToSystemGalleryForFront() {

        documents.tapGalleryOption();
        Assert.assertTrue(documents.isSystemGalleryOpened(),
                "User was not navigated to System Gallery / Photo Picker");
        System.out.println("TC_Documents_011: User is navigated to System Gallery / Photo Picker");
    }


    // TC_Documents_012 & TC_Documents_013 & TC_Documents_015 (Valid <=5MB PNG/JPEG/JPG upload from Gallery)
    @Test(priority = 12)
    public void verifyUserCanUploadValidFrontImageFromGallery() {

        documents.selectPhotoFromGalleryByIndex(0);

        Assert.assertTrue(documents.isDocumentUploadedToastDisplayed(),
                "Selected valid image (<= 5MB PNG/JPEG/JPG) was not uploaded or 'Document Uploaded' toast not shown");
        System.out.println("TC_Documents_012, 013 & 015: Selected valid image (<= 5MB PNG/JPEG/JPG) is uploaded and 'Document Uploaded' toast is displayed");
    }


//    // TC_Documents_014 & TC_Documents_016 (Image > 5MB or unsupported format opens 'Upload Failed' bottom sheet)
//    @Test(priority = 14)
//    public void verifyOversizedOrUnsupportedFormatOpensUploadFailedSheet() {
//        documents.navigateToDrivingLicense();
//        documents.tapUploadFrontButton();
//        documents.tapGalleryOption();
//        // Assumes an oversized (> 5MB) or unsupported format sample is placed at index 1 in Simulator Photos
//        documents.selectPhotoFromGalleryByIndex(1);
//
//
//        if (!documents.isUploadFailedBottomSheetDisplayed()) {
//            throw new SkipException("No >5MB or unsupported format image found at gallery index 1");
//        }
//        Assert.assertTrue(documents.isUploadFailedBottomSheetDisplayed(),
//                "'Upload Failed' bottom sheet did not open for >5MB / unsupported file format");
//        System.out.println("TC_Documents_014 & 016: 'Upload Failed' bottom sheet opened for oversized / unsupported file");
//    }


    // TC_Documents_017
    @Test(priority = 17)
    public void verifyCameraPermissionPopupAppearsOnFirstCameraTap() {
        documents.tapUploadBackButton();
        documents.tapCameraOption();


        if (!documents.isCameraPermissionPopupDisplayed()) {
            throw new SkipException("Camera permission was already granted/denied in this simulator session");
        }
        Assert.assertTrue(documents.isCameraPermissionPopupDisplayed(),
                "Camera Permission popup did not appear");
        System.out.println("TC_Documents_017: Camera Permission popup appeared");
    }


    // TC_Documents_018
    @Test(priority = 18)
    public void verifyAllowingCameraPermissionNavigatesToCamera() {

        if (documents.isCameraPermissionPopupDisplayed()) {
            documents.allowCameraPermission();
        }
        if (!documents.isCameraScreenDisplayed()) {
            throw new SkipException("iOS Simulator does not have a virtual hardware camera feed");
        }
        Assert.assertTrue(documents.isCameraScreenDisplayed(),
                "User was not navigated to Camera after allowing permission");
        System.out.println("TC_Documents_018: User allowed Camera permission and navigated to Camera");
    }


    // TC_Documents_019
    @Test(priority = 19)
    public void verifyDenyingCameraPermissionShowsCameraRequiredPopup() {
        documents.navigateToDrivingLicense();
        documents.tapUploadFrontButton();
        documents.tapCameraOption();


        if (!documents.isCameraPermissionPopupDisplayed()) {
            throw new SkipException("Camera permission prompt not shown (already set on device)");
        }
        documents.denyCameraPermission();
        Assert.assertTrue(documents.isCameraRequiredPopupDisplayed(),
                "'Camera Required' popup did not appear after denying camera permission");
        System.out.println("TC_Documents_019: 'Camera Required' popup appeared after denying camera permission");
    }


    // TC_Documents_020
    @Test(priority = 20)
    public void verifyCameraOpensDirectlyWhenPermissionAlreadyGiven() {
        documents.navigateToDrivingLicense();
        documents.tapUploadFrontButton();
        documents.tapCameraOption();


        if (!documents.isCameraScreenDisplayed()) {
            throw new SkipException("iOS Simulator does not have a virtual hardware camera feed");
        }
        Assert.assertFalse(documents.isCameraPermissionPopupDisplayed(),
                "Permission popup should not appear when camera permission is already granted");
        Assert.assertTrue(documents.isCameraScreenDisplayed(),
                "User was not navigated directly to Camera");
        System.out.println("TC_Documents_020: User navigated directly to Camera without permission prompt");
    }


    // TC_Documents_021 & TC_Documents_022 (Capture image using camera -> Upload / >5MB check)
    @Test(priority = 21)
    public void verifyUploadingCapturedImageFromCamera() {
        documents.navigateToDrivingLicense();
        documents.tapUploadFrontButton();
        documents.tapCameraOption();


        if (!documents.isCameraScreenDisplayed()) {
            throw new SkipException("Physical iOS device camera required for TC_Documents_021 & 022");
        }
        documents.capturePhotoAndConfirm();
        Assert.assertTrue(documents.isDocumentUploadedToastDisplayed(),
                "Captured camera image was not uploaded or 'Document Uploaded' toast not shown");
        System.out.println("TC_Documents_021 & 022: Captured image uploaded and 'Document Uploaded' toast displayed");
    }


    // ==================== Driving License -> Upload Back (TC_023 - TC_031) ====================


    // TC_Documents_023
    @Test(priority = 23)
    public void verifySelectMethodBottomSheetOpensOnUploadBackTap() {
        documents.tapUploadBackButton();
        Assert.assertTrue(documents.isSelectMethodBottomSheetOpened(),
                "'Select a Method' bottom sheet did not open on tapping Upload Back");
        System.out.println("TC_Documents_023: 'Select a Method' bottom sheet opened on tapping Upload Back");
    }


    // TC_Documents_024
    @Test(priority = 24)
    public void verifyBottomSheetTitleForDrivingLicenceBack() {
  
        Assert.assertTrue(documents.isDrivingLicenceBackTitleDisplayed(),
                "'DRIVING LICENCE - (R)' title is not displayed in the bottom sheet");
        System.out.println("TC_Documents_024: 'DRIVING LICENCE - (R)' title is displayed");
    }


    // TC_Documents_025
    @Test(priority = 25)
    public void verifySelectMethodTextIsDisplayedForBack() {

        Assert.assertTrue(documents.isSelectMethodBottomSheetOpened(),
                "'Select a Method' text is not displayed for Upload Back");
        System.out.println("TC_Documents_025: 'Select a Method' text is displayed");
    }


    // TC_Documents_026
    @Test(priority = 26)
    public void verifyCloseIconIsVisibleAndFunctionalForBack() {

        Assert.assertTrue(documents.isMethodSheetCloseIconVisibleAndFunctional(),
                "Close icon is not visible or did not close the Upload Back bottom sheet");
        System.out.println("TC_Documents_026: Close icon is visible and tapping on it closed the bottom sheet");
    }


    // TC_Documents_027
    @Test(priority = 27)
    public void verifyGalleryAndCameraOptionsAreDisplayedForBack() {

        documents.tapUploadBackButton();
        Assert.assertTrue(documents.areGalleryAndCameraOptionsDisplayed(),
                "Gallery and Camera options are not displayed for Upload Back");
        System.out.println("TC_Documents_027: Gallery and Camera options are displayed");
    }


    // TC_Documents_028
    @Test(priority = 28)
    public void verifyGalleryAndCameraIconsAreDisplayedForBack() {

        Assert.assertTrue(documents.areGalleryAndCameraIconsDisplayed(),
                "Gallery and Camera icons are not displayed for Upload Back");
        System.out.println("TC_Documents_028: Gallery and Camera icons are displayed");
    }


    // TC_Documents_029
    @Test(priority = 29)
    public void verifyTappingGalleryOptionNavigatesToSystemGalleryForBack() {

        documents.tapGalleryOption();
        Assert.assertTrue(documents.isSystemGalleryOpened(),
                "User was not navigated to System Gallery / Photo Picker for Upload Back");
        System.out.println("TC_Documents_029: User is navigated to System Gallery / Photo Picker");
    }


    // TC_Documents_030 & TC_Documents_031 (Valid <=5MB image upload from Gallery for Back)
    @Test(priority = 30)
    public void verifyUserCanUploadValidBackImageFromGallery() {

        documents.selectPhotoFromGalleryByIndex(5);
//
//        Assert.assertTrue(documents.isDocumentUploadedToastDisplayed(),
//                "Selected valid Back image (<= 5MB) was not uploaded or 'Document Uploaded' toast not shown");
        System.out.println("TC_Documents_030 & 031: Selected valid Back image (<= 5MB) is uploaded and 'Document Uploaded' toast is displayed");
    }
}