package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class TripPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By UNIQUE_ELEMENT = AppiumBy.androidUIAutomator("new UiSelector().text(\"Current Trip\")");
    private final By NEW_TRIP_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Create new trip\")");
    private final By LOAD_LOCATION_FIELD = AppiumBy.androidUIAutomator("new UiSelector().text(\"Load Location\")");
    private final By LOAD_LOCATION_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"MOHAKHALI DOHS\")");
    private final By UNLOAD_LOCATION_FIELD = AppiumBy.androidUIAutomator("new UiSelector().text(\"Unload Location\")");
    private final By UNLOAD_LOCATION_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Rangpur Sadar\")");
    private final By ADD_TRUCK_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"7 Feet 1 Ton (Covered)\")");
    private final By CONTINUE_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Continue\")");
    private final By DATE_AND_TIME_POPUP = AppiumBy.androidUIAutomator("new UiSelector().text(\"Load Date & Time\")");
    private final By DATE_AND_TIME_CONTINUE_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Continue\").instance(0)");
    private final By PROD_TYPE_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Select\")");
    private final By SELECT_PROD_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Electrical Equipment / Electronic Device\")");
    private final By PROD_DESCRIPTION_FIELD = AppiumBy.androidUIAutomator("new UiSelector().text(\"Write in details\")");
    private final By REVIEW_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Review\")");
    private final By REVIEW_POPUP = AppiumBy.androidUIAutomator("new UiSelector().text(\"Change\")");
    private final By CONFIRM_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Confirm\")");
    private final By TIMER_POPUP = AppiumBy.androidUIAutomator("new UiSelector().text(\"The trip is published for 20 minutes\")");
    private final By GOT_IT_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Got It\")");
    private final By SUCCESS_ELEMENT = AppiumBy.androidUIAutomator("new UiSelector().text(\"Bid Ongoing\")");
    private final By DRAWER_ELEMENT = AppiumBy.androidUIAutomator("new UiSelector().text(\"BIDDING\")");
    private final By CANCEL_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Cancel\")");
    private final By CANCEL_POPUP = AppiumBy.androidUIAutomator("new UiSelector().text(\"Cancel this trip?\")");
    private final By YES_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Yes\")");
    private final By CANCELLATION_REASON_POPUP = AppiumBy.androidUIAutomator("new UiSelector().text(\"Cancellation Reason\")");
    private final By CANCELLATION_REASON_OPTION = AppiumBy.androidUIAutomator("new UiSelector().text(\"Testing the app\")");
    private final By CANCEL_TRIP_BUTTON = AppiumBy.androidUIAutomator("new UiSelector().text(\"Cancel Trip\")");


    public TripPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    public boolean isOpen() {
        try {
            WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(UNIQUE_ELEMENT));
            boolean visible = label.isDisplayed();
            System.out.println("[TripPage] Trip page visible: " + visible);
            return visible;
        } catch (Exception e) {
            System.out.println("[TripPage] Trip page not visible: " + e.getMessage());
            return false;
        }
    }

    public void tapNewTrip() {
        try {
            WebElement newTripBtn = wait.until(ExpectedConditions.elementToBeClickable(NEW_TRIP_BUTTON));
            newTripBtn.click();
            System.out.println("[TripPage] Tapped 'Create new trip'.");
        } catch (Exception e) {
            System.out.println("[TripPage] Failed to tap 'Create new trip': " + e.getMessage());
            Assert.fail("Failed to tap 'Create new trip': " + e.getMessage());
        }
    }

    public void setLoadLocation(String startLocation) {
        try {
            WebElement field = wait.until(ExpectedConditions.elementToBeClickable(LOAD_LOCATION_FIELD));
            field.click();
            field.sendKeys(startLocation);
            wait.until(ExpectedConditions.elementToBeClickable(LOAD_LOCATION_BUTTON)).click();
            System.out.println("[TripPage] Load Location set to: " + startLocation);
        } catch (Exception e) {
            System.out.println("[TripPage] Failed to set Load Location: " + e.getMessage());
            Assert.fail("Failed to set Load Location: " + e.getMessage());
        }
    }

    public void setUnloadLocation(String endLocation) {
        try {
            WebElement field = wait.until(ExpectedConditions.elementToBeClickable(UNLOAD_LOCATION_FIELD));
            field.click();
            field.sendKeys(endLocation);
            wait.until(ExpectedConditions.elementToBeClickable(UNLOAD_LOCATION_BUTTON)).click();
            System.out.println("[TripPage] Unload Location set to: " + endLocation);
        } catch (Exception e) {
            System.out.println("[TripPage] Failed to set Unload Location: " + e.getMessage());
            Assert.fail("Failed to set Unload Location: " + e.getMessage());
        }
    }

    public void selectTruck() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(ADD_TRUCK_BUTTON)).click();
            System.out.println("[TripPage] Selected truck type.");
            wait.until(ExpectedConditions.elementToBeClickable(CONTINUE_BUTTON)).click();
            System.out.println("[TripPage] Continued after truck selection.");
        } catch (Exception e) {
            System.out.println("[TripPage] Failed to select truck: " + e.getMessage());
            Assert.fail("Failed to select truck: " + e.getMessage());
        }
    }

    public boolean checkDateTimePopupAndContinue() {
        try {
            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(DATE_AND_TIME_POPUP));
            boolean visible = popup.isDisplayed();
            if (visible) {
                wait.until(ExpectedConditions.elementToBeClickable(DATE_AND_TIME_CONTINUE_BUTTON)).click();
                System.out.println("[TripPage] Confirmed 'Load Date & Time' popup.");
            }
            return visible;
        } catch (Exception e) {
            System.out.println("[TripPage] Failed to handle Date & Time popup: " + e.getMessage());
            return false;
        }
    }

    public void chooseProductType() {
        try {
            WebElement selectField = wait.until(ExpectedConditions.elementToBeClickable(PROD_TYPE_BUTTON));
            selectField.click();
            wait.until(ExpectedConditions.elementToBeClickable(SELECT_PROD_BUTTON)).click();
            System.out.println("[TripPage] Selected product type: Electrical Equipment / Electronic Device.");
        } catch (Exception e) {
            System.out.println("[TripPage] Failed to choose product type: " + e.getMessage());
            Assert.fail("Failed to choose product type: " + e.getMessage());
        }
    }

    public void enterProductDescription(String text) {
        try {
            WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(PROD_DESCRIPTION_FIELD));
            field.sendKeys(text);
            System.out.println("[TripPage] Entered product description: " + text);
        } catch (Exception e) {
            System.out.println("[TripPage] Failed to enter product description: " + e.getMessage());
            Assert.fail("Failed to enter product description: " + e.getMessage());
        }
    }

    public boolean openReviewPopup() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(REVIEW_BUTTON)).click();
            WebElement reviewPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(REVIEW_POPUP));
            boolean visible = reviewPopup.isDisplayed();
            System.out.println("[TripPage] Opened Review popup: " + visible);
            return visible;
        } catch (Exception e) {
            System.out.println("[TripPage] Failed to open Review popup: " + e.getMessage());
            return false;
        }
    }

    public boolean confirmTrip() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_BUTTON)).click();
            System.out.println("[TripPage] Tapped 'Confirm' to finalize the trip.");
            WebElement timerPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(TIMER_POPUP));
            Assert.assertTrue(timerPopup.isDisplayed(), "❌ Timer popup not displayed after confirming trip.");
            System.out.println("[TripPage] Timer popup displayed: 'The trip is published for 20 minutes'.");
            WebElement gotItBtn = wait.until(ExpectedConditions.elementToBeClickable(GOT_IT_BUTTON));
            gotItBtn.click();
            System.out.println("[TripPage] Clicked on 'Got It' button in timer popup.");
            System.out.println("[TripPage] Waiting for 'Bid Ongoing' element to appear...");
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(30));
            WebElement success = shortWait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_ELEMENT));
            boolean confirmed = success.isDisplayed();
            Assert.assertTrue(confirmed, "❌ Success element not visible after clicking 'Got It'.");
            System.out.println("[TripPage] ✅ Trip confirmed successfully, 'Bid Ongoing' visible.");
            return confirmed;
        } catch (Exception e) {
            System.out.println("[TripPage] ❌ Failed to confirm trip or handle popup: " + e.getMessage());
            return false;
        }
    }

    public boolean cancelTrip() {
        try {
            swipe(DRAWER_ELEMENT);
            System.out.println("[TripPage] Swiped screen to reveal 'Cancel' Button.");
            WebElement cancelButton = wait.until(ExpectedConditions.elementToBeClickable(CANCEL_BUTTON));
            cancelButton.click();
            System.out.println("[TripPage] Tapped on 'Cancel' button.");
            WebElement cancelPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(CANCEL_POPUP));
            Assert.assertTrue(cancelPopup.isDisplayed(), "❌ Cancel popup not visible.");
            System.out.println("[TripPage] 'Cancel this trip?' popup visible.");
            WebElement yesButton = wait.until(ExpectedConditions.elementToBeClickable(YES_BUTTON));
            yesButton.click();
            System.out.println("[TripPage] Clicked on 'Yes' to confirm trip cancellation.");
            WebElement reasonPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(CANCELLATION_REASON_POPUP));
            Assert.assertTrue(reasonPopup.isDisplayed(), "❌ Cancellation Reason popup not displayed.");
            System.out.println("[TripPage] 'Cancellation Reason' popup displayed.");
            WebElement reasonOption = wait.until(ExpectedConditions.elementToBeClickable(CANCELLATION_REASON_OPTION));
            reasonOption.click();
            System.out.println("[TripPage] Selected cancellation reason: 'Testing the app'.");
            WebElement cancelTripBtn = wait.until(ExpectedConditions.elementToBeClickable(CANCEL_TRIP_BUTTON));
            cancelTripBtn.click();
            System.out.println("[TripPage] Clicked on 'Cancel Trip' to finalize cancellation.");
            HomePage homePage = new HomePage(driver);
            boolean homeVisible = homePage.isOpen();
            Assert.assertTrue(homeVisible, "❌ Home page not visible after cancelling trip.");
            System.out.println("[TripPage] ✅ Trip cancelled successfully and returned to Home Page.");
            return homeVisible;
        } catch (Exception e) {
            System.out.println("[TripPage] ❌ Failed to cancel trip: " + e.getMessage());
            return false;
        }
    }
    public void swipe(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            System.out.println("[TripPage] Swiping screen towards element: " + locator.toString());
            int screenHeight = driver.manage().window().getSize().getHeight();
            int screenWidth = driver.manage().window().getSize().getWidth();
            int startX = screenWidth / 2;
            int startY = (int) (screenHeight * 0.8);
            int endY = (int) (screenHeight * 0.2);
            org.openqa.selenium.interactions.PointerInput finger =
                    new org.openqa.selenium.interactions.PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");
            org.openqa.selenium.interactions.Sequence swipe = new org.openqa.selenium.interactions.Sequence(finger, 1);

            swipe.addAction(finger.createPointerMove(Duration.ZERO, org.openqa.selenium.interactions.PointerInput.Origin.viewport(), startX, startY));
            swipe.addAction(finger.createPointerDown(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), org.openqa.selenium.interactions.PointerInput.Origin.viewport(), startX, endY));
            swipe.addAction(finger.createPointerUp(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(java.util.Collections.singletonList(swipe));
            System.out.println("[TripPage] Swipe performed successfully.");

        } catch (Exception e) {
            System.out.println("[TripPage] ❌ Failed to perform swipe: " + e.getMessage());
            Assert.fail("Failed to swipe screen: " + e.getMessage());
        }
    }


}