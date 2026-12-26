

package tests;


import base.LoggedInBaseTest;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FavouritesPage;

import java.time.Duration;


public class FavouritesTest extends LoggedInBaseTest {


    private FavouritesPage favourites;



    @BeforeMethod
    public void setUpFavouritesPage() {
        favourites = new FavouritesPage(driver);
//        favourites.openFavouritesScreen();
    }



    // TC_Favourites_001
    @Test(priority = 1)
    public void verifyFavouritesScreenLoadsCorrectly() {

        favourites.openFavouritesScreen();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isFavouritesScreenDisplayed()),
                "Favourites screen is not displayed"
        );

        Assert.assertTrue(
                wait.until(d ->
                                favourites.isGoToLocationsDisplayed()),

                "Go-to Locations section is not displayed"
        );


        Assert.assertTrue(
                favourites.isFavouriteHeartDisplayed(),

                "Favourites section is not displayed"
        );
        System.out.println("Favourite screen loads correctly");
    }



    // TC_Favourites_002
    @Test(priority = 2)
    public void verifyGoToLocationsSection() {


        Assert.assertTrue(favourites.isHomeCardDisplayed(),
                "Home card is not displayed");


        Assert.assertTrue(favourites.isWorkCardDisplayed(),
                "Work card is not displayed");

        System.out.println("Home and Work cards are visible with correct labels and icons");
    }



    // TC_Favourites_003
//    @Test(priority = 3)
//    public void verifyAddFavouriteButtonWhenNoFavouritesExist() {
//
//
//        Assert.assertTrue(
//                favourites.isAddFavouriteDisplayed(),
//
//                "Add Favourite button is not displayed"
//        );
//        System.out.println("Add favourite button is displayed");
//    }



    // TC_Favourites_004
    @Test(priority = 3)
    public void verifyEditOptionsOnAllLocationCards() {


        favourites.tapMainEditButton();


        Assert.assertTrue(favourites.isHomeEditIconDisplayed(),
                "Home edit icon is not displayed");


        Assert.assertTrue(favourites.isWorkEditIconDisplayed(),
                "Work edit icon is not displayed");

        System.out.println("Edit icons are displayed on all the cards");
    }



    // TC_Favourites_005
    // Precondition: Home and Work locations must not be set.
    @Test(priority = 4)
    public void verifyEditIconDisabledWhenHomeAndWorkAreNotSet() {


        Assert.assertFalse(favourites.isHomeEditIconDisplayed(),
                "Edit icon should not be displayed when Home and Work are not set");

        Assert.assertFalse(favourites.isWorkEditIconDisplayed(),
                "Edit icon should not be displayed when Home and Work are not set");

        System.out.println("Edit icon is not displayed when Home and Work are not set");
    }



    // TC_Favourites_006
    @Test(priority = 5)
    public void verifyEditIconRemovedAfterTappingIt() {


//        favourites.tapMainEditButton();


        Assert.assertTrue(favourites.isEditIconDisplayed(),
                "Home edit icon is not displayed after entering edit mode");


        favourites.tapMainEditButton();


        Assert.assertFalse(favourites.isFavouritesEditIconDisplayed(),
                "Home edit icon is still displayed after exiting edit mode");

        System.out.println("Edit icon is not displayed");
    }



    // TC_Favourites_007
    @Test(priority = 6)
    public void verifyHomeCardBasedOnLocationStatus() {


        if (favourites.isHomeSetNowDisplayed()) {
            Assert.assertTrue(favourites.isHomeSetNowDisplayed(),
                    "Set Now should be displayed when Home location is not set");
        } else {
            Assert.assertTrue(favourites.isHomeCardDisplayed(),
                    "Saved Home location is not displayed");
        }
        System.out.println("Home card based on location set or not set is displayed");
    }



    // TC_Favourites_008
    @Test(priority = 7)
    public void verifyHomeIconDisplayedOnHomeCard() {


        Assert.assertTrue(favourites.isHomeIconDisplayed(),
                "Home icon is not displayed on the Home card");

        System.out.println("Home Icon is displayed on the home card");
    }




    // TC_Favourites_009
    @Test(priority = 8)
    public void verifyWorkIconDisplayedOnWorkCard() {


        Assert.assertTrue(favourites.isWorkIconDisplayed(),
                "Work icon is not displayed on the Work card");

        System.out.println("Work Icon is displayed on the work card");

    }



    // TC_Favourites_010
    @Test(priority = 9)
    public void verifyBackNavigationArrowDisplayed() {


        Assert.assertTrue(favourites.isBackButtonDisplayed(),
                "Back navigation arrow is not displayed");

        System.out.println("Back button is displayed");
    }



    // TC_Favourites_011
    @Test(priority = 10)
    public void verifyBackNavigationWorksCorrectly() {


        favourites.tapBackButton();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isNavigationMainScreenDisplayed()),
                "App did not navigate back from Favourites screen");

        System.out.println("Navigated to Navigation main screen");

    }

    // TC_Favourites_012
    @Test(priority = 11)
    public void verifyHomeAndWorkLocationsAreNotAddedToFavourites() throws InterruptedException {

        favourites.tapFavouritesCard();
        int initialFavouriteCount = favourites.getFavouriteCount();


        Assert.assertTrue(initialFavouriteCount >= 0,
                "Unable to retrieve Favourite count");


        Assert.assertTrue(favourites.isHomeCardDisplayed(),
                "Home card is not displayed");


        Assert.assertTrue(favourites.isWorkCardDisplayed(),
                "Work card is not displayed");


        Thread.sleep(3000);

        favourites.setHomeAddress();

        Thread.sleep(3000);

        favourites.setWorkAddress();

        Assert.assertEquals(favourites.getFavouriteCount(),
                initialFavouriteCount,
                "Home or Work locations were incorrectly added to Favourites");

        System.out.println("Home or Work location are not added to favourites");
    }



    // TC_Favourites_013
    @Test(priority = 12)
    public void verifyFavouriteIconDisplayedBesideFavouritesTitle() {


        Assert.assertTrue(favourites.isFavouriteHeartDisplayed(),
                "Favourite heart icon is not displayed beside the title");

        System.out.println("Favourite icon displayed besides favourite title");
    }



    // TC_Favourites_014
    // Precondition: The location being searched must already exist in Favourites.
