package io.github.salman.bdd.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertsPage extends BasePage {

    private final By result = By.id("result");

    public AlertsPage openPage() {
        open("/javascript_alerts");
        visible(By.xpath("//h3[normalize-space()='JavaScript Alerts']"));
        return this;
    }

    public void clickButton(String label) {
        click(By.xpath("//button[normalize-space()='" + label + "']"));
    }

    private Alert alert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    public String acceptAlert() {
        Alert a = alert();
        String msg = a.getText();
        a.accept();
        return msg;
    }

    public void dismissAlert() {
        alert().dismiss();
    }

    public void answerPrompt(String text) {
        Alert a = alert();
        a.sendKeys(text);
        a.accept();
    }

    public String result() {
        return text(result);
    }
}
