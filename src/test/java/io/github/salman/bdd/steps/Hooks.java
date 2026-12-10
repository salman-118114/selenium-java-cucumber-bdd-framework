package io.github.salman.bdd.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.salman.bdd.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before(order = 0)
    public void startBrowser() {
        DriverFactory.start();
    }

    /** Attach a screenshot to the Cucumber report for any failed step. */
    @AfterStep
    public void screenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] png = ((TakesScreenshot) DriverFactory.get()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", "failure-" + scenario.getName());
        }
    }

    @After(order = 0)
    public void stopBrowser(Scenario scenario) {
        scenario.log("Final URL: " + DriverFactory.get().getCurrentUrl());
        DriverFactory.quit();
    }
}
