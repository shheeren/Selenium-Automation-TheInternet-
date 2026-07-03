package jsDialogues;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class JsDialougesTests extends BaseTest {

    @Test
    public void testJsAlert() {
        var javascriptAlertsPage = homepage.clickJavaScriptAlerts();// دا ال objectاللي هأكسيز بيه كل الميثودز
        javascriptAlertsPage.clickAlertTriggerButton();
        javascriptAlertsPage.alert_clickAccept();
        assertEquals(javascriptAlertsPage.getResultText(), "You successfully clicked an alert", "The text is incorrect");

    }


    @Test
    public void testJsConfirmDismiss() {
        var javascriptAlertsPage = homepage.clickJavaScriptAlerts();
        javascriptAlertsPage.clickConfirmTriggerButton();
        javascriptAlertsPage.alert_clickDismiss();
        assertEquals(javascriptAlertsPage.getResultText(), "You clicked: Cancel", "The text is incorrect");
    }

    @Test
    public void testJsPrompt() {
        String text = "text";
        var javascriptAlertsPage = homepage.clickJavaScriptAlerts();
        javascriptAlertsPage.clickPromptTriggerButton();
        javascriptAlertsPage.alert_settext("text");
        javascriptAlertsPage.alert_clickAccept();
        assertEquals(javascriptAlertsPage.getResultText(), "You entered: " + text, "The text is incorrect");
    }
}
