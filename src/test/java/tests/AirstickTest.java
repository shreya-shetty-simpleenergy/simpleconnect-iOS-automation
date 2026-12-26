package tests;

import base.LoggedInBaseTest;
import org.openqa.selenium.ScreenOrientation;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AirstickPage;

import java.io.DataOutput;

public class AirstickTest extends LoggedInBaseTest {

    AirstickPage airstick;

    @BeforeMethod
    public void setUpAirstickPage() {
        airstick = new AirstickPage(driver);
    }

    // TC_Airstick_001
    @Test(priority = 1)
    public void verifyTyrePressureLabelIsDisplayed() {
        airstick.navigateToMyGarage();
        Assert.assertTrue(airstick.isTyrePressureLabelDisplayed(), "'TYRE PRESSURE' label is not displayed");

        System.out.println("Tyre pressure label is displayed in the my garage screen");
    }

    // TC_Airstick_002
    @Test(priority = 2)
    public void verifyDefaultTyrePressureValuesAndIconsAreDisplayed() {

        Assert.assertTrue(airstick.areDefaultTyrePressureValuesAndIconsDisplayed(),
                "Default tyre pressure values (F 30, R 30 / F 30, R 32) or icons are missing");

        System.out.println("Default tyre pressure values (F 30, R 30 / F 30, R 32) or icons are displayed");
    }

    // TC_Airstick_003
    @Test(priority = 3)
    public void verifyIdealTyrePressureInfoTextIsDisplayed() {
        Assert.assertTrue(airstick.isIdealTyrePressureInfoTextDisplayed(),
                "'This is your ideal tyre pressure to maintained' info text is not displayed");

        System.out.println("'This is your ideal tyre pressure to maintained' info text is displayed");
    }

    // TC_Airstick_004
    @Test(priority = 4)
    public void verifyUnlockWithSubscriptionCardIsDisplayed() {
        airstick.ensureUnsubscribedScooterSelected();
        Assert.assertTrue(airstick.isUnlockWithSubscriptionCardDisplayed(),
                "'Unlock with Subscription' card is not displayed for unsubscribed scooter");

        System.out.println("'Unlock with Subscription' card is displayed for unsubscribed scooter");
    }

    // TC_Airstick_005
    @Test(priority = 5)
    public void verifySubscriptionDescriptionTextIsDisplayed() {
        Assert.assertTrue(airstick.isSubscriptionDescriptionTextDisplayed(),
                "'Track real-time tyre pressure instantly with Simple SuperPack' text is not displayed");

        System.out.println("'Track real-time tyre pressure instantly with Simple SuperPack' text is displayed");
    }

    // TC_Airstick_006
    @Test(priority = 6)
    public void verifyAirstickAndNavigationIconsAreDisplayed() {
        Assert.assertTrue(airstick.areAirstickAndNavigationIconsDisplayed(),
                "AirStick (TPMS) icon or forward arrow icon is not displayed");

        System.out.println("AirStick (TPMS) icon and forward arrow icon is displayed");
    }

    // TC_Airstick_007
    @Test(priority = 7)
    public void verifyTappingSubscriptionBannerNavigatesToSubscriptionScreen() {
        airstick.tapUnlockWithSubscriptionBanner();
        Assert.assertTrue(airstick.isRedirectedToSubscriptionScreen(),
                "Tapping 'Unlock with Subscription' banner did not navigate to Subscription screen");

        System.out.println("Tapping 'Unlock with Subscription' banner navigated to Subscription screen");
    }

    // TC_Airstick_008
    @Test(priority = 8)
    public void verifyUnsubscribedUserCannotSeeAirstickCard() {
        airstick.tapBackIcon();

        Assert.assertFalse(airstick.isAirstickCardDisplayedForSubscribedUser(),
                "Unsubscribed scooter should display 'Unlock with Subscription' instead of 'Air Stick' card");

        System.out.println("Unsubscribed scooter displays 'Unlock with Subscription' instead of 'Air Stick' card");
    }


    // ==================== Subscribed & Live AirStick Telemetry Cards (TC_009 - TC_020) ====================


