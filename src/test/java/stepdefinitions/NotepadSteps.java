package stepdefinitions;

import io.appium.java_client.windows.WindowsDriver;
import io.appium.java_client.windows.options.WindowsOptions;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import pages.NotepadPage;

import java.net.URI;

public class NotepadSteps {

    private WindowsDriver driver;
    private NotepadPage notepadPage;
    private static final Logger log = LogManager.getLogger(NotepadSteps.class);

    @Given("the user opens Notepad on Windows")
    @Step("Launch Notepad via Appium Windows driver")
    public void openNotepad() throws Exception {
        log.info("Starting WindowsDriver session for Notepad");

        WindowsOptions options = new WindowsOptions()
            .setPlatformName("Windows")
            .setAutomationName("Wincore")
            .setApp("C:\\Windows\\System32\\notepad.exe");

        driver = new WindowsDriver(
            URI.create("http://127.0.0.1:4723").toURL(),
            options
        );

        notepadPage = new NotepadPage(driver);
        log.info("Notepad launched successfully");
    }

    @When("the user enters the following paragraph into Notepad:")
    @Step("Enter paragraph into Notepad")
    public void enterParagraphIntoNotepad(String paragraph) {
        notepadPage.enterParagraph(paragraph);
    }

    @Then("the Notepad window should remain open")
    @Step("Verify Notepad window title")
    public void verifyNotepadWindowOpen() {
        String title = notepadPage.getWindowTitle();
        Assert.assertNotNull(title, "Expected a non-null window title for Notepad");
        log.info("Verified Notepad window is open with title: {}", title);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            log.info("Closing WindowsDriver session");
            driver.quit();
        }
    }
}