//    @Test(priority = 14)
//    public void verifyAddingDuplicateLocationToFavourites() {
//
//
//        favourites.searchAndSelectFavourite("Udupi");
//
//
//        Assert.assertTrue(favourites.isDuplicateNameErrorDisplayed(),
//                "Duplicate Favourite error message is not displayed");
//    }



    // TC_Favourites_015
    @Test(priority = 13)
    public void verifyFavouriteCountAndMaximumLimit() {


        Assert.assertTrue(favourites.isFavouriteCountDisplayed(),
                "Favourite count is not displayed");


        Assert.assertTrue(favourites.getFavouriteCount()
                        <= favourites.getFavouriteMaximumLimit(),
                "Favourite count exceeds the maximum allowed limit");

        System.out.println("It shows the saved count and max limit");
    }



    // TC_Favourites_016
    // Precondition: Five Favourite locations must already be saved.
    @Test(priority = 14)
    public void verifyMaximumFiveFavouritesAndOldestIsRemoved() {

//        favourites.addFavLocations();

        String oldestFavourite = "Favourite 1";
        String sixthFavourite = "Goa";


        Assert.assertEquals(favourites.getFavouriteCount(), 5,
                "Precondition failed: Five Favourites are not saved");


        favourites.tapMainEditButton();
        favourites.searchAndSelectFavourite(sixthFavourite);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isFavouriteDisplayed(sixthFavourite)),
                "New Favourite was not added");


        Assert.assertFalse(favourites.isFavouriteDisplayed(oldestFavourite),
                "Oldest Favourite was not removed after reaching the limit");


        Assert.assertEquals(favourites.getFavouriteCount(), 5,
                "Favourite count should remain 5");

        System.out.println("Only 5 favourites are allowed and oldest favourite is automatically deleted when the sixth location is added");
    }



    // TC_Favourites_017
    @Test(priority = 15)
    public void verifyLocationPinIconDisplayedOnEachFavouriteCard() {

        favourites.printFavouritePinDebugInfo();

        Assert.assertTrue(
                favourites.areAllFavouritePinIconsDisplayed(),
                "Location pin icon is missing on one or more Favourite cards"
        );
        System.out.println("Location pin is displayed on the each favs card");
    }

    // TC_Favourites_018
    @Test(priority = 16)
    public void verifyFavouriteCountUpdatesAfterAddAndRemove() throws InterruptedException {

        favourites.removeOneFavouriteCard();

        Thread.sleep(3000);
        int initialCount = favourites.getFavouriteCount();


        favourites.tapMainEditButton();
        favourites.searchAndSelectFavourite("Mumbai");


        Thread.sleep(4000);
        Assert.assertEquals(favourites.getFavouriteCount(),
                initialCount + 1,
                "Favourite count did not increase after adding a location");

       favourites.removeOneFavouriteCard();

        Thread.sleep(3000);
        Assert.assertEquals(favourites.getFavouriteCount(),
                initialCount,
                "Favourite count did not decrease after removing a location");

        System.out.println("The count gets updated once the favourites are removed or added");
    }



    // TC_Favourites_019
    @Test(priority = 17)
    public void verifyAddFavouriteButtonLabelAndAppearance() {

        favourites.tapMainEditButton();
        Assert.assertTrue(favourites.isAddFavouriteDisplayed(),
                "Add Favourite button is not displayed");


        Assert.assertEquals(favourites.getAddFavouriteButtonText(),
                "Add Favourite",
                "Add Favourite button label is incorrect");

        System.out.println("Add favourite button is displayed as per design");
    }



    // TC_Favourites_020
    @Test(priority = 18)
    public void verifyAddFavouriteNotDisplayedBeforeEnteringEditMode() {

        favourites.tapMainEditButton();

        Assert.assertFalse(favourites.isAddFavouriteDisplayed(),
                "Add Favourite button should not be displayed before entering edit mode");

        System.out.println("Add favourite is not displayed before entering edit mode");
    }

    // TC_Favourites_021
    @Test(priority = 19)
    public void verifyAddFavouriteEnabledAfterEditMode() {


        favourites.tapMainEditButton();


        Assert.assertTrue(favourites.isAddFavouriteDisplayed(),
                "Add Favourite button is not displayed after entering edit mode");


        Assert.assertTrue(favourites.isAddFavouriteEnabled(),
                "Add Favourite button is not enabled after entering edit mode");

        System.out.println("Add favourite is enabled after tapping on edit");
    }



    // TC_Favourites_022
    @Test(priority = 20)
    public void verifyEditIconDisplayedOnHomeCardAfterMainEdit() {


//        favourites.tapMainEditButton();


        Assert.assertTrue(favourites.isHomeEditIconDisplayed(),
                "Home card edit icon is not displayed after enabling edit mode");

        System.out.println("Edit icon is displayed on the home card after tapping on the main edit icon");
    }



    // TC_Favourites_023
    @Test(priority = 21)
    public void verifyOnlyRemoveAndModifyOptionsDisplayedForHome() {


//        favourites.tapMainEditButton();
        favourites.tapHomeEditIcon();


        Assert.assertTrue(favourites.isRemoveOptionDisplayed(),
                "Remove option is not displayed");


        Assert.assertTrue(favourites.isModifyOptionDisplayed(),
                "Modify Location option is not displayed");


        Assert.assertFalse(favourites.isRenameOptionDisplayed(),
                "Rename option should not be displayed for Home");

        System.out.println("Only remove and modify options should be displayed for home and work cards");
    }



    // TC_Favourites_024
    @Test(priority = 22)
    public void verifyModifyLocationUpdatesHomeAddress() {


        String newAddress = "Goa";


        favourites.tapModifyOption();
        favourites.searchLocation(newAddress);
        favourites.selectLocationResult(newAddress);


        Assert.assertTrue(favourites.isHomeAddressDisplayed(newAddress),
                "Home card was not updated with the newly saved location");

        System.out.println("Home card updated with the newly added location");
    }



    // TC_Favourites_025
    @Test(priority = 23)
    public void verifyRemoveOptionDeletesHomeLocation() {


        favourites.tapMainEditButton();
        favourites.tapHomeEditIcon();
        favourites.tapRemoveOption();
        favourites.confirmRemove();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isHomeSetNowDisplayed()),
                "Home card did not revert to Set Now after removing the location");

        System.out.println("Home location was removed and home card reverted to set now state");
    }



    // TC_Favourites_026
    // Precondition: A Favourite with the duplicate name must already exist.