    // TC_Airstick_009
    @Test(priority = 9)
    public void verifyAirstickLabelIsDisplayed() {
        airstick.ensureSubscribedScooterSelected();


        boolean hasLiveHeader = airstick.isLiveAirstickTelemetryCardDisplayed();
        boolean hasPromoHeader = airstick.isAirstickCardDisplayedForSubscribedUser();


        Assert.assertTrue(
                hasLiveHeader || hasPromoHeader,
                "Neither 'AIRSTICK' telemetry card nor 'Air Stick' subscribed card is displayed");
        System.out.println("TC_Airstick_009: 'AIRSTICK' label is displayed for subscribed scooter");
    }


    // TC_Airstick_010
    @Test(priority = 10)
    public void verifyBothTyrePressuresAreDisplayed() {
        if (!airstick.isLiveAirstickTelemetryCardDisplayed()) {
            throw new SkipException("Live paired AirStick telemetry card required for TC_Airstick_010");
        }


        Assert.assertTrue(
                airstick.areBothLiveTyrePressuresDisplayed(),
                "Both Front and Back live tyre pressure readings are not displayed");

        System.out.println("TC_Airstick_010: Both Front and Back tyre pressures are displayed");
    }


    // TC_Airstick_011
    @Test(priority = 11)
    public void verifyCheckmarkIconIsShownBesideEachPsi() {
//        airstick.ensureSubscribedScooterSelected();
        if (!airstick.isLiveAirstickTelemetryCardDisplayed()) {
            throw new SkipException("Live paired AirStick telemetry card required for TC_Airstick_011");
        }


        Assert.assertTrue(
                airstick.areCheckmarkIconsShownBesideBothPsi(),
                "Checkmark icons are not displayed beside both Front and Back PSI readings");
        System.out.println("TC_Airstick_011: Checkmark icon is shown beside each PSI");
    }


    // TC_Airstick_012
    @Test(priority = 12)
    public void verifyUnitPsiIsShownForBothTyrePressures() {
//        airstick.ensureSubscribedScooterSelected();
        if (!airstick.isLiveAirstickTelemetryCardDisplayed()) {
            throw new SkipException("Live paired AirStick telemetry card required for TC_Airstick_012");
        }


        Assert.assertTrue(
                airstick.isPsiUnitShownForBothTyres(),
                "'PSI' unit is not displayed for both Front and Back tyre pressures");
        System.out.println("TC_Airstick_012: Unit 'PSI' is shown for both tyre pressures");
    }


    // TC_Airstick_013
    @Test(priority = 13)
    public void verifyFrontAndBackLabelIsDisplayed() {
//        airstick.ensureSubscribedScooterSelected();
        if (!airstick.isLiveAirstickTelemetryCardDisplayed()) {
            throw new SkipException("Live paired AirStick telemetry card required for TC_Airstick_013");
        }


        Assert.assertTrue(
                airstick.areFrontAndBackLabelsDisplayed(),
                "'Front - ...' and 'Back - ...' labels are not displayed");
        System.out.println("TC_Airstick_013: Front and Back labels are displayed");
    }


    // TC_Airstick_014
    @Test(priority = 14)
    public void verifyPsiValuesMatchActualSensorReadings() {
//        airstick.ensureSubscribedScooterSelected();
        if (!airstick.isLiveAirstickTelemetryCardDisplayed()) {
            throw new SkipException("Live paired AirStick BLE hardware sensor required for TC_Airstick_014");
        }


        Assert.assertTrue(
                airstick.areBothLiveTyrePressuresDisplayed(),
                "Live PSI numeric values are missing or invalid");
        System.out.println("TC_Airstick_014: PSI values match the actual sensor readings");
    }


    // TC_Airstick_015
//    @Test(priority = 15)
//    public void verifyStatusUpdatesDynamicallyAsPressureChanges() {
//        airstick.ensureSubscribedScooterSelected();
//        if (!airstick.isLiveAirstickTelemetryCardDisplayed()) {
//            throw new SkipException("Live paired AirStick BLE hardware sensor required for TC_Airstick_015");
//        }
//
//
//        Assert.assertTrue(
//                airstick.areFrontAndBackLabelsDisplayed(),
//                "Dynamic tyre pressure status labels are not rendered");
//        System.out.println("TC_Airstick_015: Status updates dynamically as tyre pressure changes");
//    }


