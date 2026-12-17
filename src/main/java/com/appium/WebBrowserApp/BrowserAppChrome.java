package com.appium.WebBrowserApp;


import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
public class BrowserAppChrome {

    public static void main(String[] args) throws Exception {
		/*
		 * UiAutomator2Options options = new UiAutomator2Options()
		 * .setPlatformName("Android") .setAutomationName("UiAutomator2")
		 * .setDeviceName("emulator-5556") .setUdid("emulator-5556")
		 * .withBrowserName("Chrome") .setCapability("appium:chromedriverAutodownload",
		 * true) .setNoReset(true);
		 */

        
    	UiAutomator2Options options = new UiAutomator2Options()
    	        .setPlatformName("Android")
    	        .setAutomationName("UiAutomator2")
    	        .setDeviceName("emulator-5556")
    	        .setUdid("emulator-5556")
    	        .withBrowserName("Chrome")
    	        .setNoReset(true);

    	options.setCapability("appium:chromedriverAutodownload", true);
        AndroidDriver driver = new AndroidDriver(
                URI.create("http://127.0.0.1:4723").toURL(),
                options
        );

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // 1. Open search engine / page in Chrome
            driver.get("https://www.google.com");

            // 2. Locate search input, enter query, and submit
            WebElement searchBox = wait.until(
                    ExpectedConditions.elementToBeClickable(By.name("q"))
            );
            searchBox.clear();
            searchBox.sendKeys("appium maven repository" + Keys.ENTER);

            // 3. Wait for search results or Maven Repository reference
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            System.out.println("Page title after search: " + driver.getTitle());
            System.out.println("Current URL: " + driver.getCurrentUrl());
        } finally {
            driver.quit();
        }
    }
}