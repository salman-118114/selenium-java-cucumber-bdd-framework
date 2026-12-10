package io.github.salman.bdd.pages;

import org.openqa.selenium.By;

public class AddRemovePage extends BasePage {

    private final By addButton = By.xpath("//button[normalize-space()='Add Element']");
    private final By deleteButtons = By.cssSelector("#elements button.added-manually");

    public AddRemovePage openPage() {
        open("/add_remove_elements/");
        visible(addButton);
        return this;
    }

    public void add(int times) {
        for (int i = 0; i < times; i++) {
            click(addButton);
        }
    }

    public void deleteOne() {
        click(deleteButtons);
    }

    public int deleteButtonCount() {
        return driver.findElements(deleteButtons).size();
    }
}
