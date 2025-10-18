package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OnboardingPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By APP_LOGO = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.ImageView\")"
    );

    public OnboardingPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isLogoVisible() {
        try {
            WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(APP_LOGO));
            boolean visible = logo.isDisplayed();
            System.out.println("[OnboardingPage] App logo visible: " + visible);
            return visible;
        } catch (Exception e) {
            System.out.println("[OnboardingPage] App logo not visible: " + e.getMessage());
            return false;
        }
    }
}