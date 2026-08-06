package pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class ChargingHistoryPage {

    IOSDriver driver;
    WebDriverWait wait;

    public ChargingHistoryPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By socValue = AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@name,'%')]");
    By chargingHistory = AppiumBy.xpath("(//XCUIElementTypeButton[@name=\"Charging history\"])[2]");
    By batteryText = AppiumBy.accessibilityId("BATTERY");
    By backArrow = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"BackArrowWhite\"`]");
    By lastChargedBatteryPercentage = AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@name,'%')]");
    By lastChargedText = AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@name,'Last charged')]");
    By usingBy = AppiumBy.accessibilityId("Using by Normal charging.");
    By last24h = AppiumBy.accessibilityId("Last 24h");
    By weekText = AppiumBy.accessibilityId("Week");
    By monthText = AppiumBy.accessibilityId("Month");
    By combinedBatteryText = AppiumBy.accessibilityId("Combined Battery");
    By levelText = AppiumBy.accessibilityId("Level & Charging");
    By chargingActivityText = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name CONTAINS 'Charging'");
    By last7DaysText = AppiumBy.accessibilityId("Last 7 days");
    By infoIcon = AppiumBy.accessibilityId("InfoIcon");
    By infoText = AppiumBy.accessibilityId("Displays charge sessions lasting over 30 minutes.");
    By chargingOptionsButton = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"Charging Options\"`]");
    By chargingOptionIcon = AppiumBy.accessibilityId("ChargingEnergy");
    By rightArrow = AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"BackArrowWhite\"])[1]");
    By chargingOptionTitle = AppiumBy.accessibilityId("CHARGING OPTIONS");
    By chargingOptionBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By normalChargingText = AppiumBy.accessibilityId("Normal Charging");
    By smartChargingText = AppiumBy.accessibilityId("Smart Charging");
    By chargingLimitText = AppiumBy.accessibilityId("Charging Limit");
    By cardsNavigationIcon = AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"BackArrowWhite\"])[3]");
    By fullCapacityTag = AppiumBy.accessibilityId("Full capacity");
    By overnightSmartTag = AppiumBy.accessibilityId("Overnight Smart");
    By longevityTag = AppiumBy.accessibilityId("Longevity");
    By cardSubtitle1 = AppiumBy.accessibilityId("Full charge in 3.5 hours for when you are low on time.");
    By cardSubtitle2 = AppiumBy.accessibilityId("This battery gets fully charged between 6:00 PM and 1:00 AM.");
    By cardSubtitle3 = AppiumBy.accessibilityId("Charges steadily moves from 0%-80%, then slows down.");
    By normalChargingImage = AppiumBy.accessibilityId("RapidCharging1");
    By smartChargingImage = AppiumBy.accessibilityId("SmartCharging1");
    By chargingLimitImage = AppiumBy.accessibilityId("ChargingLimit1");
    By normalChargingTitle = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Normal Charging\"])[2]");
    By closeCardsBottomSheet = AppiumBy.xpath("(//XCUIElementTypeButton[@name=\"CloseX\"])[2]");
    By fullCapacityTagInBottomSheet = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name CONTAINS 'Full'");
    By enablesText = AppiumBy.accessibilityId("Enables 100% charge while optimizing charging speed and battery health.");
    By goToText = AppiumBy.accessibilityId("Your go-to charging mode for your daily top-ups and everyday use.");
    By gotItButton = AppiumBy.accessibilityId("Got it");
    By optimizedText = AppiumBy.accessibilityId("Optimizes battery health when plugged in overnight, ensuring the vehicle is fully charged in the morning.");
    By smartChargingTitle = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Smart Charging\"])[2]");
    By overnightSmartTagInBottomSheet = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name CONTAINS 'Overnight'");
    By chargingLimitTitle = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Charging Limit\"])[2]");
    By longevityTagInBottomSheet = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name CONTAINS 'Longevity'");
    By maximiseText = AppiumBy.accessibilityId("Maximises battery health by keeping the charging limit at 80%.");
    By chargesText = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Charges steadily moves from 0%-80%, then slows down.\"])[2]");
    By tipsText = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"Tips to Maximize Battery\n" +
            "Lifespan\"]");
    By tipsIcon = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"Tips to Maximize Battery\n" +
            "Lifespan\"]/preceding-sibling::XCUIElementTypeImage[1]");
    By viewTipsButton = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"View Tips\"]");
    By tipsTitleBottomSheet = AppiumBy.accessibilityId("Tips to Maximize Battery Lifespan");
    By tipsIconBottomSheet = AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"WelcomeLights\"])[2]");
    By batteryUsageText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Battery Usage & Preservation\"`]");
    By batteryUsageIcon = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"Battery Usage & Preservation\"]/preceding-sibling::XCUIElementTypeImage[1]");
    By chargingGuidelinesText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Charging Guidelines\"`]");
    By chargingGuideIcon = AppiumBy.accessibilityId("ChargerUnpluged");
    By maintenanceText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Maintenance & Care\"`]");
    By maintenanceIcon = AppiumBy.accessibilityId("ServiceDone");
    By safetyText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Safety Precautions\"`]");
    By safetyIcon = AppiumBy.accessibilityId("TickIconWithShape");
    By dropDownUp = AppiumBy.xpath(
            "//XCUIElementTypeOther[.//XCUIElementTypeStaticText[@name='Battery Usage & Preservation']]//XCUIElementTypeImage[@name='chevron.up']");
    By dropDownDown = AppiumBy.xpath(
            "//XCUIElementTypeOther[.//XCUIElementTypeStaticText[@name='Battery Usage & Preservation']]//XCUIElementTypeImage[@name='chevron.down']");
    By closeIcon = AppiumBy.accessibilityId("CloseX");
    By chargingScrollView = AppiumBy.className("XCUIElementTypeScrollView");
    By batteryUsageDetailText = AppiumBy.accessibilityId("Vacation Mode: Activate Shutdown Mode if the scooter is idle for a few days.");
    By numberedTip1 = AppiumBy.accessibilityId("1.");
    By numberedTip2 = AppiumBy.accessibilityId("2.");
    By numberedTip3 = AppiumBy.accessibilityId("3.");
    By numberedTip4 = AppiumBy.accessibilityId("4.");
    By chargingSessionsTitle = AppiumBy.accessibilityId("CHARGING SESSIONS");
    By filterButton = AppiumBy.accessibilityId("Filter");
    By filterIcon = AppiumBy.accessibilityId("FilterIcon");
    By dropDownIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"BackArrowWhite\"`][2]");
    By resetButton = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Reset\"`]");
    By filterByText = AppiumBy.accessibilityId("Filter by");
    By monthLabel = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Month\"`]");
    By chargerLabel = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Month\"`]");
    By monthCards = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'April' OR name == 'March' OR name == 'February'`]");
    By chargerTypes = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'Fast' OR name == 'Normal' OR name == 'Optimised' OR name == 'Limit'`]");
    By chargerTypeIcons = AppiumBy.xpath("//XCUIElementTypeStaticText[@name='Charger']/following-sibling::XCUIElementTypeScrollView[1]//XCUIElementTypeImage[@name='ChargingIcon']");
    By aprilOption = AppiumBy.accessibilityId("April");
    By marchOption = AppiumBy.accessibilityId("March");
    By februaryOption = AppiumBy.accessibilityId("February");
    By fastOption = AppiumBy.accessibilityId("Fast");
    By normalOption = AppiumBy.accessibilityId("Normal");
    By optimisedOption = AppiumBy.accessibilityId("Optimised");
    By limitOption = AppiumBy.accessibilityId("Limit");











    public void tapSocValue() {
        driver.findElement(socValue).click();
    }

    public boolean isChargingHistoryButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingHistory)).isDisplayed();
    }

    public void tapChargingHistory() {
        driver.findElement(chargingHistory).click();
    }

    public boolean isBatteryTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryText)).isDisplayed();
    }

    public boolean isBackButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(backArrow)).isDisplayed();
    }

    public void tapBackButton() {
        driver.findElement(backArrow).click();
    }

    public boolean isLastChargedBatteryPercentageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lastChargedBatteryPercentage)).isDisplayed();
    }

    public String getLastChargedBatteryPercentage() {
        return driver.findElement(lastChargedBatteryPercentage).getText();
    }

    public boolean isLastChargedTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lastChargedText)).isDisplayed();
    }

    public String getLastChargedText() {
        return driver.findElement(lastChargedText).getText();
    }

    public boolean isUsingByDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usingBy)).isDisplayed();
    }

    public String getUsingByText() {
        return driver.findElement(usingBy).getText();
    }

    public boolean is24hOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(last24h)).isDisplayed();
    }

    public boolean isWeekOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(weekText)).isDisplayed();
    }

    public boolean isMonthOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(monthText)).isDisplayed();
    }
    public boolean isCombinedBatteryTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(combinedBatteryText)).isDisplayed();
    }
    public boolean isLevelAndChargingTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(levelText)).isDisplayed();
    }
    public boolean isChargingActivityTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//XCUIElementTypeStaticText[contains(@name,'Charging')]")
        )).isDisplayed();
    }

    public boolean isLast7DaysDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(last7DaysText)).isDisplayed();
    }
    public void tapWeekOption() {
        driver.findElement(weekText).click();
    }
    public boolean isInfoIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(infoIcon)).isDisplayed();
    }
    public boolean isInfoTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(infoText)).isDisplayed();
    }
    public boolean isChargingOptionsButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingOptionsButton)).isDisplayed();
    }
    public boolean isChargingOptionIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingOptionIcon)).isDisplayed();
    }
    public boolean isRightArrowDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rightArrow)).isDisplayed();
    }
    public void tapChargingOption() {
        driver.findElement(chargingOptionsButton).click();
    }
    public void tapRightArrow() {
        driver.findElement(rightArrow).click();
    }
    public boolean isChargingOptionsTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingOptionTitle)).isDisplayed();
    }
    public String getChargingOptionsTitle() {
        return driver.findElement(chargingOptionTitle).getText();
    }
    public void tapBottomSheetClose() {
        driver.findElement(chargingOptionBottomSheetClose).click();
    }
    public boolean isNormalChargingTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(normalChargingText)).isDisplayed();
    }
    public boolean isSmartChargingTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(smartChargingText)).isDisplayed();
    }
    public boolean isChargingLimitTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingLimitText)).isDisplayed();
    }
    public boolean isNavigationIconDisplayed(){
        boolean normalChargingRightArrow = wait.until(ExpectedConditions.visibilityOfElementLocated(cardsNavigationIcon)).isDisplayed();
        boolean smartChargingRightArrow = wait.until(ExpectedConditions.visibilityOfElementLocated(cardsNavigationIcon)).isDisplayed();
        boolean chargingLimitRightArrow = wait.until(ExpectedConditions.visibilityOfElementLocated(cardsNavigationIcon)).isDisplayed();

        return normalChargingRightArrow && smartChargingRightArrow && chargingLimitRightArrow;

    }
    public boolean areTagsDisplayed() {
        boolean fullCapacity = wait.until(ExpectedConditions.visibilityOfElementLocated(fullCapacityTag)).isDisplayed();
        boolean overnightSmart = wait.until(ExpectedConditions.visibilityOfElementLocated(overnightSmartTag)).isDisplayed();
        boolean longevity = wait.until(ExpectedConditions.visibilityOfElementLocated(longevityTag)).isDisplayed();

        return fullCapacity && overnightSmart && longevity;
    }
    public void printTagsText() {
        System.out.println(driver.findElement(fullCapacityTag).getText());
        System.out.println(driver.findElement(overnightSmartTag).getText());
        System.out.println(driver.findElement(longevityTag).getText());
    }

    public boolean areSubtitlesDisplayed(){
        boolean normalChargingDescText = wait.until(ExpectedConditions.visibilityOfElementLocated(cardSubtitle1)).isDisplayed();
        boolean smartChargingDescText = wait.until(ExpectedConditions.visibilityOfElementLocated(cardSubtitle2)).isDisplayed();
        boolean chargingLimitDescText = wait.until(ExpectedConditions.visibilityOfElementLocated(cardSubtitle3)).isDisplayed();

        return normalChargingDescText && smartChargingDescText && chargingLimitDescText;

    }
    public boolean areAll3ImagesDisplayed(){
        boolean image1 = wait.until(ExpectedConditions.visibilityOfElementLocated(normalChargingImage)).isDisplayed();
        boolean image2 = wait.until(ExpectedConditions.visibilityOfElementLocated(smartChargingImage)).isDisplayed();
        boolean image3 = wait.until(ExpectedConditions.visibilityOfElementLocated(chargingLimitImage)).isDisplayed();

        return image1 && image2 && image3;
    }
    public void tapNormalChargingCard(){
        driver.findElement(normalChargingText).click();
    }
    public void tapSmartChargingCard(){
        driver.findElement(smartChargingText).click();
    }
    public void tapChargingLimitCard(){
        driver.findElement(chargingLimitImage).click();
    }

    public boolean isNormalChargingTitleDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(normalChargingTitle)).isDisplayed();
    }
    public void tapCloseIcon(){
        if (isVisible(closeIcon)) {
            wait.until(ExpectedConditions.elementToBeClickable(closeIcon)).click();
            return;
        }
        wait.until(ExpectedConditions.elementToBeClickable(closeCardsBottomSheet)).click();
    }
    public boolean isFullCapacityTagDisplayedInBottomSheet(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fullCapacityTagInBottomSheet)).isDisplayed();
    }
    public boolean isEnablesTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(enablesText)).isDisplayed();
    }
    public boolean isGoToTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(goToText)).isDisplayed();
    }
    public boolean isGotItButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(gotItButton)).isDisplayed();
    }
    public void tapGotItButton(){
        driver.findElement(gotItButton).click();
    }
    public boolean isSmartChargingTitleDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(smartChargingTitle)).isDisplayed();
    }
    public boolean isOvernightTagDisplayedInBottomSheet(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(overnightSmartTagInBottomSheet)).isDisplayed();
    }
    public boolean isOptimizedTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(optimizedText)).isDisplayed();
    }
    public boolean isChargingLimitTitleDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingLimitTitle)).isDisplayed();
    }
    public boolean isLongevityTagDisplayedInBottomSheet(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(longevityTagInBottomSheet)).isDisplayed();
    }
    public boolean isMaximisesTextDisplayedInBottomSheet(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(maximiseText)).isDisplayed();
    }
    public boolean isChargesTextDisplayedInBottomSheet(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargesText)).isDisplayed();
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


