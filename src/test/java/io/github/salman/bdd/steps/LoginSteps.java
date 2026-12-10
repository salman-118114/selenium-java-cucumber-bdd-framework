package io.github.salman.bdd.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.salman.bdd.config.Config;
import io.github.salman.bdd.pages.LoginPage;
import io.github.salman.bdd.pages.SecureAreaPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private LoginPage login;

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        login = new LoginPage().openPage();
    }

    @Given("I log in with valid credentials")
    @When("I log in with valid credentials ")
    public void iLogInWithValidCredentials() {
        login.loginAs(Config.get("username"), Config.get("password"));
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWith(String username, String password) {
        login.loginAs(username, password);
    }

    @When("I log out")
    public void iLogOut() {
        new SecureAreaPage().logout();
    }

    @Then("I should land on the secure area")
    public void iShouldLandOnTheSecureArea() {
        SecureAreaPage secure = new SecureAreaPage();
        assertThat(secure.heading()).isEqualTo("Secure Area");
        assertThat(secure.currentUrl()).endsWith("/secure");
    }

    @Then("I should stay on the login page")
    @Then("I should be back on the login page")
    public void iShouldBeOnTheLoginPage() {
        assertThat(login.currentUrl()).endsWith("/login");
    }

    @Then("I should see the message {string}")
    public void iShouldSeeTheMessage(String message) {
        assertThat(new LoginPage().flashMessage()).isEqualTo(message);
    }
}
