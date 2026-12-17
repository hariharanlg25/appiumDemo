package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.windows.WindowsDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NotepadPage {

    private final WindowsDriver driver;
    private final WebDriverWait wait;
    private static final Logger log = LogManager.getLogger(NotepadPage.class);

    private final By modernEditor = AppiumBy.className("RichEditD2DPT");
    private final By classicEditor = AppiumBy.className("Edit");

    public NotepadPage(WindowsDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private WebElement findEditor() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(modernEditor));
        } catch (Exception e) {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(classicEditor));
        }
    }

    public void enterParagraph(String paragraph) {
        log.info("Entering paragraph into Notepad");
        WebElement editor = findEditor();
        editor.click();

        String[] lines = paragraph.split("\\R");
        for (int i = 0; i < lines.length; i++) {
            editor.sendKeys(lines[i]);
            if (i < lines.length - 1) {
                editor.sendKeys(Keys.ENTER);
            }
        }
        log.info("Finished entering {} line(s) into Notepad", lines.length);
    }

    public String getWindowTitle() {
        String title = driver.getTitle();
        log.info("Active Notepad window title: {}", title);
        return title;
    }
}