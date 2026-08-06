package utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DriverActions {

    protected final IOSDriver driver;
    protected final WebDriverWait wait;

    public DriverActions(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("defaultWaitSeconds", 20)));
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
    }

    protected boolean isEnabled(By locator) {
        try {
            return waitForVisible(locator).isEnabled();
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
    }

    protected void tap(By locator) {
        waitForClickable(locator).click();
    }

    protected void type(By locator, String value) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String text(By locator) {
        return waitForVisible(locator).getText();
    }

    protected List<WebElement> visibleElements(By locator) {
        waitForVisible(locator);
        return driver.findElements(locator);
    }

    protected void clearAndTypeDigitBoxes(By locator, String value) {
        List<WebElement> boxes = visibleElements(locator);
        for (WebElement box : boxes) {
            box.clear();
        }
        for (int index = 0; index < value.length() && index < boxes.size(); index++) {
            boxes.get(index).sendKeys(String.valueOf(value.charAt(index)));
        }
    }

    protected void acceptPermissionIfVisible() {
        By allowButton = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton' AND (label == 'Allow' OR label == 'OK' OR name == 'Allow')");
        if (!driver.findElements(allowButton).isEmpty()) {
            driver.findElement(allowButton).click();
        }
    }

    protected void dismissPermissionIfVisible() {
        By denyButton = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton' AND (label == 'Don\\'t Allow' OR label == 'Not Now' OR name == 'Don\\'t Allow')");
        if (!driver.findElements(denyButton).isEmpty()) {
            driver.findElement(denyButton).click();
        }
    }
}
