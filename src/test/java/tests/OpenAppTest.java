package tests;

import base.BaseTest;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.OnboardingPage;
import pages.LoginPage;

public class OpenAppTest extends BaseTest {

    @Test(description = "Verify app opens, logo and Login Page is displayed")
    public void verifyAppLaunchAndLogin() {

        OnboardingPage onboard = stepOpenOnboard();
        stepVerifyLogo(onboard);

        LoginPage loginPage = new LoginPage(driver);
        stepVerifyLoginPage(loginPage);

        System.out.println("✅ App launch and login screen verification completed successfully.");
    }

    @Step("Open onboarding page")
    private OnboardingPage stepOpenOnboard() {
        System.out.println("[Step] Opening Onboarding page...");
        return new OnboardingPage(driver);
    }

    @Step("Verify app logo is visible on onboarding screen")
    private void stepVerifyLogo(OnboardingPage onboard) {
        System.out.println("[Step] Checking if app logo is visible...");
        boolean visible = onboard.isLogoVisible();
        captureScreenshot("Onboarding_Logo");
        Assert.assertTrue(visible, "❌ App logo not visible on onboarding screen.");
        System.out.println("✅ Logo visible on onboarding screen.");
    }

    @Step("Verify login page is visible (Facebook button displayed)")
    private void stepVerifyLoginPage(LoginPage loginPage) {
        System.out.println("[Step] Checking if Login page is visible...");
        boolean open = loginPage.isOpen();
        captureScreenshot("Login_Page");
        Assert.assertTrue(open, "❌ Login page did not open successfully.");
        System.out.println("✅ Login page opened successfully.");
    }
}