package pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.List;



public class FavouritesPage {


    private final IOSDriver driver;
    private final WebDriverWait wait;


    private final By navigationIcon = AppiumBy.accessibilityId("MapsBottomNav");
    private final By favouritesCard = AppiumBy.accessibilityId("navigation_favourites_button");
    private final By favouritesScreen = AppiumBy.accessibilityId("FAVOURITES");
    private final By navScreen = AppiumBy.accessibilityId("navigation_bottom_sheet");
    private final By workSetNow = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"favourites_work_card\"]/XCUIElementTypeStaticText[@name=\"Set Now\"]");

    private final By goToLocations = AppiumBy.iOSNsPredicateString(

            "type == 'XCUIElementTypeStaticText' AND label CONTAINS 'Go-to Location'"
    );
    By closeFavs = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeButton' AND label CONTAINS 'CloseX'"
    );


    private final By homeCard = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'Home' AND visible == 1"
    );


    private final By workCard = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'Work' AND visible == 1"
    );


    private final By addFavouriteButton = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'Add Favourite' AND visible == 1"
    );


    private final By editIcon = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'EditButton' AND visible == 1"
    );

    private final By modifyScreenBackBtn = AppiumBy.accessibilityId("BackArrowWhite");


    private final By favouriteHeartIcon = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'HeartFilled' AND visible == 1"
    );


    private final By homeIcon = AppiumBy.accessibilityId("Home");
    private final By workIcon = AppiumBy.accessibilityId("Work");


    private final By homeSetNow = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'Set Now' AND visible == 1"
    );


    private final By editOptions = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'Edit' AND visible == 1"
    );


    private final By removeOption = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'Remove' AND visible == 1"
    );


    private final By modifyOption = AppiumBy.iOSNsPredicateString(

            "label CONTAINS 'Modify' AND visible == 1"
    );


    private final By errorMessage = AppiumBy.iOSNsPredicateString(

            "type == 'XCUIElementTypeStaticText' AND visible == 1"
    );

    private final By firstFavCardEdit = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"favourites_card_edit_52f6297d-3c8d-4162-bbb5-dcdc5ef72956\"]/XCUIElementTypeImage[@name=\"EditButton\"]");



    private final By favouritesCount = AppiumBy.iOSNsPredicateString(

            "label CONTAINS[c] 'Favourites' AND visible == 1"
    );



    By searchField = AppiumBy.className("XCUIElementTypeTextField");


    private final By homeEditIcon = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"favourites_home_edit_button\"]/XCUIElementTypeImage[@name=\"EditButton\"]");


    private final By workEditIcon = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"favourites_work_edit_button\"]/XCUIElementTypeImage[@name=\"EditButton\"]");




    private final By renameOption = AppiumBy.iOSNsPredicateString(

            "label CONTAINS[c] 'Rename' AND visible == 1"
    );



    // Rename dialog
    private final By renameInput = AppiumBy.className("XCUIElementTypeTextField");


    private final By saveButton = AppiumBy.iOSNsPredicateString(

            "label == 'Save Favourite' AND visible == 1"
    );


    // Remove confirmation
    private final By confirmRemoveButton = AppiumBy.iOSNsPredicateString(

            "label == 'Confirm' AND visible == 1"
    );
//    private final By favouriteEditIcons = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"EditButton\"`][2]");




    private By favouritesHeader =
            AppiumBy.accessibilityId("favourites_list_section_label");


    private final By favouriteCount =
            AppiumBy.iOSNsPredicateString(
                    "type == 'XCUIElementTypeStaticText' AND label MATCHES '\\\\([0-9]+/[0-9]+\\\\)'"
            );


    private final By favouriteCards = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeOther' AND name BEGINSWITH 'favourites_card_' AND visible == 1"
    );

    private final By favouritePinIcon = AppiumBy.iOSNsPredicateString(
            "type == 'XCUIElementTypeImage' AND name == 'LocationPinIconBlack' AND visible == 1"
    );


    //    private By favouriteCards =
