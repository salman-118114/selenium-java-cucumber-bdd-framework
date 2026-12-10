package io.github.salman.bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class KeyPressesPage extends BasePage {

    private final By target = By.id("target");
    private final By result = By.id("result");

    public KeyPressesPage openPage() {
        open("/key_presses");
        visible(target);
        return this;
    }

    public void press(String key) {
        CharSequence k = switch (key.toUpperCase()) {
            case "SPACE" -> Keys.SPACE;
            case "TAB" -> Keys.TAB;
            case "ESCAPE" -> Keys.ESCAPE;
            case "BACK_SPACE" -> Keys.BACK_SPACE;
            default -> key;
        };
        visible(target).sendKeys(k);
    }

    public String result() {
        return text(result);
    }
}
