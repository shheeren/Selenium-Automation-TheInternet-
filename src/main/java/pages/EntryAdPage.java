package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntryAdPage {
    private WebDriver driver;
    private By closeElementlocator = By.xpath("//p[text()='Close']");
    private By entryAdlocator = By.xpath("//h3[text()='Entry Ad']");
    private By link = By.id("restart-ad");

    public EntryAdPage(WebDriver driver) {
        this.driver = driver;
    }

    public void closeModal() {
        driver.findElement(closeElementlocator).click();
    }

    public String getEntryAdText() {
        return driver.findElement(entryAdlocator).getText();
    }

    public void clickOnclicklink() {
        driver.findElement(link).click();
    }
}