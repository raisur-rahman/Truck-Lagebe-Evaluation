package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;


    private final By UNIQUE_ELEMENT = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Continue with Facebook\")"
    );
    private final By GOOGLE_BUTTON = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Continue with Google\")"
    );
    private final By EN_LANGUAGE_BUTTON = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"En\")"
    );
    private final By EN_LANGUAGE_CHECK = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Your Mobile Number\")"
    );


    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isOpen() {
        try {
            WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(UNIQUE_ELEMENT));
            boolean visible = button.isDisplayed();
            System.out.println("[LoginPage] Login screen visible: " + visible);
            return visible;
        } catch (Exception e) {
            System.out.println("[LoginPage] Login screen not visible: " + e.getMessage());
            return false;
        }
    }

    public void tapEnglishLanguageButton() {
        try {
            WebElement enButton = wait.until(ExpectedConditions.elementToBeClickable(EN_LANGUAGE_BUTTON));
            enButton.click();
            System.out.println("[LoginPage] Tapped on 'English (En)' language button.");
        } catch (Exception e) {
            System.out.println("[LoginPage] Failed to tap on English button: " + e.getMessage());
            Assert.fail("Failed to tap on English language button: " + e.getMessage());
        }
    }

    public boolean isEnglishLanguageVisible() {
        try {
            WebElement enCheck = wait.until(ExpectedConditions.visibilityOfElementLocated(EN_LANGUAGE_CHECK));
            boolean visible = enCheck.isDisplayed();
            System.out.println("[LoginPage] English language visible: " + visible);
            return visible;
        } catch (Exception e) {
            System.out.println("[LoginPage] English text not visible: " + e.getMessage());
            return false;
        }
    }

    public void tapContinueWithGoogle() {
        try {
            WebElement googleBtn = wait.until(ExpectedConditions.elementToBeClickable(GOOGLE_BUTTON));
            googleBtn.click();
            System.out.println("[LoginPage] Tapped on 'Continue with Google' button.");
        } catch (Exception e) {
            System.out.println("[LoginPage] Failed to tap on 'Continue with Google': " + e.getMessage());
            Assert.fail("Failed to tap on 'Continue with Google' button: " + e.getMessage());
        }
    }
}