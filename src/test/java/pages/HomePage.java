package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class HomePage {

    IOSDriver driver;
    WebDriverWait wait;

    public HomePage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By profilePicture = AppiumBy.accessibilityId("ProfilePlaceholder");
    By scooterName = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Pulse S'");
    By bluetoothIcon = AppiumBy.accessibilityId("BluetoothIcon");
    By bluetoothBottomSheet = AppiumBy.xpath("//XCUIElementTypeWindow/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther");
    By bluetoothBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By batteryIcon = AppiumBy.accessibilityId("ic_battery_15");
    By batteryPercentage = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"0%\"])[1]");
    By rightArrowIcon = AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"forwordArrow\"])[1]");
    By rangeValue = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label ENDSWITH 'km'");
    By batteryBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By ODOText = AppiumBy.accessibilityId("ODO - 0.0 km");
    By modeIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"EcoModeIcon\"`]");
    By modeText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Eco\"`]");
    By scooterImage = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"OneLXSide\"`]");
    By settingsIcon = AppiumBy.accessibilityId("SettingsIconFilled");
    By backArrow = AppiumBy.accessibilityId("BackArrowWhite");
//    By rideInsightsArrow = AppiumBy.accessibilityId("BackArrow");
    By pingIcon = AppiumBy.accessibilityId("PingMyScooterIconFilled");
    By pingBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By vehicleState = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Parked\"`]");
    By navigationButton = AppiumBy.accessibilityId("Parked, Find scooter");
    By vehicleLocNotFoundToast = AppiumBy.accessibilityId("Vehicle Location not found");
    By rideInsightsCard = AppiumBy.accessibilityId("RIDE INSIGHTS");
    By homeScrollView = AppiumBy.className("XCUIElementTypeScrollView");
    By rideInsightIcon = AppiumBy.accessibilityId("OldRideStatsIcon2");
    By rideStats = AppiumBy.accessibilityId("Riding Stats");
    By thirtyDaysText = AppiumBy.accessibilityId("Last 30 Days");
    By youSavedText = AppiumBy.accessibilityId("You Saved");
    By youSavedIcon = AppiumBy.accessibilityId("RupeeIcon");
    By youSavedValue = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"0\"`]");
    By co2SavedText = AppiumBy.accessibilityId("CO2 Saved");
    By batteryText = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"BATTERY\"]");
    By lastChargedText = AppiumBy.accessibilityId("last Charged to 0%");
    By chargingPercentage = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"0%\"`][2]");
    By chargingHistory = AppiumBy.accessibilityId("Charging history");
    By footerText = AppiumBy.accessibilityId("SimpleByDesign");
    By footerText2 = AppiumBy.accessibilityId("Uncomplicated intelligence.");
    By footerText3 = AppiumBy.accessibilityId("Simpleenergy Private Limited");
    By footerLogo = AppiumBy.accessibilityId(" ©");
    private final By socValue = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"home_battery_status_button\"`]");

    public String getVehicleName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterName)).getText();
    }
    public String getSOCValue() {

        WebElement soc = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(socValue));

        return soc.getAttribute("label");
    }
    public boolean isHomeScreenDisplayed() {

        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(socValue))
                .isDisplayed();
    }

    public boolean isProfilePictureDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(profilePicture)).isDisplayed();
    }

    public void tapProfilePicture() {
        wait.until(ExpectedConditions.elementToBeClickable(profilePicture)).click();
    }

    public boolean isScooterNameDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterName)).isDisplayed();
    }

    public boolean isLoaded() {
        return isProfilePictureDisplayed() && isScooterNameDisplayed();
    }

    public boolean isHomeHeaderVisible() {
        return isVisible(profilePicture) && isVisible(scooterName);
    }

    public boolean isAnyHomeContentVisible() {
        return isVisible(profilePicture)
                || isVisible(rideInsightsCard)
                || isVisible(rideInsightIcon)
                || isVisible(batteryText)
                || isVisible(lastChargedText)
                || isVisible(chargingPercentage)
                || isVisible(chargingHistory)
                || isVisible(footerText)
                || isVisible(footerText2)
                || isVisible(footerText3)
                || isVisible(footerLogo);
    }

    public boolean isBluetoothIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bluetoothIcon)).isDisplayed();
    }

    public void tapBluetoothIcon() {
        driver.findElement(bluetoothIcon).click();
    }

    public boolean isBluetoothBottomSheetDisplayed() {
        return driver.findElement(bluetoothBottomSheet).isDisplayed();
    }

    public void tapBluetoothBottomSheetClose() {
        driver.findElement(bluetoothBottomSheetClose).click();
    }

    public boolean isBatteryIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryIcon)).isDisplayed();
    }

    public boolean isBatteryPercentageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryPercentage)).isDisplayed();
    }

    public boolean isRightArrowIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rightArrowIcon)).isDisplayed();
    }

    public void tapRightArrowIcon() {
        driver.findElement(rightArrowIcon).click();
    }

    public boolean isRangeDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rangeValue)).isDisplayed();
    }

    public String getRangeValue() {
        return driver.findElement(rangeValue).getText();
    }

    public boolean isRangeUnitKmDisplayed() {
        return getRangeValue().trim().toLowerCase().endsWith("km");
    }

    public void tapBatteryBottomSheetClose() {
        driver.findElement(batteryBottomSheetClose).click();
    }

    public boolean isODOTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ODOText)).isDisplayed();
    }

    public boolean isODOValueDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ODOText)).isDisplayed();
    }

    public String getODOUnit() {
        return driver.findElement(ODOText).getText();
    }

    public boolean isODOUnitKmDisplayed() {
        return getODOUnit().trim().toLowerCase().endsWith("km");
    }

    public boolean isModeIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modeIcon)).isDisplayed();
    }

    public boolean isModeDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modeText)).isDisplayed();
    }

    public boolean isScooterImageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterImage)).isDisplayed();
    }

    public boolean isSettingIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(settingsIcon)).isDisplayed();
    }

    public void tapSettingsIcon() {
        driver.findElement(settingsIcon).click();
    }

