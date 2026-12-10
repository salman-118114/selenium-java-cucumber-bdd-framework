package io.github.salman.bdd.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.salman.bdd.pages.AddRemovePage;
import io.github.salman.bdd.pages.DynamicLoadingPage;

import static org.assertj.core.api.Assertions.assertThat;

public class DynamicSteps {

    private DynamicLoadingPage loading;
    private AddRemovePage addRemove;

    @Given("I open dynamic loading example {int}")
    public void openExample(int example) {
        loading = new DynamicLoadingPage().openExample(example);
    }

    @When("I click Start")
    public void clickStart() {
        loading.start();
    }

    @Then("I should eventually see {string}")
    public void eventuallySee(String text) {
        assertThat(loading.loadedText()).isEqualTo(text);
    }

    @Given("I open the add and remove elements page")
    public void openAddRemove() {
        addRemove = new AddRemovePage().openPage();
    }

    @When("I add {int} elements")
    public void addElements(int n) {
        addRemove.add(n);
    }

    @When("I delete {int} element")
    public void deleteElement(int n) {
        for (int i = 0; i < n; i++) {
            addRemove.deleteOne();
        }
    }

    @Then("{int} delete buttons should remain")
    public void remaining(int n) {
        assertThat(addRemove.deleteButtonCount()).isEqualTo(n);
    }
}
