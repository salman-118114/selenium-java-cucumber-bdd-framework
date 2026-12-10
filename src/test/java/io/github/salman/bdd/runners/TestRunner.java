package io.github.salman.bdd.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Runs every feature through TestNG. Scenarios run in parallel (thread count is set with
 * -Dthreads, default 4). Filter with -Dcucumber.filter.tags="@smoke".
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "io.github.salman.bdd.steps",
        plugin = {
                "pretty",
                "summary",
                "html:target/cucumber-report/index.html",
                "json:target/cucumber-report/cucumber.json",
                "junit:target/cucumber-report/cucumber.xml",
                "rerun:target/rerun.txt"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