//    public void tapGarageBackArrow() {
//        wait.until(ExpectedConditions.elementToBeClickable(garageBackArrow)).click();
//    }

    public boolean isPingIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pingIcon)).isDisplayed();
    }

    public void tapPingIcon() {
        driver.findElement(pingIcon).click();
    }

    public void tapPingBottomSheetClose() {
        driver.findElement(pingBottomSheetClose).click();
    }

    public boolean isVehicleStatusDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vehicleState)).isDisplayed();
    }

    public boolean isNavigationIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navigationButton)).isDisplayed();
    }

    public void tapNavigationIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(navigationButton)).click();
    }

    public String getVehicleLocationNotFoundToastMessage() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(vehicleLocNotFoundToast)).getText();
    }

    public boolean isVehicleLocationNotFoundToastDisplayed() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(vehicleLocNotFoundToast)).isDisplayed();
    }

    public boolean isRideInsightsCardDisplayed() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(rideInsightsCard)).isDisplayed();
    }

    private boolean isVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private void scrollDownOnce() {
        RemoteWebElement scrollView = (RemoteWebElement) driver.findElement(homeScrollView);
        Map<String, Object> params = Map.of(
                "elementId", scrollView.getId(),
                "direction", "down"
        );
        driver.executeScript("mobile: scroll", params);
    }

    private void scrollUntilVisible(By locator, int maxScrolls) {
        for (int i = 0; i < maxScrolls; i++) {
            if (isVisible(locator)) {
                return;
            }
            scrollDownOnce();
        }
    }

    public void scrollToRideInsightsSection() {
        scrollUntilVisible(rideInsightIcon, 1);
    }

    public void returnToHomeFromDetail() {
        driver.navigate().back();
        if (!isAnyHomeContentVisible()) {
            driver.navigate().back();
        }
    }

    public void scrollToBatterySection() {
        scrollUntilVisible(batteryText, 1);
    }
    public void scrollToChargingHistorySection(){
        scrollToBatterySection();
        scrollUntilVisible(chargingHistory, 1);
    }
    public void scrollToFooterSection(){
        scrollToChargingHistorySection();
        scrollUntilVisible(footerText, 1);
    }

    public boolean isRideStatsIconDisplayed(){
        scrollToRideInsightsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rideInsightIcon)).isDisplayed();
    }

    public boolean isRideStatsDisplayed(){
        scrollToRideInsightsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rideStats)).isDisplayed();

    }

    public boolean isLast30DaysTextDisplayed(){
        scrollToRideInsightsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(thirtyDaysText)).isDisplayed();
    }

