package dropdown;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.DropdownPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class DropDownTests extends BaseTest {
    @Test
    public void testdropdown() {
        String option = "Option 1";
        DropdownPage dropdownPage = homepage.clickDropdown();
        dropdownPage.selectFromDropdown(option);
        var selectedOptions = dropdownPage.getSelectedOptions();
        assertEquals(selectedOptions.size(), 1, "This size is incorrect");
        assertTrue(selectedOptions.contains(option), "The Element is not found");


    }


}
