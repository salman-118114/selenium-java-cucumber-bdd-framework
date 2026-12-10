package io.github.salman.bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Sortable data table on /tables (table2 has semantic class names on each cell). */
public class TablesPage extends BasePage {

    private final By table = By.id("table2");

    public TablesPage openPage() {
        open("/tables");
        visible(table);
        return this;
    }

    public void sortBy(String column) {
        click(By.xpath("//table[@id='table2']//th/span[normalize-space()='" + column + "']"));
    }

    public List<String> columnValues(String cssClass) {
        return driver.findElements(By.cssSelector("#table2 tbody td." + cssClass))
                .stream().map(WebElement::getText).map(String::trim).toList();
    }

    public String dueFor(String firstName, String lastName) {
        return driver.findElements(By.cssSelector("#table2 tbody tr")).stream()
                .filter(r -> r.findElement(By.cssSelector("td.first-name")).getText().equals(firstName)
                        && r.findElement(By.cssSelector("td.last-name")).getText().equals(lastName))
                .map(r -> r.findElement(By.cssSelector("td.dues")).getText().trim())
                .findFirst()
                .orElseThrow(() -> new AssertionError("No row for " + firstName + " " + lastName));
    }
}
