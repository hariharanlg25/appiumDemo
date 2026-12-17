package stepdefinitions;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pages.DialerPage;

import java.net.URI;
import java.time.Duration;
import java.util.List;

public class DialerSteps {

    private AndroidDriver driver;
    private DialerPage dialerPage;
    private static final Logger log = LogManager.getLogger(DialerSteps.class);

	/*
	 * @Given("the user opens the Google Dialer app")
	 * 
	 * @Step("Open Google Dialer app on emulator") public void openDialerApp()
	 * throws Exception {
	 * log.info("Initializing AndroidDriver session for Google Dialer");
	 * 
	 * UiAutomator2Options options = new UiAutomator2Options()
	 * .setPlatformName("Android") .setAutomationName("UiAutomator2")
	 * .setDeviceName("emulator-5554") .setAppPackage("com.google.android.dialer")
	 * .setAppActivity(
	 * "com.google.android.dialer.extensions.GoogleDialtactsActivity")
	 * .setNoReset(true);
	 * 
	 * driver = new AndroidDriver( URI.create("http://127.0.0.1:4723").toURL(),
	 * options); driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 * dialerPage = new DialerPage(driver);
	 * 
	 * log.info("Google Dialer app launched successfully"); }
	 */
    
    @Given("the user opens the Google Dialer app")
    @Step("Open Google Dialer app on emulator")
    public void openDialerApp() throws Exception {
        log.info("Initializing AndroidDriver session for Google Dialer");

        UiAutomator2Options options = new UiAutomator2Options()
            .setPlatformName("Android")
            .setAutomationName("UiAutomator2")
            .setDeviceName("emulator-5554")
            .setAppPackage("com.google.android.dialer")
            .setAppActivity("com.google.android.dialer.extensions.GoogleDialtactsActivity")
            .setNoReset(true);

        driver = new AndroidDriver(
            URI.create("http://127.0.0.1:4723").toURL(),
            options
        );

        // Explicitly bring Google Dialer to the foreground
        driver.activateApp("com.google.android.dialer");
        Thread.sleep(1500);

        dialerPage = new DialerPage(driver);

        log.info("Google Dialer app launched and active. Current package: {}", driver.getCurrentPackage());
    }

    @When("the user clicks on the dial pad")
    @Step("Click on dial pad")
    public void clickDialPad() {
        dialerPage.clickDialPad();
    }

    @And("the user taps the digits in sequence:")
    @Step("Tap digits in sequence")
    public void tapDigitsInSequence(DataTable dataTable) {
        List<String> digits = dataTable.asList(String.class);
        for (String digit : digits) {
            dialerPage.clickDigit(digit);
        }
    }

    @And("the user clicks on dial and waits {int} seconds")
    @Step("Click on dial and wait {0} seconds")
    public void clickDialAndWait(int seconds) throws InterruptedException {
        dialerPage.clickDialAndWait(seconds);
    }

    @Then("the user clicks on the post-dial button")
    @Step("Click on post-dial button")
    public void clickPostDialButton() {
        dialerPage.clickPostDialButton();
        log.info("Dialer flow completed");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            log.info("Closing AndroidDriver session");
            driver.quit();
        }
    }
}