//    private void scrollUntilVisible(By locator, int maxScrolls) {
//        for (int i = 0; i < maxScrolls; i++) {
//            if (isVisible(locator)) {
//                return;
//            }
//            scrollDownOnce();
//        }
//    }
public void scrollToTipsSection() {
    for (int i = 0; i < 5; i++) {
        if (isVisible(viewTipsButton)) {
            return;
        }
        scrollDownOnce();
    }
}

    public boolean isTipsTitleDisplayed(){
        scrollToTipsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tipsText)).isDisplayed();
    }
    public boolean isTipsIconDisplayed(){
        scrollToTipsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tipsIcon)).isDisplayed();
    }
    public boolean isViewTipsButtonDisplayed(){
        scrollToTipsSection();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(viewTipsButton)).isDisplayed();
    }
    public void tapViewTipsButton(){
        driver.findElement(viewTipsButton).click();
    }
    public boolean isTipsTitleDisplayedInBottomSheet(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tipsTitleBottomSheet)).isDisplayed();
    }
    public boolean isTipsIconDisplayedInBottomSheet(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tipsIconBottomSheet)).isDisplayed();
    }
    public boolean isBatteryUsageTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryUsageText)).isDisplayed();
    }
    public boolean isBatteryUsageIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryUsageIcon)).isDisplayed();
    }
    public boolean isChargingGuidelinesTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingGuidelinesText)).isDisplayed();
    }
    public boolean isChargingGuideIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingGuideIcon)).isDisplayed();
    }
    public boolean isMaintenanceTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(maintenanceText)).isDisplayed();
    }
    public boolean isMaintenanceIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(maintenanceIcon)).isDisplayed();
    }
    public boolean isSafetyTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(safetyText)).isDisplayed();
    }
    public boolean isSafetyIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(safetyIcon)).isDisplayed();
    }

    public boolean areDropdownIconsDisplayed(){
        boolean batteryUsageDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownDown)).isDisplayed();
        boolean chargingGuideDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownDown)).isDisplayed();
        boolean maintenanceCareDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownDown)).isDisplayed();
        boolean safetyDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownDown)).isDisplayed();


        return batteryUsageDropdown && chargingGuideDropdown && maintenanceCareDropdown && safetyDropdown;

    }
    public void tapCloseIconInChargingOptionsBS(){
        driver.findElement(closeIcon).click();
    }
    public boolean isBatteryUsageSectionCollapsedByDefault() {
        boolean headerVisible = isVisible(batteryUsageText);
        boolean downArrowVisible = isVisible(dropDownDown);
        boolean upArrowVisible = isVisible(dropDownUp);

        System.out.println("Header visible: " + headerVisible);
        System.out.println("Down arrow visible: " + downArrowVisible);
        System.out.println("Up arrow visible: " + upArrowVisible);

        return headerVisible && downArrowVisible && !upArrowVisible;
    }
    public void tapBatteryUsageExpandIcon() {
        driver.findElement(dropDownDown).click();
    }

    public boolean isBatteryUsageExpanded() {
        return isVisible(batteryUsageDetailText);
    }
    public boolean areNumberedTipsDisplayed(){
        boolean firstPoint = wait.until(ExpectedConditions.visibilityOfElementLocated(numberedTip1)).isDisplayed();
        boolean secondPoint = wait.until(ExpectedConditions.visibilityOfElementLocated(numberedTip2)).isDisplayed();
        boolean thirdPoint = wait.until(ExpectedConditions.visibilityOfElementLocated(numberedTip3)).isDisplayed();
        boolean fourthPoint = wait.until(ExpectedConditions.visibilityOfElementLocated(numberedTip4)).isDisplayed();


        return firstPoint && secondPoint && thirdPoint && fourthPoint;

    }
    public void scrollToChargingSessions() {
        for (int i = 0; i < 6; i++) {
            if (isVisible(filterButton)) {
                return;
            }
            scrollDownOnce();
        }
    }
    public void isChargingSessionsTitleDisplayed(){
        scrollToChargingSessions();
        wait.until(ExpectedConditions.visibilityOfElementLocated(chargingSessionsTitle)).isDisplayed();
    }
    public void isFilterButtonDisplayed(){
        scrollToChargingSessions();
        wait.until(ExpectedConditions.visibilityOfElementLocated(filterButton)).isDisplayed();
    }
    public void isFilterIconDisplayed(){
        scrollToChargingSessions();
        wait.until(ExpectedConditions.visibilityOfElementLocated(filterIcon)).isDisplayed();
    }
    public void isDropdownIconDisplayed(){
        scrollToChargingSessions();
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownIcon)).isDisplayed();
    }
    public void tapFilterButton(){
        scrollToChargingSessions();
        driver.findElement(filterButton).click();
    }
    public void tapDropdownIcon(){
        driver.findElement(dropDownIcon).click();
    }
    public void isFilterByTextDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(filterByText)).isDisplayed();
    }
    public void isResetButtonDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(resetButton)).isDisplayed();
    }
    public void tapTipsBottomSheetClose(){
        driver.findElement(closeIcon).click();
    }
    public void isMonthsLabelDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(monthLabel)).isDisplayed();
    }
    public void isChargerLabelDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(chargerLabel)).isDisplayed();
    }
    public void are3MonthsCardDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(monthCards)).isDisplayed();
    }
    public void printMonthCards() {
        List<WebElement> months = driver.findElements(monthCards);

        for (WebElement month : months) {
            System.out.println("Month: " + month.getAttribute("name"));
        }
    }
    public void areChargerTypesDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(chargerTypes)).isDisplayed();
    }
    public void printChargerTypes() {
        List<WebElement> chargers = driver.findElements(chargerTypes);

        for (WebElement charger : chargers) {
            System.out.println("Charger Types: " + charger.getAttribute("name"));
        }
    }
    public boolean areChargerTypeIconsDisplayed() {
        List<WebElement> icons = driver.findElements(chargerTypeIcons);
        long visibleCount = icons.stream().filter(WebElement::isDisplayed).count();

        System.out.println("Visible charger icons: " + visibleCount);
        return visibleCount >= 3;
    }

    public void selectFilterOptions(){
        driver.findElement(aprilOption).click();
        driver.findElement(fastOption).click();
    }
    public boolean isAprilSelected() {
        return isElementHighlightedInGreen(aprilOption);
    }


    public boolean isFastSelected() {
        return isElementHighlightedInGreen(fastOption);
    }

    public void tapResetButton(){
        driver.findElement(resetButton).click();
    }
    public void tapAprilOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(aprilOption)).click();
    }

    private boolean isElementHighlightedInGreen(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Rectangle rect = element.getRect();

        try {
            byte[] screenshot = driver.getScreenshotAs(OutputType.BYTES);
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(screenshot));
            Dimension windowSize = driver.manage().window().getSize();

            double scaleX = (double) image.getWidth() / windowSize.getWidth();
            double scaleY = (double) image.getHeight() / windowSize.getHeight();

            int paddingX = 20;
            int paddingY = 12;

            int startX = Math.max((int) Math.round((rect.getX() - paddingX) * scaleX), 0);
            int startY = Math.max((int) Math.round((rect.getY() - paddingY) * scaleY), 0);
            int endX = Math.min((int) Math.round((rect.getX() + rect.getWidth() + paddingX) * scaleX), image.getWidth());
            int endY = Math.min((int) Math.round((rect.getY() + rect.getHeight() + paddingY) * scaleY), image.getHeight());

            int greenPixels = 0;

            for (int y = startY; y < endY; y++) {
                for (int x = startX; x < endX; x++) {
                    int rgb = image.getRGB(x, y);
                    int red = (rgb >> 16) & 0xFF;
                    int green = (rgb >> 8) & 0xFF;
                    int blue = rgb & 0xFF;

                    if (green > 110 && green > red + 20 && green > blue + 20) {
                        greenPixels++;
                    }
                }
            }

            System.out.println("Green pixel count: " + greenPixels);
            return greenPixels > 40;
        } catch (IOException e) {
            throw new RuntimeException("Unable to read screenshot for selected-state check", e);
        }
    }

    public void tapMarchOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(marchOption)).click();
    }

    public void tapFebruaryOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(februaryOption)).click();
    }
    public boolean isMarchSelected() {
        return isElementHighlightedInGreen(marchOption);
    }

    public boolean isFebruarySelected() {
        return isElementHighlightedInGreen(februaryOption);
    }
    public void tapFastOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fastOption)).click();
    }

    public void tapNormalOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(normalOption)).click();
    }

    public void tapOptimisedOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(optimisedOption)).click();
    }

    public void tapLimitOption() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(limitOption)).click();
    }
    public boolean isNormalSelected() {
        return isElementHighlightedInGreen(normalOption);
    }

    public boolean isOptimisedSelected() {
        return isElementHighlightedInGreen(optimisedOption);
    }

    public boolean isLimitSelected() {
        return isElementHighlightedInGreen(limitOption);
    }

    private void scrollDownChargingSessionsOnce() {
        Dimension size = driver.manage().window().getSize();

        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.90);
        int endY = (int) (size.getHeight() * 0.28);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(750), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));

        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    public List<WebElement> getVisibleChargingSessionTypes() {
        return driver.findElements(AppiumBy.xpath(
                "//XCUIElementTypeStaticText[@name='CHARGING SESSIONS']/following::XCUIElementTypeStaticText[@name='Normal' or @name='Fast' or @name='Optimised' or @name='Limit']"
        ));
    }
    public List<WebElement> getVisibleChargingSessionTimestamps() {
        return driver.findElements(AppiumBy.xpath(
                "//XCUIElementTypeStaticText[@name='CHARGING SESSIONS']/following::XCUIElementTypeStaticText[contains(@name,'Apr')]"
        ));
    }
    public boolean areOnlyNormalChargingSessionsDisplayed() {
        String previousFirstTimestamp = "";
        boolean checkedAtLeastOneSession = false;

        for (int i = 0; i < 6; i++) {
            List<WebElement> sessionTypes = getVisibleChargingSessionTypes();
            List<WebElement> timestamps = getVisibleChargingSessionTimestamps();
            boolean foundVisibleSession = false;
            String currentFirstTimestamp = "";

            for (WebElement timestamp : timestamps) {
                if (timestamp.isDisplayed()) {
                    currentFirstTimestamp = timestamp.getAttribute("name");
                    break;
                }
            }

            for (WebElement sessionType : sessionTypes) {
                if (!sessionType.isDisplayed()) {
                    continue;
                }
                foundVisibleSession = true;
                checkedAtLeastOneSession = true;
                String text = sessionType.getAttribute("name");
                System.out.println("Visible session type: " + text);

                if (!"Normal".equals(text)) {
                    return false;
                }
            }
            if (!foundVisibleSession) {
                return checkedAtLeastOneSession;
            }

            if (!previousFirstTimestamp.isEmpty() && previousFirstTimestamp.equals(currentFirstTimestamp)) {
                return true;
            }

            previousFirstTimestamp = currentFirstTimestamp;
            scrollDownChargingSessionsOnce();
        }
        return checkedAtLeastOneSession;
    }




























}
