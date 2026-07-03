package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage {
    private WebDriver driver;
    private String topFrame = "frame-top";
    private String leftFrame = "frame-left";
    private String bottomFrame = "frame-bottom";
    private By leftFrameBody = By.tagName("body");

    public NestedFramesPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getLeftFrameText() {
        driver.switchTo().frame(topFrame);
        driver.switchTo().frame(leftFrame);
        String leftText = driver.findElement(leftFrameBody).getText();
        driver.switchTo().defaultContent();
        return leftText;

    }

    public String getbottomFrameText() {
        driver.switchTo().frame(bottomFrame);
        String bottomText = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return bottomText;
    }
}