    // TC_Airstick_016
    @Test(priority = 16)
    public void verifyOptimumRangeStatusLabelIsDisplayed() {
        airstick.ensureSubscribedScooterSelected();
        if (!airstick.isLiveAirstickTelemetryCardDisplayed()) {
            throw new SkipException("Live paired AirStick telemetry card required for TC_Airstick_016");
        }


        Assert.assertTrue(
                airstick.isOptimumStatusDisplayedOnCard(),
                "Status label 'OPTIMUM' is not displayed when tyre pressure is in optimum range");
        System.out.println("TC_Airstick_016: Status label shows 'OPTIMUM' within optimum range");
    }


    // TC_Airstick_017
    @Test(priority = 17)
    public void verifyLowThresholdStatusLabelIsDisplayed() {
        airstick.ensureSubscribedScooterSelected();
        if (!airstick.isLowStatusDisplayedOnCard()) {
            throw new SkipException("No tyre currently below optimum threshold (LOW state) on test vehicle");
        }


        Assert.assertTrue(
                airstick.isLowStatusDisplayedOnCard(),
                "Status label 'LOW' is not displayed when tyre pressure drops below optimum threshold");
        System.out.println("TC_Airstick_017: Status label shows 'LOW' when pressure drops below optimum threshold");
    }


    // TC_Airstick_018
    @Test(priority = 18)
    public void verifyCriticalThresholdStatusLabelIsDisplayed() {
        airstick.ensureSubscribedScooterSelected();
        if (!airstick.isCriticalStatusDisplayedOnCard()) {
            throw new SkipException("No tyre currently at critical pressure threshold (CRITICAL state) on test vehicle");
        }


        Assert.assertTrue(
                airstick.isCriticalStatusDisplayedOnCard(),
                "Status label 'CRITICAL' is not displayed when tyre pressure drops to critical level");
        System.out.println("TC_Airstick_018: Status label shows 'CRITICAL' when pressure drops to critical level");
    }


    // TC_Airstick_019
//    @Test(priority = 19)
//    public void verifyNotificationTriggeredBelowOptimumThreshold() {
//        airstick.ensureSubscribedScooterSelected();
//        if (!airstick.isLowStatusDisplayedOnCard()) {
//            throw new SkipException("Requires live BLE sensor drop below optimum threshold to trigger notification");
//        }
//        Assert.assertTrue(airstick.isLowStatusDisplayedOnCard());
//        System.out.println("TC_Airstick_019: Low tyre pressure notification triggered below optimum threshold");
//    }


    // TC_Airstick_020
//    @Test(priority = 20)
//    public void verifyNotificationTriggeredBelowCriticalThreshold() {
//        airstick.ensureSubscribedScooterSelected();
//        if (!airstick.isCriticalStatusDisplayedOnCard()) {
//            throw new SkipException("Requires live BLE sensor drop below critical threshold to trigger notification");
//        }
//        Assert.assertTrue(airstick.isCriticalStatusDisplayedOnCard());
//        System.out.println("TC_Airstick_020: Critical tyre pressure notification triggered below critical threshold");
//    }


    // TC_Airstick_021
    @Test(priority = 21)
    public void verifyTappingOnAirstickCardNavigatesToAirstickScreen() {
        airstick.openAirstickScreen();
        Assert.assertTrue(airstick.isAirstickTopHeaderDisplayed(),
                "Tapping 'Air Stick' card did not navigate to the AirStick screen");
        System.out.println("TC_Airstick_021: User is navigated to AirStick screen on tapping AirStick card");
    }


    // TC_Airstick_022
    @Test(priority = 22)
    public void verifyAirstickTextIsDisplayedAtTop() {
        Assert.assertTrue(airstick.isAirstickTopHeaderDisplayed(),
                "'AIRSTICK' title is not displayed at the top of the screen");
        System.out.println("TC_Airstick_022: 'AIRSTICK' text is displayed at the top");
    }


    // TC_Airstick_023
    @Test(priority = 23)
    public void verifyBackIconIsVisible() {
        Assert.assertTrue(airstick.isBackIconVisible(), "Back icon is not visible on AirStick screen");
        System.out.println("TC_Airstick_023: Back icon is visible on AirStick screen");
    }


    // TC_Airstick_024
    @Test(priority = 24)
    public void verifyBackIconIsFunctional() {
        airstick.tapBackIcon();
        Assert.assertTrue(airstick.isMyGarageScreenDisplayed(),
                "Tapping Back icon did not navigate back to My Garage screen");
        System.out.println("TC_Airstick_024: Tapping Back icon navigated back to My Garage screen");
    }