//    public boolean isRideInsightsArrowDisplayed(){
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(rideInsightsArrow)).isDisplayed();
//    }

    public void tapRideStats(){
        scrollToRideInsightsSection();
        wait.until(ExpectedConditions.elementToBeClickable(rideStats)).click();
    }
    public boolean isYouSavedTextDisplayed(){
        scrollToRideInsightsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(youSavedText)).isDisplayed();
    }
    public boolean isRupeeIconDisplayed(){
        scrollToRideInsightsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(youSavedIcon)).isDisplayed();

    }
    public boolean isYouSavedValueDisplayed(){
        scrollToRideInsightsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(youSavedValue)).isDisplayed();

    }
    public void tapYouSaved(){
        scrollToRideInsightsSection();
        wait.until(ExpectedConditions.elementToBeClickable(youSavedText)).click();
    }
    public void tapBackArrow(){
        scrollToRideInsightsSection();
        wait.until(ExpectedConditions.elementToBeClickable(backArrow)).click();
    }
    public boolean isCO2SavedTextDisplayed(){
        scrollToRideInsightsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(co2SavedText)).isDisplayed();
    }
    public boolean isBatteryTextDisplayed(){
        scrollToChargingHistorySection();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(batteryText)).isDisplayed();
    }
    public boolean isLastChargedTextDisplayed(){
        scrollToChargingHistorySection();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lastChargedText)).isDisplayed();
    }
    public boolean isChargingPercentageDisplayed(){
        scrollToChargingHistorySection();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingPercentage)).isDisplayed();

    }
    public boolean isChargingHistoryButtonDisplayed(){
        scrollToChargingHistorySection();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(chargingHistory)).isDisplayed();

    }
    public void tapChargingHistory(){
//        scrollToFooterSection();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(chargingHistory)).click();
            scrollToFooterSection();

            WebElement button = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(chargingHistory)
            );

            Rectangle rect = button.getRect();
            Dimension screen = driver.manage().window().getSize();

            // If the button is too close to the bottom edge, scroll a little more
            if (rect.getY() + rect.getHeight() > screen.getHeight() - 90) {
                scrollDownOnce();
                button = wait.until(ExpectedConditions.visibilityOfElementLocated(chargingHistory));
                rect = button.getRect();
            }

            int tapX = rect.getX() + (rect.getWidth() / 2);
            int tapY = rect.getY() + (rect.getHeight() / 3); // upper half is safer than exact center

            driver.executeScript("mobile: tap", Map.of(
                    "x", tapX,
                    "y", tapY
            ));


    }

    public boolean isFooterTextDisplayed(){
        scrollToFooterSection();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(footerText)).isDisplayed();
    }

    public boolean isFooterText2Displayed(){
        scrollToFooterSection();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(footerText2)).isDisplayed();
    }

    public boolean isFooterText3Displayed(){
        scrollToFooterSection();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(footerText3)).isDisplayed();
    }

    public boolean isFooterLogoDisplayed(){
        scrollToFooterSection();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return shortWait.until(ExpectedConditions.visibilityOfElementLocated(footerLogo)).isDisplayed();
    }

}
