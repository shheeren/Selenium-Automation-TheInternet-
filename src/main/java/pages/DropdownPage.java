package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class DropdownPage {
    private WebDriver driver;
    private By dropdown = By.id("dropdown");


    public DropdownPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectFromDropdown(String option) {
        Select dropdownElement = new Select(driver.findElement(dropdown));
        dropdownElement.selectByVisibleText(option);

    }

    public List<String> getSelectedOptions() {
        List<WebElement> Optionelements = findDropdown().getAllSelectedOptions();
        List<String> OptionsText = new ArrayList<>();
        for (WebElement element : Optionelements) {
            OptionsText.add(element.getText());
        }
        return OptionsText;
    }

    private Select findDropdown() {
        return new Select(driver.findElement(dropdown)); // Return the Select object for further interactions if needed
    }


}

