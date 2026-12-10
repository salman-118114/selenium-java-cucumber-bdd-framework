package io.github.salman.bdd.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.salman.bdd.pages.AlertsPage;
import io.github.salman.bdd.pages.NestedFramesPage;

import static org.assertj.core.api.Assertions.assertThat;

public class AlertFrameSteps {

    private AlertsPage alerts;
    private NestedFramesPage frames;

    @Given("I open the JavaScript alerts page")
    public void openAlerts() {
        alerts = new AlertsPage().openPage();
    }

    @When("I click {string}")
    public void clickButton(String label) {
        alerts.clickButton(label);
    }

    @When("I accept the alert with text {string}")
    public void acceptAlert(String expected) {
        assertThat(alerts.acceptAlert()).isEqualTo(expected);
    }

    @When("I dismiss the alert")
    public void dismissAlert() {
        alerts.dismissAlert();
    }

    @When("I type {string} into the prompt")
    public void answerPrompt(String text) {
        alerts.answerPrompt(text);
    }

    @Then("the alert result should be {string}")
    public void alertResult(String expected) {
        assertThat(alerts.result()).isEqualTo(expected);
    }

    @Given("I open the nested frames page")
    public void openFrames() {
        frames = new NestedFramesPage().openPage();
    }

    @Then("frame {string} should contain {string}")
    public void frameContains(String path, String text) {
        assertThat(frames.frameText(path)).isEqualTo(text);
    }
}
