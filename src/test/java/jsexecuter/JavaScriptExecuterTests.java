package jsexecuter;

import base.BaseTest;
import org.testng.annotations.Test;

public class JavaScriptExecuterTests extends BaseTest {

    @Test
    public void testScrollToElement() {
        var largeAndDeepDomPage = homepage.clickLargeAndDeepDom();
        largeAndDeepDomPage.scrollToTable();
    }
}