//    @Test(priority = 26)
//    public void verifyDuplicateFavouriteNameIsNotSaved() {
//
//
//        favourites.tapMainEditButton();
//        favourites.searchAndSelectFavourite("Home");
//
//
//        Assert.assertTrue(favourites.isDuplicateNameErrorDisplayed(),
//                "Duplicate Favourite name error message was not displayed");
//    }



    // TC_Favourites_027
    @Test(priority = 24)
    public void verifyAllThreeOptionsDisplayedForFavouriteCard() {


        favourites.tapMainEditButton();
        favourites.tapFirstFavouriteCardEdit();


        Assert.assertTrue(favourites.isRemoveOptionDisplayed(),
                "Remove option is not displayed");


        Assert.assertTrue(favourites.isRenameOptionDisplayed(),
                "Rename option is not displayed");


        Assert.assertTrue(favourites.isModifyOptionDisplayed(),
                "Modify Location option is not displayed");

        System.out.println("All three options should be displayed for the favourites card on tapping on the edit icon");
    }



    // TC_Favourites_028
    @Test(priority = 25)
    public void verifyRemoveFavouriteUpdatesCount() throws InterruptedException {

        favourites.closeEditFavouritesBS();

        int initialCount = favourites.getFavouriteCount();


        Assert.assertTrue(initialCount > 0,
                "No Favourite is available to remove");


        favourites.tapFavouritesEditIcon();
        favourites.tapRemoveOption();
        favourites.confirmRemove();

        Thread.sleep(4000);
        Assert.assertEquals(favourites.getFavouriteCount(),
                initialCount - 1,
                "Favourite count was not updated after removing a Favourite");

        System.out.println("Selected favourite removed from favourites and the count got updated accordingly");
    }



    // TC_Favourites_029
    @Test(priority = 26)
    public void verifyRenameFavouriteUpdatesNameAndRetainsLocation() {

        String oldName = "Udupi";
        String newName = "Hometown";

        String originalLocation = favourites.getFavouriteLocation(oldName);

        favourites.tapMainEditButton();
        favourites.tapFavouriteEditIcon(oldName);
        favourites.tapRenameOption();
        favourites.enterFavouriteName(newName);
        favourites.confirmRename();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(wait.until(d -> favourites.isFavouriteDisplayed(newName)),
                "Favourite name was not updated"
        );

        Assert.assertFalse(
                favourites.isFavouriteDisplayed(oldName),
                "Old Favourite name is still displayed"
        );

        Assert.assertEquals(
                favourites.getFavouriteLocation(newName),
                originalLocation,
                "Original location was not retained after renaming"
        );

        System.out.println("Favourite renamed successfully and original location retained");
    }

    // TC_Favourites_030
    @Test(priority = 27)
    public void verifyModifyLocationUpdatesFavouriteAddress() {


        String favouriteName = "Goa";
        String newAddress = "Mumbai";


        favourites.tapMainEditButton();
        favourites.tapFavouriteEditIcon(favouriteName);
        favourites.tapModifyOption();


        favourites.searchLocation(newAddress);
        favourites.selectLocationResult(newAddress);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isFavouriteDisplayed(newAddress)),
                "Favourite card was not updated with the new location/address");

        System.out.println("Favourite card updated with the new location");
    }

    // TC_Favourites_031
    @Test(priority = 28)
    public void verifyRenameFavouriteBottomSheetAppears() {

        String locName = "Hometown";

        favourites.tapMainEditButton();
        favourites.tapFavouriteEditIcon(locName);
        favourites.tapRenameOption();


        Assert.assertTrue(
                favourites.isRenameScreenDisplayed(),
                "Rename Favourite screen was not displayed"
        );
        System.out.println("Rename favourite bottom sheet appeared with input field and save favourite button");
    }




    // TC_Favourites_032
    @Test(priority = 29)
    public void verifyExistingFavouriteNameIsPrefilled() {


        String favouriteName = "Hometown";


//        favourites.openRenameScreen(favouriteName);


        Assert.assertEquals(
                favourites.getRenameInputText(),
                favouriteName,
                "Rename input was not pre-filled with the current Favourite name"
        );
        System.out.println("Input field is pre-filled with current favourite name");
    }




    // TC_Favourites_033
    @Test(priority = 30)
    public void verifyFavouriteNameCanBeUpdatedSuccessfully() {


        String oldName = "Hometown";
        String newName = "My place";


//        favourites.openRenameScreen(oldName);
        favourites.enterFavouriteName(newName);
        favourites.confirmRename();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isFavouriteDisplayed(newName)),
                "Favourite card was not updated with the new name"
        );
        System.out.println("Favourite card updated with the new name");
    }




    // TC_Favourites_034
    @Test(priority = 31)
    public void verifySaveButtonDisabledWhenRenameInputIsEmpty() {


        favourites.openRenameScreen("My place");
        favourites.clearRenameInput();


        Assert.assertFalse(
                favourites.isSaveButtonEnabled(),
                "Save Favourite button should be disabled when the input is empty"
        );
        System.out.println("Save favourite button is disabled when no text is entered");
    }




    // TC_Favourites_035
