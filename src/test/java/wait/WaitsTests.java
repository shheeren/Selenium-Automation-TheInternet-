package wait;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class WaitsTests extends BaseTest {

    @Test
    public void testWait() {
        var dynamicLoadingPage = homepage.clickDynamicLoading();
        var ex1DynamicLoadingPage = dynamicLoadingPage.clickExample1();

        ex1DynamicLoadingPage.clickStartButton();

        assertEquals(ex1DynamicLoadingPage.getResultText(), "Hello World!", "The text is incorrect"
        );
    }
}