package io.github.salman.bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class NestedFramesPage extends BasePage {

    public NestedFramesPage openPage() {
        open("/nested_frames");
        return this;
    }

    /** Reads the body text of a frame, e.g. "bottom" or "top/middle". */
    public String frameText(String path) {
        driver.switchTo().defaultContent();
        for (String name : path.split("/")) {
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-" + name));
        }
        String text = driver.findElement(By.tagName("body")).getText().trim();
        driver.switchTo().defaultContent();
        return text;
    }
}
