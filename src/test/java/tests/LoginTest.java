package tests;

import base.BaseTest;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.OnboardingPage;
import pages.LoginPage;
import pages.HomePage;
import pages.ProfilePage;

public class LoginTest extends BaseTest {

    @Test(description = "Verify full login flow and logout: onboarding → login → Google → home → profile → logout → login page")
    public void testLoginFlowAndLogout() {

        OnboardingPage onboard = stepOpenOnboarding();
        stepVerifyLogoVisible(onboard);

        LoginPage loginPage = stepOpenLoginPage();
        stepSelectEnglishLanguage(loginPage);
        stepTapContinueWithGoogle(loginPage);

        HomePage homePage = stepVerifyHomePageOpened();
        ProfilePage profilePage = stepOpenProfilePage(homePage);

        stepTapLogoutOption(profilePage);
        stepVerifyLogoutPopup(profilePage);
        stepConfirmLogout(profilePage);
        stepVerifyLoginPageOpenedAfterLogout();

        System.out.println("✅ Login and logout flow executed successfully.");
    }

    @Step("Open onboarding page")
    private OnboardingPage stepOpenOnboarding() {
        System.out.println("[Step] Opening onboarding page...");
        return new OnboardingPage(driver);
    }

    @Step("Verify logo is visible on onboarding page")
    private void stepVerifyLogoVisible(OnboardingPage onboard) {
        System.out.println("[Step] Checking app logo visibility...");
        Assert.assertTrue(onboard.isLogoVisible(), "❌ App logo not visible on onboarding screen.");
        captureScreenshot("Onboarding_Logo");
        System.out.println("✅ App logo visible.");
    }

    @Step("Verify Login Page is visible")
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
        System.out.println("✅ English language selected successfully.");
    }

    @Step("Tap on 'Continue with Google'")
    private void stepTapContinueWithGoogle(LoginPage loginPage) {
        System.out.println("[Step] Tapping 'Continue with Google'...");
        loginPage.tapContinueWithGoogle();
        System.out.println("✅ Google login tapped successfully.");
    }

    @Step("Verify Home Page is opened after login")
    private HomePage stepVerifyHomePageOpened() {
        System.out.println("[Step] Waiting for Home Page to load...");
        sleep(7000);
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isOpen(), "❌ Home Page not opened after Google login.");
        captureScreenshot("Home_Page");
        System.out.println("✅ Home Page opened successfully.");
        return homePage;
    }

    @Step("Open Profile Page from Home")
    private ProfilePage stepOpenProfilePage(HomePage homePage) {
        System.out.println("[Step] Opening Profile page...");
        homePage.goToProfile();
        sleep(4000);
        ProfilePage profilePage = new ProfilePage(driver);
        Assert.assertTrue(profilePage.isOpen(), "❌ Profile Page not opened after tapping Profile.");
        captureScreenshot("Profile_Page");
        System.out.println("✅ Profile Page opened successfully.");
        return profilePage;
    }

    @Step("Tap on Logout option")
    private void stepTapLogoutOption(ProfilePage profilePage) {
        System.out.println("[Step] Tapping Logout option...");
        profilePage.tapLogoutOptions();
    }

    @Step("Verify Logout popup appears")
    private void stepVerifyLogoutPopup(ProfilePage profilePage) {
        System.out.println("[Step] Checking Logout popup visibility...");
        sleep(2000);
        Assert.assertTrue(profilePage.isPopupVisible(), "❌ Logout popup not visible after tapping Logout option.");
        captureScreenshot("Logout_Popup");
        System.out.println("✅ Logout popup visible.");
    }

    @Step("Confirm Logout from popup")
    private void stepConfirmLogout(ProfilePage profilePage) {
        System.out.println("[Step] Confirming logout...");
        profilePage.tapLogout();
        sleep(4000);
        System.out.println("✅ Logout confirmed.");
    }

    @Step("Verify Login Page appears after logout")
    private void stepVerifyLoginPageOpenedAfterLogout() {
        System.out.println("[Step] Verifying Login Page after logout...");
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isOpen(), "❌ Login Page not visible after logout.");
        captureScreenshot("Login_After_Logout");
        System.out.println("✅ Successfully logged out and Login Page is visible.");
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}