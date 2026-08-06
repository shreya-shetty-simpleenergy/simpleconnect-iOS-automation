package pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BatteryPage {

    IOSDriver driver;
    WebDriverWait wait;

    public BatteryPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By socValue = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"0%\"`][1]");
    By closeIcon = AppiumBy.accessibilityId("CloseX");
    By scooterImage = AppiumBy.accessibilityId("ChargingVehicleBg");
    By batteryText = AppiumBy.accessibilityId("Battery");
    By batteryPercentage = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"0%\"])[3]");
    By subTitleText = AppiumBy.accessibilityId("Current charge and estimated range synced with your scooter.");
    By modeText = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Eco\"])[2]");
    By modeIcon = AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"EcoModeIcon\"])[2]");
    By rangeValue =  AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"0km\"])[2]");
    By chargingHistory = AppiumBy.xpath("(//XCUIElementTypeButton[@name=\"Charging history\"])[2]");


    public boolean isSocValueDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(socValue)).isDisplayed();
    }


    public void tapSocValue(){
        driver.findElement(socValue).click();

    }
    public void tapCloseIcon(){
        driver.findElement(closeIcon).click();
    }
     public boolean isScooterImageDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterImage)).isDisplayed();
     }

     public boolean isBatteryTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryText)).isDisplayed();
     }

     public boolean isBatteryPercentageDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(batteryPercentage)).isDisplayed();
     }
     public boolean isSubtitleTextDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subTitleText)).isDisplayed();
     }
     public boolean isModeDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modeText)).isDisplayed();
     }
     public boolean isModeIconDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modeIcon)).isDisplayed();
     }
     public boolean isRangeDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rangeValue)).isDisplayed();
     }
    public String getRangeValue() {
        return driver.findElement(rangeValue).getText();
    }
    public boolean isRangeUnitKmDisplayed() {
        return getRangeValue().trim().toLowerCase().endsWith("km");
    }
     public boolean isChargingHistoryButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(chargingHistory)).isDisplayed();
     }
     public void tapChargingHistory(){
        driver.findElement(chargingHistory).click();
     }






}


