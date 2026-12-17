package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features", tags = "@notepad",glue = "stepdefinitions", plugin = {
        "pretty",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
}, monochrome = true)
public class TestRunner extends AbstractTestNGCucumberTests {
}

