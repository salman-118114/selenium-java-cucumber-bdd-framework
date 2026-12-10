package io.github.salman.bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage extends BasePage {

    private final By boxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage openPage() {
        open("/checkboxes");
        visible(boxes);
        return this;
    }

    private WebElement box(int position) {
        List<WebElement> all = driver.findElements(boxes);
        return all.get(position - 1);
    }

    public boolean isChecked(int position) {
        return box(position).isSelected();
    }

    public void setChecked(int position, boolean checked) {
        WebElement el = box(position);
        if (el.isSelected() != checked) {
            el.click();
        }
    }
}
