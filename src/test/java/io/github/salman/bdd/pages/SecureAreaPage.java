package io.github.salman.bdd.pages;

import org.openqa.selenium.By;

public class SecureAreaPage extends BasePage {

    private final By heading = By.cssSelector("div.example h2");
    private final By logoutButton = By.cssSelector("a[href='/logout']");

    public String heading() {
        return text(heading);
    }

    public void logout() {
        click(logoutButton);
    }
}