//    @Test(priority = 33)
//    public void verifyRenameInputMinimumCharacterValidation() {
//
//
////        favourites.openRenameScreen("Travel");
//        favourites.enterFavouriteName("A");
//        favourites.confirmRename();
//
//
//        Assert.assertTrue(
//                favourites.isRenameValidationMessageDisplayed(),
//                "Minimum character validation message was not displayed"
//        );
//    }
//
//
//
//
//    // TC_Favourites_036
//    @Test(priority = 34)
//    public void verifyRenameInputMaximumCharacterValidation() {
//
//
//        String longName = "Very long restaurant name that exceeds the maximum allowed character limit";
//
//
//        favourites.openRenameScreen("Goa");
//        favourites.enterFavouriteName(longName);
//
//
//        Assert.assertTrue(
//                favourites.isRenameInputWithinMaximumLength(),
//                "Rename input did not restrict the maximum character length"
//        );
//    }
//



    // TC_Favourites_037
    @Test(priority = 32)
    public void verifyRenameInputSpecialCharacterValidation() {

        favourites.tapMainEditButton();
        favourites.tapFavouriteEditIcon("My place");
        favourites.tapRenameOption();
        favourites.enterFavouriteName("Home-town@");


        favourites.confirmRename();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isSpecialCharacterValidationHandled()),
                "Special characters were not handled as per the validation requirements"
        );
        System.out.println("System rejected special characters");
    }




    // TC_Favourites_038
    @Test(priority = 33)
    public void verifyRenameActionCanBeCancelled() {


        String oldName = "Hometown";

        favourites.openNewRenameScreen("Cafe123");
        favourites.tapCancelRename();


        Assert.assertTrue(
                favourites.isFavouriteDisplayed(oldName),
                "Rename was not cancelled or the Favourite name was changed"
        );
        favourites.tapMainEditButton();
        System.out.println("Rename was cancelled and favourites retained the old name");
    }




    // TC_Favourites_039
    @Test(priority = 34)
    public void verifyRenamedFavouritePersistsAfterAppRelaunch() throws InterruptedException {


        String newName = "My place";


        favourites.openNewRenameScreen("Hometown");
        favourites.enterFavouriteName(newName);
        Thread.sleep(4000);
        favourites.confirmRename();

        Thread.sleep(4000);
        driver.terminateApp("com.sepl.ios");
        driver.activateApp("com.sepl.ios");



        favourites.openFavouritesScreen();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isFavouriteDisplayed(newName)),
                "Renamed Favourite did not persist after app relaunch"
        );
        System.out.println("Favourites still displays new name after app relaunch");
    }




    // TC_Favourites_040
