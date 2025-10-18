package tests;

import base.BaseTest;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;


public class TripTest extends BaseTest {

    @Test(description = "Verify full UI flow: onboarding → login → create trip")
    public void verifyUIAndAddTrips() {

        OnboardingPage onboardingPage = stepOpenOnboarding();
        stepVerifyLogoVisible(onboardingPage);

        LoginPage loginPage = stepOpenLoginPage();
        stepSelectEnglishLanguage(loginPage);
        stepTapContinueWithGoogle(loginPage);

        HomePage homePage = stepVerifyHomePageOpened();
        TripPage tripPage = stepOpenTripPage(homePage);

        stepVerifyTripPageOpen(tripPage);
        stepCreateNewTrip(tripPage);
        stepFillTripDetails(tripPage);
        stepConfirmTrip(tripPage);
        stepCancelTrip(tripPage);

        stepLogoutFlow(homePage);
        System.out.println("✅ Trip creation and logout flow executed successfully.");
    }

    @Step("Open onboarding page")
    private OnboardingPage stepOpenOnboarding() {
        System.out.println("[Step] Opening onboarding page...");
        OnboardingPage onboardingPage = new OnboardingPage(driver);
        Assert.assertTrue(onboardingPage.isLogoVisible(), "❌ Onboarding logo not visible.");
        captureScreenshot("Onboarding_Page");
        System.out.println("✅ Onboarding page opened.");
        return onboardingPage;
    }

    @Step("Verify app logo visibility on onboarding screen")
    private void stepVerifyLogoVisible(OnboardingPage onboardingPage) {
        System.out.println("[Step] Verifying app logo...");
        boolean visible = onboardingPage.isLogoVisible();
        captureScreenshot("Onboarding_Logo");
        Assert.assertTrue(visible, "❌ App logo not visible on onboarding screen.");
        System.out.println("✅ Logo visible on onboarding screen.");
    }

    @Step("Open Login Page and verify visibility")
    private LoginPage stepOpenLoginPage() {
        System.out.println("[Step] Waiting for Login Page to open...");
        sleep(5000);
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isOpen(), "❌ Login page not visible after waiting.");
        captureScreenshot("Login_Page");
        System.out.println("✅ Login Page opened successfully.");
        return loginPage;
    }

    @Step("Select English language on login screen")
    private void stepSelectEnglishLanguage(LoginPage loginPage) {
        System.out.println("[Step] Selecting English language...");
        loginPage.tapEnglishLanguageButton();
        Assert.assertTrue(loginPage.isEnglishLanguageVisible(), "❌ English language not visible after selection.");
        System.out.println("✅ English language selected.");
    }

    @Step("Tap on 'Continue with Google'")
    private void stepTapContinueWithGoogle(LoginPage loginPage) {
        System.out.println("[Step] Tapping 'Continue with Google'...");
        loginPage.tapContinueWithGoogle();
        System.out.println("✅ Google login button tapped.");
    }

    @Step("Verify Home Page opened after login")
    private HomePage stepVerifyHomePageOpened() {
        System.out.println("[Step] Waiting for Home Page to load...");
        sleep(7000);
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isOpen(), "❌ Home Page not opened after login.");
        captureScreenshot("Home_Page");
        System.out.println("✅ Home Page opened successfully.");
        return homePage;
    }

    @Step("Open Trip Page from Home")
    private TripPage stepOpenTripPage(HomePage homePage) {
        System.out.println("[Step] Navigating to Trip Page...");
        homePage.goToTrip();
        sleep(5000);
        TripPage tripPage = new TripPage(driver);
        Assert.assertTrue(tripPage.isOpen(), "❌ Trip Page not opened after navigation.");
        captureScreenshot("Trip_Page");
        System.out.println("✅ Trip Page opened successfully.");
        return tripPage;
    }

    @Step("Verify Trip Page UI is visible")
    private void stepVerifyTripPageOpen(TripPage tripPage) {
        System.out.println("[Step] Checking if Trip Page UI is visible...");
        Assert.assertTrue(tripPage.isOpen(), "❌ Trip Page elements are not visible.");
        System.out.println("✅ Trip Page UI verified successfully.");
    }

    @Step("Create a new trip")
    private void stepCreateNewTrip(TripPage tripPage) {
        System.out.println("[Step] Creating a new trip...");
        tripPage.tapNewTrip();
        captureScreenshot("Trip_New");
        System.out.println("✅ 'Create New Trip' tapped successfully.");
    }

    @Step("Fill in trip details and verify popups")
    private void stepFillTripDetails(TripPage tripPage) {
        System.out.println("[Step] Filling trip details...");
        tripPage.setLoadLocation("Mohakhali");
        tripPage.setUnloadLocation("Rangpur sadar");
        tripPage.selectTruck();

        boolean popupVisible = tripPage.checkDateTimePopupAndContinue();
        Assert.assertTrue(popupVisible, "❌ 'Load Date & Time' popup not displayed.");

        tripPage.chooseProductType();
        tripPage.enterProductDescription("অ্যাপ টেস্ট করছিলাম");

        boolean reviewVisible = tripPage.openReviewPopup();
        Assert.assertTrue(reviewVisible, "❌ Review popup not displayed.");

        captureScreenshot("Trip_Filled");
        System.out.println("✅ Trip details filled successfully.");
    }

    @Step("Confirm and verify trip creation success")
    private void stepConfirmTrip(TripPage tripPage) {
        System.out.println("[Step] Confirming trip...");
        boolean confirmed = tripPage.confirmTrip();
        captureScreenshot("Trip_Confirmed");
        Assert.assertTrue(confirmed, "❌ Trip not confirmed successfully (Expected 'Bid Ongoing').");
        System.out.println("✅ Trip confirmed successfully.");
    }
    @Step("Cancel the created trip and return to Home Page")
    private void stepCancelTrip(TripPage tripPage) {
        System.out.println("[Step] Cancelling trip...");
        boolean cancelled = tripPage.cancelTrip();
        captureScreenshot("Trip_Cancelled");
        Assert.assertTrue(cancelled, "❌ Trip not cancelled successfully.");
        System.out.println("✅ Trip cancelled successfully and Home Page opened.");
    }
    @Step("Logout after trip creation")
    private void stepLogoutFlow(HomePage homePage) {
        System.out.println("[Step] Starting logout flow...");
        homePage.goToProfile();
        sleep(4000);

        ProfilePage profilePage = new ProfilePage(driver);
        Assert.assertTrue(profilePage.isOpen(), "❌ Profile page not opened for logout.");

        profilePage.tapLogoutOptions();
        sleep(2000);
        Assert.assertTrue(profilePage.isPopupVisible(), "❌ Logout popup not visible.");

        profilePage.tapLogout();
        sleep(4000);

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isOpen(), "❌ Login page not visible after logout.");
        captureScreenshot("Logout_Success");
        System.out.println("✅ Logout completed successfully.");
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
