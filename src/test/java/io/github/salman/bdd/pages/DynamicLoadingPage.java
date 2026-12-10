package io.github.salman.bdd.pages;

import org.openqa.selenium.By;

public class DynamicLoadingPage extends BasePage {

    private final By startButton = By.cssSelector("#start button");
    private final By finish = By.id("finish");

    public DynamicLoadingPage openExample(int example) {
        open("/dynamic_loading/" + example);
        visible(startButton);
        return this;
    }

    public void start() {
        click(startButton);
    }

    /** Waits (explicitly) until the loaded text is visible, then returns it. */
    public String loadedText() {
        return text(finish);
    }
}
