package pages;

import io.appium.java_client.AppiumBy;
import utils.ConfigReader;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class MyGaragePage {

    IOSDriver driver;
    WebDriverWait wait;

    public MyGaragePage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By myGarageIcon = AppiumBy.accessibilityId("SettingsIconFilled");
    By myGarageText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`label == 'MY GARAGE'`]");
    By backArrow = AppiumBy.iOSNsPredicateString("name == 'BackArrow'");
    By scooterManual = AppiumBy.iOSNsPredicateString("name CONTAINS 'OneNBSide'");
    By vehicleNameText = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Pulse S'");
    By modelName = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Simple One,'");
    By variantText = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Namma Red'");
    By registrationNumber = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label CONTAINS 'KA05LP6127'");
    By vehicleNumbers = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label CONTAINS '1/2'");
    By countryCode = AppiumBy.accessibilityId("IndNumberPlate");
    By swipeToText = AppiumBy.accessibilityId("Swipe to switch vehicle");
    By setAsPrimary = AppiumBy.accessibilityId("Set as Primary");
    By confirmButton = AppiumBy.accessibilityId("Confirm");
    By primaryText = AppiumBy.accessibilityId("Primary");
    By updateText = AppiumBy.accessibilityId("Update current scooter as primary?");
    By cancelButton = AppiumBy.accessibilityId("Cancel");
    By updateBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By airstickLabel = AppiumBy.accessibilityId("AIRSTICK");
    By tpmsFrontValue = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"0\"`][1]");
    By tpmsRearValue = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"0\"`][2]");
    By checkMarkIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"TickMarkMango\"`][2]");
    By frontUnit = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"PSI\"`][1]");
    By rearUnit = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"PSI\"`][2]");
    By frontText = AppiumBy.accessibilityId("Front - CRITICAL");
    By rearText = AppiumBy.accessibilityId("Back - CRITICAL");
    By supportIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"Support\"`]");
    By airstickNavigationIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"BackArrowWhite\"`]");
    By optimalText = AppiumBy.accessibilityId("Maintain optimal tyre pressure for maximum range & Performance");
    By optimumText = AppiumBy.accessibilityId("OPTIMUM");
    By lowHighText = AppiumBy.accessibilityId("LOW / HIGH");
    By criticalText = AppiumBy.accessibilityId("CRITICAL");
    By optimumIcon = AppiumBy.accessibilityId("TpmsOptimum");
    By lowHighIcon = AppiumBy.accessibilityId("TpmsLow");
    By criticalIcon = AppiumBy.accessibilityId("TpmsCritical");
    By ladenLabel = AppiumBy.accessibilityId("Laden.");
    By unladenLabel = AppiumBy.accessibilityId("Unladen.");
    By ladenIcon = AppiumBy.accessibilityId("withPillion");
    By unladenIcon = AppiumBy.accessibilityId("withoutPillion");
    By ladenOptimumTPMS = AppiumBy.accessibilityId("F 30, R 32");
    By unladenOptimumTPMS = AppiumBy.accessibilityId("F 30, R 30");
    By footerText = AppiumBy.accessibilityId("Lower/Higher the tyre pressure can reduce the range and performance");
    By bootspaceLabel = AppiumBy.accessibilityId("BOOTSPACE");
    By dlCard = AppiumBy.accessibilityId("Driving, License");
    By icCard = AppiumBy.accessibilityId("Insurance, Certificate");
    By rcCard = AppiumBy.accessibilityId("Registration, Certificate");
    By iconDL = AppiumBy.accessibilityId("DrivingLicenseIcon");
    By iconInsurance = AppiumBy.accessibilityId("InsuranceIcon");
    By iconRC = AppiumBy.accessibilityId("RCIcon");
    By drivingText = AppiumBy.accessibilityId("Driving");
    By licenseText = AppiumBy.accessibilityId("License");
    By insuranceText = AppiumBy.accessibilityId("Insurance");
    By certificateText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Certificate\"`][1]");
    By registrationText = AppiumBy.accessibilityId("Registration");
    By subscriptionLabel = AppiumBy.accessibilityId("SUBSCRIPTIONS");
    By simpleRSACard = AppiumBy.iOSNsPredicateString("name == \"Simple RSA\" AND label == \"Simple RSA\" AND type == \"XCUIElementTypeButton\"");
    By navigationIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"BackArrow\"`][4]");
    By securityTitle = AppiumBy.accessibilityId("SECURITY");
    By liveLocationSharingText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Live Location / Emergency\"`]");
    By liveLocIcon = AppiumBy.iOSNsPredicateString("name == \"ErcContact2\"");
    By password = AppiumBy.iOSNsPredicateString("name == \"Password\" AND label == \"Password\" AND value == \"Password\"");
    By liveLocLabel = AppiumBy.iOSNsPredicateString("name == \"Live Location / Emergency\" AND label == \"Live Location / Emergency\" AND value == \"Live Location / Emergency\"");
    By timeFenceLabel = AppiumBy.iOSNsPredicateString("name == \"Time-fence\" AND label == \"Time-fence\" AND value == \"Time-fence\"");
    By passwordLabel = AppiumBy.iOSNsPredicateString("name == \"Password\" AND label == \"Password\" AND value == \"Password\"");
    By timeFenceIcon = AppiumBy.accessibilityId("TimeFence");
    By passwordIcon = AppiumBy.accessibilityId("UnlockIcon");
    By liveLocationTitle = AppiumBy.accessibilityId("LIVE LOCATION SHARING");
    By nameText = AppiumBy.accessibilityId("Name");
    By mobNumberText = AppiumBy.accessibilityId("Mobile Number");
    By editButton = AppiumBy.accessibilityId("Edit");
    By editContactHeader = AppiumBy.accessibilityId("Edit Contact");
    By contactIcon = AppiumBy.accessibilityId("PersonMongo");
    By contactCard = AppiumBy.iOSNsPredicateString("name == \"Avinash\" AND label == \"Avinash\" AND value == \"Avinash\"");
    By doneButton = AppiumBy.accessibilityId("Done");
    By newContactCard = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Deva\"`]");
    By nameField = AppiumBy.xpath("(//XCUIElementTypeTextField[@value=\"Deva\"])[2]");
    By nameToastMessage = AppiumBy.accessibilityId("name must be between 3 and 250 characters.");
    By letterToastMessage = AppiumBy.accessibilityId("name must contain only letters.");
    By mobileNumberField = AppiumBy.xpath("//XCUIElementTypeApplication[@name=\"Simple Connect\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeTextField[2]");
    By invalidNumberToastMessage = AppiumBy.accessibilityId("phone must be a valid phone number.");
    By noteText = AppiumBy.accessibilityId("Note: This contact will be used for sending emergency updates and the scooter’s live location when triggered.");
    By learnHowLink = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Learn how it works\"`]");
    By locationSharingTitle = AppiumBy.accessibilityId("Manual Live location sharing");
    By holdReverseText = AppiumBy.accessibilityId("Hold reverse(R) for 3 seconds to share");
    By shareText = AppiumBy.accessibilityId("You can also share from scooter settings");
    By infoText = AppiumBy.accessibilityId("Share your scooter’s live location with your emergency contact for an hour. You can stop sharing anytime from the scooter.");
    By note2Text = AppiumBy.accessibilityId("Not available in Incognito mode");





































    public boolean isMyGarageIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageIcon)).isDisplayed();
    }
    public void tapMyGarageIcon(){
        driver.findElement(myGarageIcon).click();
    }

    public boolean isMyGarageTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myGarageText)).isDisplayed();
    }
    public boolean isBackArrowDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(backArrow)).isDisplayed();
    }
    public void tapBackIcon(){
        driver.findElement(backArrow).click();
    }

