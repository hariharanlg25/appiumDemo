package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class DialerPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;
    private static final Logger log = LogManager.getLogger(DialerPage.class);

    private static final Map<String, String> KEY_RESOURCE_IDS = Map.ofEntries(
        Map.entry("0", "com.google.android.dialer:id/zero"),
        Map.entry("1", "com.google.android.dialer:id/one"),
        Map.entry("2,ABC", "com.google.android.dialer:id/two"),
        Map.entry("3,DEF", "com.google.android.dialer:id/three"),
        Map.entry("4,GHI", "com.google.android.dialer:id/four"),
        Map.entry("5,JKL", "com.google.android.dialer:id/five"),
        Map.entry("6,MNO", "com.google.android.dialer:id/six"),
        Map.entry("7,PQRS", "com.google.android.dialer:id/seven"),
        Map.entry("8,TUV", "com.google.android.dialer:id/eight"),
        Map.entry("9,WXYZ", "com.google.android.dialer:id/nine")
    );

    private final By dialPadTab = AppiumBy.androidUIAutomator(
        "new UiSelector().resourceId(\"com.google.android.dialer:id/navigation_bar_item_content_container\").instance(1)"
    );
    private final By dialButton = AppiumBy.accessibilityId("dial");
    private final By postDialButton = AppiumBy.androidUIAutomator(
        "new UiSelector().className(\"android.widget.Button\").instance(4)"
    );

    public DialerPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickDialPad() {
        log.info("Clicking on Dial Pad tab");
        wait.until(ExpectedConditions.elementToBeClickable(dialPadTab)).click();
    }

    public void clickDigit(String keyToken) {
        String resourceId = KEY_RESOURCE_IDS.get(keyToken);
        if (resourceId == null) {
            throw new IllegalArgumentException("No resource-id mapping configured for key token: " + keyToken);
        }

        log.info("Clicking key '{}' via resourceId '{}'", keyToken, resourceId);
        By digitLocator = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + resourceId + "\")"
        );

        try {
            wait.until(ExpectedConditions.elementToBeClickable(digitLocator)).click();
        } catch (TimeoutException e) {
            log.error("Could not find element with resourceId '{}'. Current page source:\n{}",
                resourceId, driver.getPageSource());
            throw e;
        }
    }

    public void clickDialAndWait(int seconds) throws InterruptedException {
        log.info("Clicking on dial button");
        wait.until(ExpectedConditions.elementToBeClickable(dialButton)).click();
        log.info("Waiting for {} seconds", seconds);
        Thread.sleep(seconds * 1000L);
    }

    public void clickPostDialButton() {
        log.info("Clicking on post-dial Button instance(4)");
        wait.until(ExpectedConditions.elementToBeClickable(postDialButton)).click();
    }
}