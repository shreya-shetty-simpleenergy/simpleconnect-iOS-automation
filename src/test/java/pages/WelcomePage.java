package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;

public class WelcomePage {

    IOSDriver driver;

    public WelcomePage(IOSDriver driver) {
        this.driver = driver;
    }

    By welcomeMessage = AppiumBy.iOSNsPredicateString("label CONTAINS 'Welcome'");
    By simpleLogoTop = AppiumBy.accessibilityId("SimpleLogoTop");
    By profilePicture = AppiumBy.accessibilityId("ProfilePicture");
    By infoTextTakeAction = AppiumBy.iOSNsPredicateString("label CONTAINS 'Take complete action'");
    By infoTextShareLocation = AppiumBy.iOSNsPredicateString("label CONTAINS 'Share location'");
    By getStartedButton = AppiumBy.accessibilityId("Get Started");

    public boolean isLoaded() {
        return !driver.findElements(welcomeMessage).isEmpty() && driver.findElement(welcomeMessage).isDisplayed();
    }

    public String getWelcomeText() {
        return driver.findElement(welcomeMessage).getText();
    }

    public boolean isSimpleLogoDisplayed() {
        return driver.findElement(simpleLogoTop).isDisplayed();
    }

    public boolean isProfilePictureDisplayed() {
        return driver.findElement(profilePicture).isDisplayed();
    }

    public boolean isTakeActionTextDisplayed() {
        return driver.findElement(infoTextTakeAction).isDisplayed();
    }

    public boolean isShareLocationTextDisplayed() {
        return driver.findElement(infoTextShareLocation).isDisplayed();
    }

    public boolean isGetStartedVisible() {
        return driver.findElement(getStartedButton).isDisplayed();
    }

    public void tapGetStarted() {
        driver.findElement(getStartedButton).click();
    }
}