//            AppiumBy.iOSNsPredicateString(
//                    "type == 'XCUIElementTypeOther' AND name BEGINSWITH 'favourites_card_' AND visible == 1"
//            );
//
    private final By favouriteEditIcons =
            AppiumBy.iOSNsPredicateString(
                    "type == 'XCUIElementTypeImage' AND name BEGINSWITH 'EditButton' AND visible == 1"
            );
    private final By backButton =
            AppiumBy.accessibilityId("BackButton");


    private final By mainEditButton =
            AppiumBy.accessibilityId("EditButton");

    private final By modifyLocationScreen =
            AppiumBy.className("XCUIElementTypeTextField");


    private final By modifyLocationSearch =
            AppiumBy.className("XCUIElementTypeTextField");


    private final By locationSuggestions =
            AppiumBy.iOSNsPredicateString(
                    "type == 'XCUIElementTypeStaticText' AND visible == 1"
            );


    private final By useCurrentLocation =
            AppiumBy.iOSNsPredicateString(
                    "label CONTAINS[c] 'Use Current Location' AND visible == 1"
            );


    private final By currentLocationAddress =
            AppiumBy.iOSNsPredicateString(
                    "type == 'XCUIElementTypeStaticText' AND visible == 1"
            );


    private final By cancelRenameButton =
            AppiumBy.iOSNsPredicateString(
                    "label == 'CloseX' AND visible == 1"
            );


    private final By renameValidationMessage =
            AppiumBy.iOSNsPredicateString(
                    "type == 'XCUIElementTypeStaticText' AND visible == 1"
            );


    private final By renameNetworkError =
            AppiumBy.iOSNsPredicateString(
                    "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] 'network' AND visible == 1"
            );





    public FavouritesPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    public void openFavouritesScreen() {
        wait.until(ExpectedConditions.elementToBeClickable(navigationIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(favouritesCard)).click();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(favouritesScreen));
    }

    public void tapFavouritesCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(favouritesCard)).click();
    }


    public boolean isFavouritesScreenDisplayed() {
        return !driver.findElements(favouritesScreen).isEmpty();
    }


    public boolean isGoToLocationsDisplayed() {
        return !driver.findElements(goToLocations).isEmpty();
    }


    public boolean isHomeCardDisplayed() {
        return !driver.findElements(homeCard).isEmpty();
    }


    public boolean isWorkCardDisplayed() {
        return !driver.findElements(workCard).isEmpty();
    }


    public boolean isAddFavouriteDisplayed() {
        return !driver.findElements(addFavouriteButton).isEmpty();
    }


    public boolean isEditIconDisplayed() {
        return !driver.findElements(editIcon).isEmpty();
    }


    public void tapEditIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(editIcon)).click();
    }


    public boolean isRemoveOptionDisplayed() {
        return !driver.findElements(removeOption).isEmpty();
    }


    public boolean isModifyOptionDisplayed() {
        return !driver.findElements(modifyOption).isEmpty();
    }


    public boolean isHomeSetNowDisplayed() {
        return !driver.findElements(homeSetNow).isEmpty();
    }


    public boolean isHomeIconDisplayed() {
        return !driver.findElements(homeIcon).isEmpty();
    }


    public boolean isWorkIconDisplayed() {
        return !driver.findElements(workIcon).isEmpty();
    }


    public boolean isBackButtonDisplayed() {
        return !driver.findElements(backButton).isEmpty();
    }


    public void tapBackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
    }


    public boolean isFavouriteHeartDisplayed() {
        return !driver.findElements(favouriteHeartIcon).isEmpty();
    }


    public void tapAddFavourite() {
        wait.until(ExpectedConditions.elementToBeClickable(addFavouriteButton)).click();
    }


    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(errorMessage).isEmpty();
    }




    public boolean isFavouriteCountDisplayed() {
        return getFavouriteCount() >= 0;
    }


    public boolean isFavouriteLimitReached() {
        return getFavouriteCount() == getFavouriteMaximumLimit();
    }




    public void tapMainEditButton() {
        wait.until(ExpectedConditions.elementToBeClickable(mainEditButton)).click();
    }


    public void tapFavouritesEditIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(favouriteEditIcons)).click();