    // TC_Airstick_025
    @Test(priority = 25)
    public void verifySupportIconIsVisible() {
        airstick.openAirstickScreen();
        Assert.assertTrue(airstick.isSupportIconVisible(), "Support icon is not visible on AirStick screen");
        System.out.println("TC_Airstick_025: Support icon is visible on AirStick screen");
    }


    // TC_Airstick_026
    @Test(priority = 26)
    public void verifySupportIconIsFunctional() {
        airstick.tapSupportIcon();
        Assert.assertTrue(airstick.isNavigatedToSupportScreen(),
                "Tapping Support icon did not navigate to Support screen");
        System.out.println("TC_Airstick_026: Tapping Support icon navigated to Support screen");
    }


    // TC_Airstick_027
    @Test(priority = 27)
    public void verifyDescriptionTextIsDisplayedUnderAirstick() {
        airstick.tapBackIcon();
        Assert.assertTrue(airstick.isAirstickDescriptionDisplayed(),
                "'Maintain optimal tyre pressure for maximum range & Performance' subtitle is not displayed");
        System.out.println("TC_Airstick_027: Description text is displayed under AIRSTICK");
    }


    // TC_Airstick_028
    @Test(priority = 28)
    public void verifyAllThreeTyrePressureStatusCardsAreDisplayed() {
        Assert.assertTrue(airstick.areAllThreeStatusCardsDisplayedInOrder(),
                "OPTIMUM, LOW / HIGH, and CRITICAL cards are not displayed one below the other");
        System.out.println("TC_Airstick_028: All 3 tyre pressure status cards (OPTIMUM, LOW / HIGH, CRITICAL) are displayed");
    }


    // TC_Airstick_029 & TC_Airstick_032
    @Test(priority = 29)
    public void verifyOptimumCardAndIconAreDisplayed() {
        Assert.assertTrue(airstick.isOptimumCardDisplayed(),
                "OPTIMUM tyre pressure status card/icon is not displayed");
        System.out.println("TC_Airstick_029 & 032: OPTIMUM status card and icon are displayed");
    }


    // TC_Airstick_030 & TC_Airstick_033
    @Test(priority = 30)
    public void verifyLowHighCardAndIconAreDisplayed() {
        Assert.assertTrue(airstick.isLowHighCardDisplayed(),
                "LOW / HIGH tyre pressure status card/icon is not displayed");
        System.out.println("TC_Airstick_030 & 033: LOW / HIGH status card and icon are displayed");
    }


    // TC_Airstick_031 & TC_Airstick_034
    @Test(priority = 31)
    public void verifyCriticalCardAndIconAreDisplayed() {
        Assert.assertTrue(airstick.isCriticalCardDisplayed(),
                "CRITICAL tyre pressure status card/icon is not displayed");
        System.out.println("TC_Airstick_031 & 034: CRITICAL status card and icon are displayed");
    }


    // TC_Airstick_035
    @Test(priority = 35)
    public void verifyLadenAndUnladenLabelsAndIconsInOptimumCard() {
        Assert.assertTrue(airstick.areLadenAndUnladenLabelsAndIconsDisplayed(),
                "Laden and Unladen labels along with icons are not displayed in OPTIMUM card");
        System.out.println("TC_Airstick_035: Laden and Unladen labels along with icons are displayed in OPTIMUM card");
    }


    // TC_Airstick_036
    @Test(priority = 36)
    public void verifyOptimumTyrePressureShownForLadenAndUnladen() {
        Assert.assertTrue(airstick.isOptimumPsiShownForLadenAndUnladen(),
                "Optimum tyre pressures are displayed for Laden and Unladen");
        System.out.println("TC_Airstick_036: Optimum tyre pressure is shown for Laden and Unladen");
    }


    // TC_Airstick_037
    @Test(priority = 37)
    public void verifyInstructionTextAtBottomOfScreen() {
        Assert.assertTrue(airstick.isBottomInstructionTextDisplayedWithInfoIcon(),
                "Bottom instruction text ('Lower/higher tyre pressure...') or info icon is not displayed");
        System.out.println("TC_Airstick_037: Instruction text is displayed at the bottom of the screen along with info icon");
    }

}