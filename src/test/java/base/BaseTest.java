package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BaseTest {

    protected AndroidDriver driver;
    private static final String SCREENSHOT_DIR = System.getProperty("user.dir") + "/screenshots";

    public AndroidDriver getDriver() {
        return driver;
    }

    @BeforeClass(alwaysRun = true)
    public void setUp(ITestContext context) throws MalformedURLException {
        UiAutomator2Options opts = new UiAutomator2Options();


        String device = getConfig("DEVICE_NAME", "Samsung Galaxy Device");
        String udid = getConfig("DEVICE_UDID", "R58TA0G65VM"); // from adb devices
        String serverUrl = getConfig("APPIUM_SERVER", "http://127.0.0.1:4723/");
        String appPackage = getConfig("APP_PACKAGE", "tg.truckuser");
        String appActivity = getConfig("APP_ACTIVITY", "tg.truckuser.MainActivity");

        opts.setPlatformName("Android");
        opts.setAutomationName("UiAutomator2");
        opts.setDeviceName(device);
        opts.setUdid(udid);
        opts.setAppPackage(appPackage);
        opts.setAppActivity(appActivity);
        opts.setNewCommandTimeout(Duration.ofSeconds(180));
        opts.setAutoGrantPermissions(true);
        opts.setCapability("autoAcceptAlerts", true);
        opts.setNoReset(true);
        opts.setFullReset(false);

        driver = new AndroidDriver(new URL(serverUrl), opts);
        context.setAttribute("driver", driver);

        new File(SCREENSHOT_DIR).mkdirs();

        System.out.println("Driver started with appPackage: " + appPackage + " and activity: " + appActivity);
        Allure.addAttachment("Driver Setup", "Started with appPackage: " + appPackage + " and activity: " + appActivity);
    }

    @AfterMethod(alwaysRun = true)
    public void attachScreenshotOnFailure(ITestResult result) {
        if (driver == null || result.getStatus() != ITestResult.FAILURE) return;

        String method = result.getMethod().getMethodName();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String fileName = method + "-" + timestamp + "-screenshot.png";
        File screenshotFile = new File(SCREENSHOT_DIR, fileName);

        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(method + " (screenshot)", new ByteArrayInputStream(png));
            Files.write(screenshotFile.toPath(), png);
            System.out.println("Screenshot saved: " + screenshotFile.getAbsolutePath());
        } catch (Throwable t) {
            System.out.println("⚠ Failed to capture/attach screenshot: " + t.getMessage());
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            try {
                System.out.println("Closing the app and quitting driver...");
                String appPackage = driver.getCapabilities().getCapability("appPackage").toString();
                if (appPackage != null) {
                    driver.terminateApp(appPackage);
                    System.out.println("✅ App terminated: " + appPackage);
                }

                driver.quit();
                System.out.println("✅ Driver quit successfully.");

            } catch (Exception e) {
                System.out.println("⚠ Error while closing app or quitting driver: " + e.getMessage());
                try {
                    driver.quit();
                    System.out.println("⚠ Forced driver quit executed.");
                } catch (Exception ignored) {
                    System.out.println("⚠ Force quit attempt failed.");
                }
            } finally {
                driver = null;
            }
        } else {
            System.out.println("⚠ No active driver found to close.");
        }
    }

    protected void captureScreenshot(String name) {
        if (driver == null) return;
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(name, new ByteArrayInputStream(png));
        } catch (Exception e) {
            System.out.println("⚠ Failed to capture screenshot: " + e.getMessage());
        }
    }

    private String getConfig(String key, String fallback) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isEmpty()) return sys;
        String env = System.getenv(key);
        if (env != null && !env.isEmpty()) return env;
        return fallback;
    }
}
