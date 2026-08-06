package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;

public class UnsupportedUserPage {

    IOSDriver driver;

    public UnsupportedUserPage(IOSDriver driver) {
        this.driver = driver;
    }

    By scooterIcon = AppiumBy.accessibilityId("NoVehicleFoundIcon");
    By header = AppiumBy.accessibilityId("No Simple scooter linked to this number.");
    By description = AppiumBy.accessibilityId("Double-check the number and try again.");
    By dontOwnText = AppiumBy.accessibilityId("Don’t own a Simple scooter yet? Explore our models and find your perfect ride.");
    By visitWebsiteButton = AppiumBy.accessibilityId("Visit Website");
    By retryAgainButton = AppiumBy.accessibilityId("Retry Again");

    public boolean isScooterIconDisplayed() {
        return driver.findElement(scooterIcon).isDisplayed();
    }

    public boolean isHeaderDisplayed() {
        return driver.findElement(header).isDisplayed();
    }

    public boolean isDescriptionDisplayed() {
        return driver.findElement(description).isDisplayed();
    }

    public boolean isDontOwnTextDisplayed() {
        return driver.findElement(dontOwnText).isDisplayed();
    }

    public boolean isVisitWebsiteVisible() {
        return driver.findElement(visitWebsiteButton).isDisplayed();
    }

    public boolean isRetryAgainVisible() {
        return driver.findElement(retryAgainButton).isDisplayed();
    }

    public void tapVisitWebsite() {
        driver.findElement(visitWebsiteButton).click();
    }

    public void tapRetryAgain() {
        driver.findElement(retryAgainButton).click();
    }
}
