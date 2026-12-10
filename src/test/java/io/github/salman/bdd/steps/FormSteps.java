package io.github.salman.bdd.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.salman.bdd.pages.CheckboxesPage;
import io.github.salman.bdd.pages.DropdownPage;
import io.github.salman.bdd.pages.KeyPressesPage;

import static org.assertj.core.api.Assertions.assertThat;

public class FormSteps {

    private CheckboxesPage checkboxes;
    private DropdownPage dropdown;
    private KeyPressesPage keys;

    @Given("I open the checkboxes page")
    public void openCheckboxes() {
        checkboxes = new CheckboxesPage().openPage();
    }

    @When("I check checkbox {int}")
    public void check(int n) {
        checkboxes.setChecked(n, true);
    }

    @When("I uncheck checkbox {int}")
    public void uncheck(int n) {
        checkboxes.setChecked(n, false);
    }

    @Then("checkbox {int} should be checked")
    public void shouldBeChecked(int n) {
        assertThat(checkboxes.isChecked(n)).as("checkbox %d checked", n).isTrue();
    }

    @Then("checkbox {int} should be unchecked")
    public void shouldBeUnchecked(int n) {
        assertThat(checkboxes.isChecked(n)).as("checkbox %d checked", n).isFalse();
    }

    @Given("I open the dropdown page")
    public void openDropdown() {
        dropdown = new DropdownPage().openPage();
    }

    @When("I select {string} from the dropdown")
    public void select(String option) {
        dropdown.choose(option);
    }

    @Then("{string} should be the selected option")
    public void selectedOption(String option) {
        assertThat(dropdown.selected()).isEqualTo(option);
    }

    @Given("I open the key presses page")
    public void openKeys() {
        keys = new KeyPressesPage().openPage();
    }

    @When("I press the {string} key")
    public void press(String key) {
        keys.press(key);
    }

    @Then("the key result should be {string}")
    public void keyResult(String expected) {
        assertThat(keys.result()).isEqualTo(expected);
    }
}
