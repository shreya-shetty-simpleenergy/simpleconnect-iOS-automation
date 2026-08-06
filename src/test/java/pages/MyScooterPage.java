package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class MyScooterPage {
    IOSDriver driver;
    WebDriverWait wait;

    public MyScooterPage(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By myScooterCard = AppiumBy.accessibilityId("my_account_my_scooters_button");
    By scooterIcon = AppiumBy.accessibilityId("MyScooterIcon");
    By navigationIcon = AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"forwordArrow\"`][1]");
    By simpleSuperPackBadge = AppiumBy.accessibilityId("SimpleSuperPack");
    By basePackBadge = AppiumBy.accessibilityId("BasePackBadge");
    By multipleVehiclesBadge = AppiumBy.accessibilityId("+4");
    By myScootersBottomSheetTitle = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"My scooters\"])[2]");
    By myScooterBottomSheetClose = AppiumBy.accessibilityId("CloseX");
    By firstVehicleName = AppiumBy.accessibilityId("oneS nontouch");
    By modelName = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Simple OneS,\"])[1]");
    By variantName = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Brazen Black\"])[1]");
    By subscriptionBadge = AppiumBy.accessibilityId("SimpleSuperPackBadgeExpanded");
    private final By scooterCards = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name BEGINSWITH 'my_account_vehicle_card_'`]");

    private final By scooterCarousel = AppiumBy.className("XCUIElementTypeScrollView");
    By detailsBtn = AppiumBy.xpath("(//XCUIElementTypeButton[@name=\"Details\"])[1]");
    By editNameButton = AppiumBy.xpath("(//XCUIElementTypeButton[@name=\"Edit Name\"])[1]");
    By myScooterTitle = AppiumBy.accessibilityId("MY SCOOTER");
    By myScooterBackBtn = AppiumBy.accessibilityId("BackButton");
    By scooterName = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Sonic Red\"])[1]");
    By scooterModel = AppiumBy.accessibilityId("Simple One X1,");
    By scooterVariant = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"Sonic Red\"])[2]");
    By basePackSubscriptionBadge = AppiumBy.accessibilityId("BasePackBadgeExpanded");
    By editNameBtn = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Edit Name\"]");











    public boolean isMyScootersCardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myScooterCard)).isDisplayed();
    }
    public boolean isScooterIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterIcon)).isDisplayed();
    }
    public boolean isNavigationIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navigationIcon)).isDisplayed();
    }
    public void tapNavigationIcon() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(navigationIcon)).click();
    }
    public boolean isSimpleSuperPackBadgeDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(simpleSuperPackBadge)).isDisplayed();
    }
    public boolean isBasePackBadgeDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(basePackBadge)).isDisplayed();
    }
    public boolean areMultipleVehiclesPresent() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(multipleVehiclesBadge)).isDisplayed();
    }
    public void tapMyScootersCard() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(myScooterCard)).click();
    }
    public boolean isBottomSheetTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myScootersBottomSheetTitle)).isDisplayed();
    }
    public boolean isCloseIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myScooterBottomSheetClose)).isDisplayed();
    }
    public void tapOnMyScooterBSClose() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(myScooterBottomSheetClose)).click();
    }
//    public String getVisibleScooterCard() {
//
//        List<WebElement> cards = driver.findElements(scooterCards);
//
//        for (WebElement card : cards) {
//            if (card.isDisplayed()) {
//                return card.getAttribute("name");
//            }
//        }
//
//        return null;
//    }
    public boolean isScooterCardDisplayed() {

        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(scooterCards));

        return !cards.isEmpty();
    }
    public WebElement getActiveScooterCard() {

        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(scooterCards));

        int screenCenter = driver.manage().window().getSize().width / 2;

        WebElement activeCard = null;
        int smallestDistance = Integer.MAX_VALUE;

        for (WebElement card : cards) {

            Rectangle rect = card.getRect();

            int cardCenter = rect.x + rect.width / 2;
            int distance = Math.abs(cardCenter - screenCenter);

            System.out.println(
                    card.getAttribute("name")
                            + "   X = " + rect.x
                            + "   Center = " + cardCenter);

            if (distance < smallestDistance) {
                smallestDistance = distance;
                activeCard = card;
            }
        }

        return activeCard;
    }
    public String getActiveScooterName() {

        WebElement activeCard = getActiveScooterCard();

        String scooterName = activeCard.getAttribute("name");

        System.out.println("Active Scooter : " + scooterName);

        return scooterName;
    }
    public void swipeCarouselLeft() {

        WebElement carousel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(scooterCarousel));

        Rectangle rect = carousel.getRect();

        int startX = rect.x + (int) (rect.width * 0.90);
        int endX = rect.x + (int) (rect.width * 0.10);
        int y = rect.y + rect.height / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                y));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(new Pause(finger, Duration.ofMillis(300)));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(700),
                PointerInput.Origin.viewport(),
                endX,
                y));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }
    public void swipeCarouselRight() {

        WebElement carousel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(scooterCarousel));

        Rectangle rect = carousel.getRect();

        int startX = rect.x + (int) (rect.width * 0.10);
        int endX = rect.x + (int) (rect.width * 0.90);
        int y = rect.y + rect.height / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                y));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(new Pause(finger, Duration.ofMillis(300)));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(700),
                PointerInput.Origin.viewport(),
                endX,
                y));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }

    public void isFirstVehicleNameDisplayed() {
       String scooterName = wait.until(ExpectedConditions.visibilityOfElementLocated(firstVehicleName)).getText();
       System.out.println("Vehicle Name : " +scooterName);
    }
    public void isModelNameDisplayed() {
        String model = wait.until(ExpectedConditions.visibilityOfElementLocated(modelName)).getText();
        System.out.println("Model Name : " +model);
    }
    public void isVariantNameDisplayed() {
        String variant = wait.until(ExpectedConditions.visibilityOfElementLocated(variantName)).getText();
        System.out.println("Variant Name : " +variant);
    }
    public boolean isSubscriptionBadgeDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionBadge)).isDisplayed();
    }
    public boolean isDetailsButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailsBtn)).isDisplayed();
    }
    public boolean isEditNameButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editNameButton)).isDisplayed();
    }
    public void tapOnDetailsButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(detailsBtn)).click();
    }
    public void tapOnEditNameButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(editNameButton)).click();
    }
    public boolean isMyScooterScreenTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myScooterTitle)).isDisplayed();
    }
    public boolean isMyScooterBackButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myScooterBackBtn)).isDisplayed();
    }
    public void tapOnMyScootersBackButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(myScooterBackBtn)).click();
    }
    public boolean isScooterNameDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterName)).isDisplayed();
    }
    public boolean isScooterModelDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterModel)).isDisplayed();
    }
    public boolean isScooterVariantDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(scooterVariant)).isDisplayed();
    }
    public boolean isBasePackBadgeSubscriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(basePackSubscriptionBadge)).isDisplayed();
    }
    public boolean isEditNameButtonDisplayedInMyScootersScreen() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(editNameBtn)).isDisplayed();
    }


}