//  public boolean isScooterManualIconDisplayed(){
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterManual)).isDisplayed();
//    }
    public boolean isVehicleNameDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleNameText)).isDisplayed();
    }
    public boolean isModelNameDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modelName)).isDisplayed();
    }
    public boolean isVariantDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(variantText)).isDisplayed();
    }
    public boolean isVehicleRegistrationNumberDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(registrationNumber)).isDisplayed();

    }
    public boolean areNumberOfVehiclesDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleNumbers)).isDisplayed();
    }
    public boolean isCountryCodeDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(countryCode)).isDisplayed();
    }

    public void swipeLeft() {

        int width = driver.manage().window().getSize().width;
        int height = driver.manage().window().getSize().height;

        int startX = (int) (width * 0.8);
        int endX   = (int) (width * 0.2);
        int y      = height / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
    public void swipeRight() {

        int width = driver.manage().window().getSize().width;
        int height = driver.manage().window().getSize().height;

        int startX = (int) (width * 0.2);  // left side
        int endX   = (int) (width * 0.8);  // right side
        int y      = height / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
    public boolean isSwipeToTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(swipeToText)).isDisplayed();
    }
    public void tapSetAsPrimary(){
        driver.findElement(setAsPrimary).click();
    }
    public boolean isUpdateTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(updateText)).isDisplayed();
    }
    public boolean isCancelButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cancelButton)).isDisplayed();
    }
    public boolean isCloseButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(updateBottomSheetClose)).isDisplayed();
    }
    public void tapCancelButton(){
        driver.findElement(cancelButton).click();
    }
    public void tapCloseIcon(){
        driver.findElement(updateBottomSheetClose).click();
    }
    public void tapConfirmButton(){
        driver.findElement(confirmButton).click();
    }
    public boolean isPrimaryTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(primaryText)).isDisplayed();

    }
    // Get current vehicle name
    public String getVehicleName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleNameText)).getText();
    }

    // Select vehicle as primary
    public void selectPrimaryVehicle() {
        driver.findElement(
                AppiumBy.iOSNsPredicateString("label CONTAINS 'Primary'")
        ).click();
    }
    public boolean isAirstickLabelDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(airstickLabel)).isDisplayed();
    }
    public boolean isTpmsFrontValueDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tpmsFrontValue)).isDisplayed();
    }
    public boolean isTpmsRearValueDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tpmsRearValue)).isDisplayed();
    }
    public boolean isCheckMarkIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkMarkIcon)).isDisplayed();
    }
    public boolean isFrontTPMSUnitDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(frontUnit)).isDisplayed();
    }
    public boolean isRearTPMSUnitDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rearUnit)).isDisplayed();
    }
    public boolean isFrontLabelDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(frontText)).isDisplayed();
    }
    public boolean isRearLabelDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rearText)).isDisplayed();
    }
    public void tapAirstickCard(){
        driver.findElement(airstickLabel).click();
    }
    public boolean isSupportIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(supportIcon)).isDisplayed();
    }
    public void tapSupportIcon(){
        driver.findElement(supportIcon).click();
    }
    public boolean isAirstickNavigationIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(airstickNavigationIcon)).isDisplayed();
    }
    public void tapNavigationIcon(){
        driver.findElement(airstickNavigationIcon).click();
    }
    public boolean isOptimalTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(optimalText)).isDisplayed();
    }
    public boolean areAll3CardsDisplayed(){
        boolean optimumCard = wait.until(ExpectedConditions.visibilityOfElementLocated(optimumText)).isDisplayed();
        boolean lowHighCard = wait.until(ExpectedConditions.visibilityOfElementLocated(lowHighText)).isDisplayed();
        boolean criticalCard = wait.until(ExpectedConditions.visibilityOfElementLocated(criticalText)).isDisplayed();

        return optimumCard && lowHighCard && criticalCard;
    }
    public boolean areAll3IconsDisplayed(){
        boolean optimumIconInCard = wait.until(ExpectedConditions.visibilityOfElementLocated(optimumIcon)).isDisplayed();
        boolean lowHighIconInCard = wait.until(ExpectedConditions.visibilityOfElementLocated(lowHighIcon)).isDisplayed();
        boolean criticalIconInCard = wait.until(ExpectedConditions.visibilityOfElementLocated(criticalIcon)).isDisplayed();

        return optimumIconInCard && lowHighIconInCard && criticalIconInCard ;
    }
    public boolean areBothTheLabelsAreDisplayed(){
        boolean ladenText = wait.until(ExpectedConditions.visibilityOfElementLocated(ladenLabel)).isDisplayed();
        boolean unladenText = wait.until(ExpectedConditions.visibilityOfElementLocated(unladenLabel)).isDisplayed();

        return ladenText && unladenText;
    }
    public boolean areBothTheIconsDisplayed(){
        boolean iconLaden = wait.until(ExpectedConditions.visibilityOfElementLocated(ladenIcon)).isDisplayed();
        boolean iconUnladen = wait.until(ExpectedConditions.visibilityOfElementLocated(unladenIcon)).isDisplayed();

        return iconLaden && iconUnladen;
    }
    public boolean isLadenOptimumTPMSDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ladenOptimumTPMS)).isDisplayed();
    }
    public boolean isUnladenOptimumTPMSDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(unladenOptimumTPMS)).isDisplayed();
    }
    public boolean isFooterTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(footerText)).isDisplayed();
    }
    public boolean isBootspaceLabelDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bootspaceLabel)).isDisplayed();
    }
    public boolean areAll3DocCardsDisplayed(){
        boolean cardDL = wait.until(ExpectedConditions.visibilityOfElementLocated(dlCard)).isDisplayed();
        boolean cardIC = wait.until(ExpectedConditions.visibilityOfElementLocated(icCard)).isDisplayed();
        boolean cardRC = wait.until(ExpectedConditions.visibilityOfElementLocated(rcCard)).isDisplayed();

        return cardDL && cardIC && cardRC;
    }
    public boolean areAll3DocIconDisplayed(){
        boolean dlIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(iconDL)).isDisplayed();
        boolean icIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(iconInsurance)).isDisplayed();
        boolean rcIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(iconRC)).isDisplayed();

        return dlIcon && icIcon && rcIcon;
    }
    public boolean isDLTextDisplayed(){
        boolean textDriving =  wait.until(ExpectedConditions.visibilityOfElementLocated(drivingText)).isDisplayed();
        boolean textLicense =  wait.until(ExpectedConditions.visibilityOfElementLocated(licenseText)).isDisplayed();

        return textDriving && textLicense;
    }
    public boolean isICTextDisplayed(){
        boolean textInsurance = wait.until(ExpectedConditions.visibilityOfElementLocated(insuranceText)).isDisplayed();
        boolean textCertificate = wait.until(ExpectedConditions.visibilityOfElementLocated(certificateText)).isDisplayed();

        return  textInsurance && textCertificate;
    }
    public boolean isRCTextDisplayed(){
        boolean textRegistration = wait.until(ExpectedConditions.visibilityOfElementLocated(registrationText)).isDisplayed();
        boolean textCertificate = wait.until(ExpectedConditions.visibilityOfElementLocated(certificateText)).isDisplayed();

        return textRegistration && textCertificate;
    }
    private boolean isVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    private void scrollDownOnce() {
        Dimension size = driver.manage().window().getSize();

        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.76);
        int endY = (int) (size.getHeight() * 0.64);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(400), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }
    public void scrollToDocumentSection() {
        for (int i = 0; i < 2; i++) {
            if (isVisible(subscriptionLabel)) {
                return;
            }
            scrollDownOnce();
        }
    }
    public void scrollToSubscriptionsSection(){
        for(int i = 0 ; i <2 ; i++){
            if(isVisible(subscriptionLabel))
                return;
        }
        scrollDownOnce();
    }

    public void scrollToSecuritySection(){
        for(int i = 0 ; i <2 ; i++){
            if(isVisible(password))
                return;
        }
        scrollDownOnce();
    }

    public void tapDLCard(){
        driver.findElement(iconDL).click();
    }
    public void tapICCard() throws InterruptedException {
        Thread.sleep(3000);
        driver.findElement(insuranceText).click();
    }
    public void tapRCCard(){
        driver.findElement(registrationText).click();
    }
    public boolean isSubscriptionLabelDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionLabel)).isDisplayed();
    }
    public boolean isSimpleRSACardDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(simpleRSACard)).isDisplayed();
    }
    public boolean isNavigationIconDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navigationIcon)).isDisplayed();
    }
    public void tapRSACard(){
        scrollToSecuritySection();
        driver.findElement(simpleRSACard).click();
    }
    public boolean isSecurityTitleDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(securityTitle)).isDisplayed();
    }
    public boolean isLiveLocIconDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(liveLocIcon)).isDisplayed();
    }
    public boolean isLiveLocCardDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(liveLocLabel)).isDisplayed();
    }
    public boolean isTimeFenceIconDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceIcon)).isDisplayed();
    }
    public boolean isTimeFenceLabelDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(timeFenceLabel)).isDisplayed();
    }
    public boolean isPasswordIconDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordIcon)).isDisplayed();
    }
    public boolean isPasswordCardDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordLabel)).isDisplayed();
    }
    public boolean isLiveLocationSharingTitleDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(liveLocationTitle)).isDisplayed();
    }
    public void tapLiveLocCard(){
        scrollToSecuritySection();
        driver.findElement(liveLocLabel).click();
    }
    public void tapPasswordCard(){
        driver.findElement(passwordLabel).click();
    }
    public boolean isNameLabelDisplayed(){
        scrollToSecuritySection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nameText)).isDisplayed();
    }
    public boolean isMobileNumberLabelDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mobNumberText)).isDisplayed();
    }
    public boolean isEditButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editButton)).isDisplayed();
    }
    public void tapEditButton(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(editButton)).click();
    }
    public boolean isEditContactTitleDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editContactHeader)).isDisplayed();
    }
    public boolean isContactIconVisible(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(contactIcon)).isDisplayed();
    }
    public void tapContactIcon(){
        driver.findElement(contactIcon).click();
    }

    public void tapOnContactCard(){
        driver.findElement(contactCard).click();
    }
    public void tapDoneButton(){
        driver.findElement(doneButton).click();
    }
    public void tapNewContactCard(){
        driver.findElement(newContactCard).click();
    }
    public void tapNameField(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).click();
    }
    public void nameFieldInput() {
        WebElement field = (WebElement) wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameField)
        );

        field.click();
        field.clear();
        field.sendKeys("De");
    }
    public void isToastMessagePresent(){
        String toastText = wait.until(ExpectedConditions.visibilityOfElementLocated(nameToastMessage)).getText();
        System.out.println("Toast message: " + toastText);
    }
    public void isToastMessageDisplayed(){
        String toastText = wait.until(ExpectedConditions.visibilityOfElementLocated(letterToastMessage)).getText();
        System.out.println("Toast message: " + toastText);
    }
    public void nameFieldInputNumbers() {
        WebElement field = (WebElement) wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameField)
        );

        field.click();
        field.clear();
        field.sendKeys("12345");
    }
    public void nameFieldWithoutAName() {
        WebElement field = (WebElement) wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameField)
        );

        field.click();
        field.clear();
    }
    public void isDoneButtonDisabled(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(doneButton)).isEnabled();
    }
    public void mobileNumberFieldWithLessChars() {
        WebElement field = (WebElement) wait.until(
                ExpectedConditions.visibilityOfElementLocated(mobileNumberField)
        );

        field.click();
        field.clear();
        field.click();
        field.sendKeys(ConfigReader.get("invalid.less.phone"));
    }
    public void mobileNumberFieldStartingWith2() {
        WebElement field = (WebElement) wait.until(
                ExpectedConditions.visibilityOfElementLocated(mobileNumberField)
        );

        field.click();
        field.clear();
        field.click();
        field.sendKeys(ConfigReader.get("invalid.starts.with.two.phone"));
    }
    public void isInvalidNumberToastMessageDisplayed(){
        String toastText = wait.until(ExpectedConditions.visibilityOfElementLocated(invalidNumberToastMessage)).getText();
        System.out.println("Toast message: " + toastText);
    }
    public void isNoteDisplayed(){
        String note =  wait.until(ExpectedConditions.visibilityOfElementLocated(noteText)).getText();
        System.out.println("Note : " +note);
    }
    public boolean isLearnHowItWorksVisible(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(learnHowLink)).isDisplayed();
    }
    public void tapLearnHowLink(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(learnHowLink)).click();
    }
    public boolean isManualLiveLocationTitleDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locationSharingTitle)).isDisplayed();
    }
    public void isHoldTextDisplayed(){
        String holdText = wait.until(ExpectedConditions.visibilityOfElementLocated(holdReverseText)).getText();
        System.out.println("Text: " + holdText);
    }
    public void isShareTextDisplayed(){
        String youCanShareText = wait.until(ExpectedConditions.visibilityOfElementLocated(shareText)).getText();
        System.out.println("Text: " + youCanShareText);
    }
    public void isInfoTextDisplayed(){
        String textInfo = wait.until(ExpectedConditions.visibilityOfElementLocated(infoText)).getText();
        System.out.println("Info text: " + textInfo);
    }
    public void isNote2Displayed(){
        String noteText = wait.until(ExpectedConditions.visibilityOfElementLocated(note2Text)).getText();
        System.out.println("Note: " + noteText);
    }









}