//        wait.until(d -> d.findElements(favouriteEditIcons₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹).size() > index)
////        wait.until(ExpectedConditions.elementToBeClickable(
////                driver.findElements(favouriteEditIcons).get(index)
////        )).click();
    }

    public void tapFavouriteEditIcon(String favouriteName) {

        By favouriteEditIcon = AppiumBy.xpath(
                "//XCUIElementTypeStaticText[@label='" + favouriteName
                        + "']/ancestor::XCUIElementTypeOther"
                        + "[.//XCUIElementTypeImage[@name='EditButton']][1]"
                        + "//XCUIElementTypeImage[@name='EditButton']"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(favouriteEditIcon)
        ).click();
    }

    public void tapRemoveOption() {
        wait.until(ExpectedConditions.elementToBeClickable(removeOption)).click();
    }


    public void tapModifyOption() {
        wait.until(ExpectedConditions.elementToBeClickable(modifyOption)).click();
    }


    public void tapRenameOption() {
        wait.until(ExpectedConditions.elementToBeClickable(renameOption)).click();
    }


    public void enterFavouriteName(String name) {
        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(renameInput)
        );
        field.clear();
        field.sendKeys(name);
    }


    public void confirmRename() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }


    public void confirmRemove() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmRemoveButton)).click();
    }


    public boolean isFavouriteDisplayed(String name) {
        By favourite = AppiumBy.iOSNsPredicateString(
                "label CONTAINS[c] '" + name +
                        "' AND visible == 1"
        );
        return !driver.findElements(favourite).isEmpty();
    }


    public boolean isFavouritePinDisplayed() {
        return !driver.findElements(favouritePinIcon).isEmpty();
    }


    public boolean isAddFavouriteEnabled() {
        return driver.findElement(addFavouriteButton).isEnabled();
    }
    public String getFavouriteLocation(String favouriteName) {

        By favouriteLocation = AppiumBy.xpath(
                "//XCUIElementTypeStaticText[@label='" + favouriteName
                        + "']/following-sibling::XCUIElementTypeStaticText[1]"
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(favouriteLocation)
        ).getAttribute("label");
    }

    public boolean isRenameOptionDisplayed() {
        return !driver.findElements(renameOption).isEmpty();
    }


    public void searchAndSelectFavourite(String favouriteName) {
        scrollToAddFavouritesSection();
        tapAddFavourite();


        WebElement searchField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(renameInput)
        );


        searchField.clear();
        searchField.sendKeys(favouriteName);


        By favouriteResult = AppiumBy.iOSNsPredicateString(
                "label CONTAINS[c] '" + favouriteName +
                        "' AND visible == 1"
        );


        wait.until(ExpectedConditions.elementToBeClickable(favouriteResult)).click();
    }


    public String getAddFavouriteButtonText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(addFavouriteButton)
        ).getAttribute("label");
    }


    public boolean areAllFavouritePinIconsDisplayed() {

        List<WebElement> cards = driver.findElements(favouriteCards);

        if (cards.isEmpty()) {
            return false;
        }

        for (WebElement card : cards) {

            List<WebElement> pinIcons = card.findElements(favouritePinIcon);

            if (pinIcons.isEmpty()) {
                return false;
            }
        }

        return true;
    }
    public void printFavouritePinDebugInfo() {

        List<WebElement> cards = driver.findElements(favouriteCards);

        System.out.println("Favourite cards found: " + cards.size());

        for (int i = 0; i < cards.size(); i++) {

            List<WebElement> pinIcons = cards.get(i).findElements(favouritePinIcon);

            System.out.println("Favourite card " + (i + 1)
                    + " - Pin icons found: " + pinIcons.size());

        }
    }
    public boolean isHomeEditIconDisplayed() {
        return !driver.findElements(homeEditIcon).isEmpty();
    }


    public void tapHomeEditIcon() {
        wait.until(
                ExpectedConditions.elementToBeClickable(homeEditIcon)
        ).click();
    }
