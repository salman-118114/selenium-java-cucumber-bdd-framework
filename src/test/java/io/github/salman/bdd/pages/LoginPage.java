package io.github.salman.bdd.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flash = By.id("flash");

    public LoginPage openPage() {
        open("/login");
        visible(username);
        return this;
    }

    public void loginAs(String user, String pass) {
        type(username, user);
        type(password, pass);
        click(loginButton);
    }

    /** Flash text without the trailing close "×" character. */
    public String flashMessage() {
        return text(flash).replace("×", "").trim();
    }
}
