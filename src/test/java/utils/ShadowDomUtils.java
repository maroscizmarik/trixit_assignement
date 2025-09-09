package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ShadowDomUtils {

    public static WebElement getLoginButton(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // krok 1: nájdi prvý shadow host
        // swisspost-internet-header je host pre prvý shadow root
        // potom z neho získaj jeho shadow root a hľadaj ďalší host
        String script = "return document.querySelector('swisspost-internet-header')" +
                ".shadowRoot.querySelector('post-klp-login-widget')" +
                ".shadowRoot.querySelector('div#post-klp-login-widget')";

        return (WebElement) js.executeScript(script);
    }
}
