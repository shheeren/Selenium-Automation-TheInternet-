package modals;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ModalsTests extends BaseTest {
    @Test
    public void testmodals() {
        var entryAdPage = homepage.clickEntryAd();
        try {
            Thread.sleep(5000); // Wait for the modal to appear
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        entryAdPage.closeModal();
        entryAdPage.clickOnclicklink();
        assertEquals(entryAdPage.getEntryAdText(), "Entry Ad", "The modal was not closed successfully.");
    }
}
