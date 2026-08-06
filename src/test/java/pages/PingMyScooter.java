package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class PingMyScooter {
    IOSDriver driver;
    WebDriverWait wait;

    public PingMyScooter(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By pingIcon = AppiumBy.accessibilityId("PingMyScooterIconFilled");
    By pingBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By pingTitleText = AppiumBy.accessibilityId("Ping My Scooter");
    By scooterIcon = AppiumBy.accessibilityId("PingMyScooterImage1");
    By signalTypeLabel = AppiumBy.accessibilityId("Select Signal Type");
    By selectedSignalType = AppiumBy.accessibilityId("Lights");
    By selectedSignalType2 = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"Volume2\"`]");
    By lightsOption = AppiumBy.accessibilityId("Lights");
    By hornOption = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name == 'Horn'");
    By hornIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"Volume2\"`]");
    By bothOption = AppiumBy.accessibilityId("Both");
    By signalTypeContainer = AppiumBy.xpath("//XCUIElementTypeStaticText[@name='Select Signal Type']/following-sibling::XCUIElementTypeOther[1]");
    By pingMyScooterButtonLabel = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Ping my scooter\"`]");
    By selectedPill = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`visible == 1`]");
    By findMyScooterText = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Find My Scooter\"`]");
    By findMyScooterButton = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"Find My Scooter\"`]");



    public boolean isLoaded() {
        return isPingIconDisplayed();
    }

    public boolean isPingIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pingIcon)).isDisplayed();
    }

    public void tapPingIcon() {
        driver.findElement(pingIcon).click();
    }

    public void tapPingBottomSheetClose() {
        driver.findElement(pingBottomSheetClose).click();
    }

    public boolean isPingTitleTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pingTitleText)).isDisplayed();
    }

    public boolean isScooterIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterIcon)).isDisplayed();
    }

    public boolean isSignalTypeLabelDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(signalTypeLabel)).isDisplayed();
    }

    public void openSignalTypeDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(selectedSignalType)).click();
    }

    public void openSignalType2Dropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(selectedSignalType2)).click();
    }

    public boolean arePingSignalOptionsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lightsOption)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(hornOption)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(bothOption)).isDisplayed();
    }

    public boolean isLightsOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("Lights"))).isDisplayed();
    }

//    public boolean isHornOptionDisplayed() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(
//                AppiumBy.accessibilityId("Horn"))).isDisplayed();
//    }

    public boolean isBothOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("Both"))).isDisplayed();
    }


    public void tapPingMyScooterButton() {
        WebElement buttonLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(pingMyScooterButtonLabel));
        Rectangle rect = buttonLabel.getRect();
        driver.executeScript("mobile: tap", Map.of(
                "x", rect.getX() + (rect.getWidth() / 2),
                "y", rect.getY() + (rect.getHeight() / 2)
        ));
    }

    public boolean isPingingLabelDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pingMyScooterButtonLabel)).isDisplayed();
    }


    public void tapHornOption() {
        WebElement horn = wait.until(ExpectedConditions.visibilityOfElementLocated(hornIcon));
        Rectangle rect = horn.getRect();

        int x = rect.getX() + (rect.getWidth() / 2);
        int y = rect.getY() + (rect.getHeight() / 2);

        driver.executeScript("mobile: tap", Map.of(
                "x", x,
                "y", y
        ));
    }

    public boolean isHornOptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(hornOption)).isDisplayed();
    }


    public boolean isHornOptionHighlighted() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(signalTypeContainer)).isDisplayed();
    }

    public boolean isFindMyScooterTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(findMyScooterText)).isDisplayed();
    }

    public void tapFindMyScooter(){
        driver.findElement(findMyScooterButton).click();
    }

















}
