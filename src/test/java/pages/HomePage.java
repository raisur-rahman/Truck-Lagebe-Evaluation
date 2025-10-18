package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class HomePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By UNIQUE_ELEMENT = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Home\")"
    );
    private final By PROFILE_BUTTON = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Profile\")"
    );
    private final By TRIP_BUTTON = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Trip\")"
    );

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isOpen() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(UNIQUE_ELEMENT));
            boolean visible = element.isDisplayed();
            System.out.println("[HomePage] Home screen visible: " + visible);
            return visible;
        } catch (Exception e) {
            System.out.println("[HomePage] Home screen not visible: " + e.getMessage());
            return false;
        }
    }

    public void goToProfile() {
        try {
            WebElement profileBtn = wait.until(ExpectedConditions.elementToBeClickable(PROFILE_BUTTON));
            profileBtn.click();
            System.out.println("[HomePage] Tapped on 'Profile' button.");
        } catch (Exception e) {
            System.out.println("[HomePage] Failed to tap on 'Profile' button: " + e.getMessage());
            Assert.fail("Failed to tap on 'Profile' button: " + e.getMessage());
        }
    }

    public void goToTrip() {
        try {
            WebElement tripBtn = wait.until(ExpectedConditions.elementToBeClickable(TRIP_BUTTON));
            tripBtn.click();
            System.out.println("[HomePage] Tapped on 'Trip' button.");
        } catch (Exception e) {
            System.out.println("[HomePage] Failed to tap on 'Trip' button: " + e.getMessage());
            Assert.fail("Failed to tap on 'Trip' button: " + e.getMessage());
        }
    }
}
