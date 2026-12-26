
package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeWorkPage {

    private IOSDriver driver;
    private WebDriverWait wait;

    public HomeWorkPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Locators
    By navigationIcon = AppiumBy.accessibilityId("MapsBottomNav");
    By favouritesCard = AppiumBy.accessibilityId("navigation_favourites_button");

    private By favouritesScreen = AppiumBy.accessibilityId("favourites_screen");
    private By homeCard = AppiumBy.accessibilityId("favourites_home_card");
    private By workCard = AppiumBy.accessibilityId("favourites_work_card");
    private By homeSetNow = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"favourites_home_card\"]/XCUIElementTypeStaticText[@name=\"Set Now\"]");
    private By workSetNow = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"favourites_work_card\"]/XCUIElementTypeStaticText[@name=\"Set Now\"]");
    private By workEditButton = AppiumBy.accessibilityId("favourites_work_edit_button");
    private By homeEditButton = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"favourites_home_edit_button\"]/XCUIElementTypeImage[@name=\"EditButton\"]");
    private By editButton = AppiumBy.accessibilityId("EditButton");

    private By chooseHomeAddress = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeTextField' AND value CONTAINS 'Choose Home Address'"
    );

    private By chooseWorkAddress = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeTextField' AND value CONTAINS 'Choose Work Address'"
    );

    private By useCurrentLocation = AppiumBy.iOSNsPredicateString(
            "label CONTAINS 'Use Current Location' AND visible == 1"
    );

    private By recentSearchResult1 = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'Venkateshwara Hotel'"
    );
    private By recentSearchResult2 = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'Simple Energy Headquarters'"
    );


    private By removeOption = AppiumBy.iOSNsPredicateString(
            "label CONTAINS 'Remove' AND visible == 1"
    );

    private By modifyLocationOption = AppiumBy.iOSNsPredicateString(
            "label CONTAINS 'Modify Location' AND visible == 1"
    );

    private By navigateRouteScreen = AppiumBy.iOSNsPredicateString(
            "label CONTAINS 'Best Route' AND visible == true"
    );

    private By homeSearchScreen = AppiumBy.iOSNsPredicateString(
            "value CONTAINS 'Choose Home Address' AND visible == true"
    );

    private By workSearchScreen = AppiumBy.iOSNsPredicateString(
            "value CONTAINS 'Choose Work Address' AND visible == true"
    );

    By routeScreenClose = AppiumBy.accessibilityId("navigation_preview_close_button");

    By confirmBtn = AppiumBy.accessibilityId("Confirm");

    By searchField = AppiumBy.className("XCUIElementTypeTextField");

    private By removeLocationOption = AppiumBy.iOSNsPredicateString(
            "label == 'Remove' AND visible == 1"
    );


    private By useCurrentLocationButton = AppiumBy.iOSNsPredicateString(
            "label CONTAINS 'Use Current Location' AND visible == 1"
    );


    private By chooseOnMapButton = AppiumBy.iOSNsPredicateString(
            "label CONTAINS 'Choose on Map' AND visible == 1"
    );


    private By saveButton = AppiumBy.iOSNsPredicateString(
            "label == 'Save' AND visible == 1"
    );

    private By homeAddressPlaceholder = AppiumBy.iOSNsPredicateString(
            "value CONTAINS 'Choose Home Address' AND visible == true"
    );


    private By workAddressPlaceholder = AppiumBy.iOSNsPredicateString(
            "value CONTAINS 'Choose Work Address' AND visible == 1"
    );


    private By mapScreen = AppiumBy.iOSNsPredicateString(
            "label CONTAINS 'Choose on Map' AND visible == 1"
    );


    private By homeCardAddress = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'Home'"
    );


    private By workCardAddress = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeStaticText' AND visible == 1 AND label CONTAINS 'Work'"
    );

    // Screen verification
    public boolean isFavouritesScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(favouritesScreen))
                .isDisplayed();
    }

    public boolean isHomeCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeCard))
                .isDisplayed();
    }

    public boolean isWorkCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workCard))
                .isDisplayed();
    }

    // Set Now verification
    public boolean isSetNowDisplayed() {
        return !driver.findElements(homeSetNow).isEmpty();
    }

    public boolean isSetNowNotDisplayed() {
        return driver.findElements(homeSetNow).isEmpty();
    }

    // Card actions
    public void tapHomeCard() {
        wait.until(ExpectedConditions.elementToBeClickable(homeCard)).click();
    }

    public void tapWorkCard() {
        wait.until(ExpectedConditions.elementToBeClickable(workCard)).click();
    }

    public void tapHomeSetNow() {
        wait.until(ExpectedConditions.elementToBeClickable(homeSetNow)).click();
    }

    public void tapWorkSetNow() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(workSetNow)).click();
    }

    // Address selection
    public void tapChooseHomeAddress() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseHomeAddress)).click();
    }

    public void tapChooseWorkAddress() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseWorkAddress)).click();
    }

    public void selectRecentSearchLocationForHome() {
        wait.until(ExpectedConditions.elementToBeClickable(recentSearchResult1)).click();
    }

    public void selectRecentSearchLocationForWork() {
        wait.until(ExpectedConditions.elementToBeClickable(recentSearchResult2)).click();
    }

    public boolean isNavigateRouteScreenDisplayed() {
        return !driver.findElements(navigateRouteScreen).isEmpty();
    }

    public boolean isHomeSearchScreenDisplayed() {
        return !driver.findElements(homeSearchScreen).isEmpty();
    }

    public boolean isWorkSearchScreenDisplayed() {
        return !driver.findElements(workSearchScreen).isEmpty();
    }

    public void tapEditButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(editButton)).click();
    }

    // Delete saved address
    public void tapHomeEditButton() {
        wait.until(ExpectedConditions.elementToBeClickable(homeEditButton)).click();
    }

    public void tapWorkEditButton() {
        wait.until(ExpectedConditions.elementToBeClickable(workEditButton)).click();
    }

    public void tapRemoveOption() {
        wait.until(ExpectedConditions.elementToBeClickable(removeOption)).click();
    }

    public boolean isRemoveOptionDisplayed() {
        return !driver.findElements(removeOption).isEmpty();
    }

    public boolean isModifyLocationOptionDisplayed() {
        return !driver.findElements(modifyLocationOption).isEmpty();
    }

    public boolean isHomeSetNowDisplayedAfterRemoval() {
        return !driver.findElements(homeSetNow).isEmpty();
    }

    public boolean isWorkSetNowDisplayedAfterRemoval() {
        return !driver.findElements(
                AppiumBy.iOSNsPredicateString(
                        "type == 'XCUIElementTypeStaticText' AND label == 'Set Now' AND visible == true"
                )
        ).isEmpty();
    }

    public boolean isWorkEditIconDisplayed() {
        return !driver.findElements(workEditButton).isEmpty();
    }

    public boolean isHomeEditIconDisplayed() {
        return !driver.findElements(homeEditButton).isEmpty();
    }

    public void tapMainEditButton() {
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
    }

    public void tapBottomNavigation() {
        WebElement navigation = wait.until(
                ExpectedConditions.elementToBeClickable(navigationIcon)
        );

        System.out.println("Navigation icon found: " + navigation.getAttribute("name"));

        navigation.click();

        System.out.println("Navigation icon tapped");
    }

    public void tapFavouritesCard() {
        wait.until(ExpectedConditions.elementToBeClickable(favouritesCard)).click();
    }

    public void tapRouteScreenClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(routeScreenClose)).click();
    }

    public void tapConfirmBtnInRemoveBS() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmBtn)).click();
    }

    public void removeHomeAddress() {
        tapRouteScreenClose();
        tapEditButton();
        tapHomeEditButton();
        tapRemoveOption();
        tapConfirmBtnInRemoveBS();
    }

    public void searchLocation(String location) {
        WebElement search = wait.until(
                ExpectedConditions.elementToBeClickable(searchField)
        );
        search.clear();
        search.sendKeys(location);
    }

    public void selectLocationResult(String location) {
        By locationResult = AppiumBy.iOSNsPredicateString(
                "type == 'XCUIElementTypeStaticText' AND label CONTAINS '" + location + "' AND visible == 1"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(locationResult)
        ).click();
    }

    public void tapModifyLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(modifyLocationOption)).click();
    }

    public void tapRemoveLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(removeLocationOption)).click();
    }

    public void tapUseCurrentLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(useCurrentLocationButton)).click();
    }

    public void tapChooseOnMap() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseOnMapButton)).click();
    }

    public void tapSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public boolean isHomeModifyScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeAddressPlaceholder))
                .isDisplayed();
    }

    public boolean isWorkModifyScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(workAddressPlaceholder))
                .isDisplayed();
    }

    public void enterLocation(String location) {
        WebElement field = wait.until(
                ExpectedConditions.elementToBeClickable(searchField)
        );
        field.clear();
        field.sendKeys(location);
    }

//    public boolean isLocationDisplayed(String location) {
//        By address = AppiumBy.iOSNsPredicateString(
//                "type == 'XCUIElementTypeStaticText' AND label CONTAINS '2/2, 9th Floor, Wing A, North Gate Phase 2, Venkatala, Yelahanka, Bengaluru, Karnataka, 560064'" + location + "' AND visible == 1"
//        );
//
//        return !driver.findElements(address).isEmpty();
//    }
    public boolean isLocationDisplayed(String location) {

        By address = AppiumBy.iOSNsPredicateString(
            "visible == 1 AND (" +
                    "label CONTAINS[c] '" + location + "' OR " +
                    "name CONTAINS[c] '" + location + "' OR " +
                    "value CONTAINS[c] '" + location + "'" +
                    ")"
    );

    return !driver.findElements(address).isEmpty();
    }

    public boolean isChooseOnMapDisplayed() {
        return !driver.findElements(chooseOnMapButton).isEmpty();
    }
    public boolean isMapScreenDisplayed() {
        return !driver.findElements(mapScreen).isEmpty();
    }

    public void relaunchApplication() {
        driver.terminateApp("com.sepl.ios");
        driver.activateApp("com.sepl.ios");
    }

}
