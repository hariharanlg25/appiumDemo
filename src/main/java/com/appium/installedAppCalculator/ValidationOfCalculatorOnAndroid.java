package com.appium.installedAppCalculator;

import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ValidationOfCalculatorOnAndroid {
    public static void main(String[] args) throws Exception {
    	UiAutomator2Options options = new UiAutomator2Options()
    	        .setPlatformName("Android")
    	        .setAutomationName("UiAutomator2")
    	        .setDeviceName("emulator-5556")
    	        .setUdid("emulator-5556")
    	        .setAppPackage("com.vagujhelyigergely.calculatorm3")
    	        .setAppActivity("com.vagujhelyigergely.calculatorm3.MainActivity")
    	        .setAppWaitActivity("*")
    	        .setNoReset(true);

		/*
		 * UiAutomator2Options options = new UiAutomator2Options()
		 * .setPlatformName("Android") .setAutomationName("UiAutomator2")
		 * .setAppPackage("com.vagujhelyigergely.calculatorm3")
		 * .setAppActivity("com.vagujhelyigergely.calculatorm3.MainActivity")
		 * .setNoReset(true);
		 */        
        
        AndroidDriver driver = new AndroidDriver(
                URI.create("http://127.0.0.1:4723").toURL(),
                options
        );

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Click AC to ensure the calculator has no existing input
            WebElement acButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator("new UiSelector().text(\"AC\")")
                    )
            );
            acButton.click();

            // 2. Click 1 (Accessibility ID: "1")
            driver.findElement(AppiumBy.accessibilityId("1")).click();

            // 3. Click "+"
            driver.findElement(
                    AppiumBy.androidUIAutomator("new UiSelector().text(\"+\")")
            ).click();

            // 4. Click 3 (Accessibility ID: "3")
            driver.findElement(AppiumBy.accessibilityId("3")).click();

         // 5. Click on "="
            driver.findElement(
                    AppiumBy.androidUIAutomator("new UiSelector().text(\"=\")")
            ).click();

            // 6. Locate the result TextView ("4") and assert the output
            WebElement resultElement = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.androidUIAutomator("new UiSelector().text(\"4\").instance(0)")
                    )
            );

            String actualOutput = resultElement.getText().trim();
            System.out.println("Display result text: " + actualOutput);

            String expectedOutput = "4";
            if (!expectedOutput.equals(actualOutput)) {
                throw new AssertionError(
                        "Expected output '" + expectedOutput + "' but got '" + actualOutput + "'"
                );
            }

            System.out.println("Validation passed: output matches " + expectedOutput);       } finally {
            driver.quit();
        }
    }
}