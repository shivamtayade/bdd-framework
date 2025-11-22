package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepdefinitions","hooks"},
    plugin = {
      "pretty",
      "json:target/cucumber-reports/Cucumber.json",
      "html:target/cucumber-reports.html"
    },
    monochrome = true,
    tags = "@smoke"
)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {
    // If you want to run scenarios in parallel, override scenarios() with parallel dataProvider
}