//    public void searchLocation(String location) {
//        WebElement searchField = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(renameInput)
//        );
//
//
//        searchField.clear();
//        searchField.sendKeys(location);
//    }
//
//
//    public void selectLocationResult(String location) {
//        By locationResult = AppiumBy.iOSNsPredicateString(
//
//                "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] '"
//                        + location +
//                        "' AND visible == 1"
//        );
//
//
//        wait.until(
//                ExpectedConditions.elementToBeClickable(locationResult)
//        ).click();
//    }
    public boolean isHomeAddressDisplayed(String address) {
        By homeAddress = AppiumBy.iOSNsPredicateString(

                "type == 'XCUIElementTypeStaticText' AND label CONTAINS[c] '"
                        + address +
                        "' AND visible == 1"
        );


        return !driver.findElements(homeAddress).isEmpty();
    }
    public boolean isDuplicateNameErrorDisplayed() {
        By duplicateError = AppiumBy.iOSNsPredicateString(

                "type == 'XCUIElementTypeStaticText' AND "
                        +
                        "label CONTAINS[c] 'already' AND visible == 1"
        );


        return !driver.findElements(duplicateError).isEmpty();
    }


    public String getFavouriteCountText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(favouriteCount)
        ).getAttribute("label");
    }


    public int getFavouriteCount() {
        java.util.regex.Matcher matcher =
                java.util.regex.Pattern.compile("\\((\\d+)/(\\d+)\\)")
                        .matcher(getFavouriteCountText());


        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return -1;
    }


    public int getFavouriteMaximumLimit() {
        java.util.regex.Matcher matcher =
                java.util.regex.Pattern.compile("\\((\\d+)/(\\d+)\\)")
                        .matcher(getFavouriteCountText());


        if (matcher.find()) {
            return Integer.parseInt(matcher.group(2));
        }
        return -1;
    }


    public boolean isWorkEditIconDisplayed() {
        return !driver.findElements(workEditIcon).isEmpty();
    }

    public boolean isNavigationMainScreenDisplayed() {
        return !driver.findElements(navScreen).isEmpty();

    }
    public void tapWorkSetNow() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(workSetNow)).click();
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

    public void tapHomeSetNow() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(homeSetNow)).click();
    }

    public void setHomeAddress() {
        tapHomeSetNow();
        searchLocation("Bangalore");
        selectLocationResult("Bengaluru");
    }

    public void setWorkAddress() {
        tapWorkSetNow();
        searchLocation("Simple Energy");
        selectLocationResult("Simple Energy");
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

        driver.perform(java.util.List.of(swipe));
    }

    private boolean isVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    public void scrollToAddFavouritesSection() {
        for (int i = 0; i < 5; i++) {
            if (isVisible(addFavouriteButton)) {
                return;
            }
            scrollDownOnce();
        }
    }

    public void closeEditFavouritesBS() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(closeFavs)).click();
    }
    public void openModifyLocationScreen(int index) {
        tapMainEditButton();
        tapFavouritesEditIcon();
        tapModifyOption();
    }

    public boolean isModifyLocationScreenDisplayed() {
        return !driver.findElements(modifyLocationScreen).isEmpty();
    }

    public String getModifyLocationSearchPlaceholder() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(modifyLocationSearch)
        ).getAttribute("placeholderValue");
    }

    public boolean areLocationSuggestionsDisplayed() {
        return !driver.findElements(locationSuggestions).isEmpty();
    }

    public void tapUseCurrentLocation() {
        wait.until(
                ExpectedConditions.elementToBeClickable(useCurrentLocation)
        ).click();
    }

    public boolean isCurrentLocationSaved() {
        return !driver.findElements(currentLocationAddress).isEmpty();
    }
    public void openRenameScreen(String favouriteName) {
        tapMainEditButton();
        tapFavouriteEditIcon("My place");
        tapRenameOption();
    }

    public boolean isRenameScreenDisplayed() {
        return !driver.findElements(renameInput).isEmpty()
                && !driver.findElements(saveButton).isEmpty();
    }


    public String getRenameInputText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(renameInput)
        ).getAttribute("value");
    }

    public void clearRenameInput() {
        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(renameInput)
        );
        field.clear();
    }

    public boolean isSaveButtonEnabled() {
        return driver.findElement(saveButton).isEnabled();
    }

    public void tapCancelRename() {
        wait.until(
                ExpectedConditions.elementToBeClickable(cancelRenameButton)
        ).click();
    }

    public boolean isRenameValidationMessageDisplayed() {
        return !driver.findElements(renameValidationMessage).isEmpty();
    }

    public boolean isRenameInputWithinMaximumLength() {
        String value = driver.findElement(renameInput).getAttribute("value");
        return value != null && value.length() <= 50;
    }


    public boolean isSpecialCharacterValidationHandled() {
        return !driver.findElements(renameValidationMessage).isEmpty()
                || !driver.findElements(renameInput).isEmpty();
    }

    public boolean isRenameNetworkErrorDisplayed() {
        return !driver.findElements(renameNetworkError).isEmpty();
    }

    public void openNewRenameScreen(String favouriteName) {
        tapMainEditButton();
        tapFavouriteEditIcon("Hometown");
        tapRenameOption();
    }

    public void tapModifyBackBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(modifyScreenBackBtn)).click();
    }

    public boolean isFavouritesEditIconDisplayed() {
        return !driver.findElements(firstFavCardEdit).isEmpty();
    }
    public void tapFirstFavouriteCardEdit() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstFavCardEdit)).click();
    }

    public void addFavLocations() {
        tapMainEditButton();
        tapAddFavourite();
        searchLocation("Manipal");
        selectLocationResult("Manipal");

        tapMainEditButton();
        tapAddFavourite();
        searchLocation("Jaipur");
        selectLocationResult("Jaipur");

        tapMainEditButton();
        tapAddFavourite();
        searchLocation("Yelahanka");
        selectLocationResult("Yelahanka");
    }

    public void removeOneFavouriteCard() {
        tapMainEditButton();
        tapFavouriteEditIcon("Mumbai");
        tapRemoveOption();
        confirmRemove();
    }






}