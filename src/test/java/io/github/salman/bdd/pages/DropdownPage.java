package io.github.salman.bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {

    private final By dropdown = By.id("dropdown");

    public DropdownPage openPage() {
        open("/dropdown");
        visible(dropdown);
        return this;
    }

    private Select select() {
        return new Select(visible(dropdown));
    }

    public void choose(String option) {
        select().selectByVisibleText(option);
    }

    public String selected() {
        return select().getFirstSelectedOption().getText().trim();
    }
}
