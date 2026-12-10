package io.github.salman.bdd.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.salman.bdd.pages.TablesPage;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class TableSteps {

    private TablesPage tables;

    @Given("I open the tables page")
    public void openTables() {
        tables = new TablesPage().openPage();
    }

    @When("I sort the table by {string}")
    public void sortBy(String column) {
        tables.sortBy(column);
    }

    @Then("the {string} column should be sorted ascending")
    public void sortedAscending(String cssClass) {
        List<String> values = tables.columnValues(cssClass);
        assertThat(values).isNotEmpty().isSortedAccordingTo(String.CASE_INSENSITIVE_ORDER);
    }

    @Then("the amounts due should be:")
    public void amountsDue(DataTable expected) {
        for (Map<String, String> row : expected.asMaps()) {
            assertThat(tables.dueFor(row.get("first name"), row.get("last name")))
                    .as("due for %s %s", row.get("first name"), row.get("last name"))
                    .isEqualTo(row.get("due"));
        }
    }
}