//    @Test(priority = 40)
//    public void verifyRenameHandlesNetworkError() {
//
//
//        String oldName = "Goa";
//        String newName = "Coffee House";
//
//
//        // Precondition: Disable network connectivity before this test.
//        favourites.openRenameScreen(oldName);
//        favourites.enterFavouriteName(newName);
//        favourites.confirmRename();
//
//
//        Assert.assertTrue(
//                favourites.isRenameNetworkErrorDisplayed(),
//                "Network error message was not displayed"
//        );
//
//
//        Assert.assertTrue(
//                favourites.isFavouriteDisplayed(oldName),
//                "Favourite name changed despite the network error"
//        );
//    }




    // TC_Favourites_041
    @Test(priority = 35)
    public void verifyModifyLocationScreenAppears() {


        favourites.tapMainEditButton();
        favourites.tapFavouriteEditIcon("My place");
        favourites.tapModifyOption();


        Assert.assertTrue(
                favourites.isModifyLocationScreenDisplayed(),
                "Modify Location screen was not displayed"
        );
        System.out.println("Modify location screen displayed");
    }




    // TC_Favourites_042
    @Test(priority = 36)
    public void verifyModifyLocationSearchPlaceholder() {


//        favourites.openModifyLocationScreen(0);


        Assert.assertEquals(
                favourites.getModifyLocationSearchPlaceholder(),
                "Choose Favorite Address",
                "Search bar placeholder text is incorrect"
        );
        System.out.println("Search bar is visible with placeholder text");
    }


    // TC_Favourites_043
    @Test(priority = 37)
    public void verifyLocationSuggestionsDisplayedWhileTyping() {


        String searchText = "Goa";


//        favourites.openModifyLocationScreen(0);
        favourites.searchLocation(searchText);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.areLocationSuggestionsDisplayed()),
                "Location suggestions were not displayed"
        );
        System.out.println("Location suggestion displayed in the dropdown list");
    }


    // TC_Favourites_044
    @Test(priority = 39)
    public void verifyUserCanSelectLocationFromSearchResults() {

        favourites.tapFavouriteEditIcon("Goa");
        favourites.tapModifyOption();

        String searchText = "Chennai";

        favourites.searchLocation(searchText);
        favourites.selectLocationResult(searchText);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d -> favourites.isFavouriteDisplayed(searchText)),
                "Selected location was not saved and displayed on the Favourite card"
        );
        System.out.println("Selected location is saved and displayed in the card");
    }




    // TC_Favourites_045
//    @Test(priority = 45)
//    public void verifyUseCurrentLocationOptionWorks() {
//
//
//        favourites.openModifyLocationScreen(0);
//        favourites.tapUseCurrentLocation();
//
//
//        Assert.assertTrue(
//                favourites.isCurrentLocationSaved(),
//                "Current location was not captured and saved"
//        );
//    }

    @Test(priority = 38)
    public void verifyBackNavigationFromModifyLocation() {



        favourites.tapModifyBackBtn();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(d ->favourites.isFavouritesScreenDisplayed()), "Not navigated to favourites screen");

        System.out.println("Navigated to favourites screen ");
    }
}