package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertsPage {
    private WebDriver driver;

    private By AlertTriggerButton = By.xpath("//button[contains(.,'Click for JS Alert')]");
    private By comfirmTriggerButton = By.xpath("//button[contains(.,'Confirm')]");
    private By promptTriggerButton = By.xpath("//button[contains(.,'Prompt')]");
    private By resultText = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAlertTriggerButton() {
        driver.findElement(AlertTriggerButton).click();
    }

    public void clickConfirmTriggerButton() {
        driver.findElement(comfirmTriggerButton).click();
    }

    public void clickPromptTriggerButton() {
        driver.findElement(promptTriggerButton).click();
    }

    public void alert_clickAccept() {
        driver.switchTo().alert().accept();
    }

    public void alert_clickDismiss() {
        driver.switchTo().alert().dismiss();
    }

    public String alert_getText() {
        return driver.switchTo().alert().getText();
    }

    public void alert_settext(String text) {
        driver.switchTo().alert().sendKeys(text);
    }


    public String getResultText() {
        return driver.findElement(resultText).getText();
    }

}