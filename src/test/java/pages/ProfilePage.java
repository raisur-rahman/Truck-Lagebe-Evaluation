package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ProfilePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By UNIQUE_ELEMENT = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Settings\")"
    );
    private final By LOGOUT_OPTION = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Logout\")"
    );
    private final By LOGOUT_POPUP = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Want to Logout?\")"
    );
    private final By LOGOUT_BUTTON = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Logout\")"
    );

    public ProfilePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isOpen() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(UNIQUE_ELEMENT));
            boolean visible = element.isDisplayed();
            System.out.println("[ProfilePage] Profile page visible: " + visible);
            return visible;
        } catch (Exception e) {
            System.out.println("[ProfilePage] Profile page not visible: " + e.getMessage());
            return false;
        }
    }

    public void tapLogoutOptions() {
        try {
            WebElement logoutOption = wait.until(ExpectedConditions.elementToBeClickable(LOGOUT_OPTION));
            logoutOption.click();
            System.out.println("[ProfilePage] Tapped on 'Logout' option.");
        } catch (Exception e) {
            System.out.println("[ProfilePage] Failed to tap 'Logout' option: " + e.getMessage());
            Assert.fail("Failed to tap on Logout option: " + e.getMessage());
        }
    }

    public boolean isPopupVisible() {
        try {
            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(LOGOUT_POPUP));
            boolean visible = popup.isDisplayed();
            System.out.println("[ProfilePage] Logout popup visible: " + visible);
            return visible;
        } catch (Exception e) {
            System.out.println("[ProfilePage] Logout popup not visible: " + e.getMessage());
            return false;
        }
    }

    public void tapLogout() {
        try {
            WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON));
            logoutButton.click();
            System.out.println("[ProfilePage] Confirmed logout on popup.");
        } catch (Exception e) {
            System.out.println("[ProfilePage] Failed to confirm logout: " + e.getMessage());
            Assert.fail("Failed to tap on Logout: " + e.getMessage());
        }
    }
}