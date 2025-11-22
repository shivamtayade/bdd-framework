package hooks;

import base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.ConfigReader;

public class HookImpl {

    @Before
    public void beforeScenario() {
        DriverFactory.initDriver(ConfigReader.get("browser"));
        DriverFactory.getDriver().get(ConfigReader.get("url"));
    }

    @After
    public void afterScenario(io.cucumber.java.Scenario scenario) {
        if (scenario.isFailed()) {
            // take screenshot and attach to report (example code omitted)
        }
        DriverFactory.quitDriver();
    }
}
