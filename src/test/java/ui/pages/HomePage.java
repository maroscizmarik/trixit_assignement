package ui.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ShadowDomUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class HomePage extends BasePage{
    private final String url;

    public HomePage(WebDriver driver) throws IOException {
        super(driver);
        Properties props = new Properties();
        props.load(new FileInputStream("src/test/resources/config.properties"));
        url = props.getProperty("ui.url");
    }

    public void open() {
        driver.get(url);
    }

    public void clickLogin() {
        WebElement loginBtn = ShadowDomUtils.getLoginButton(driver);
        loginBtn.click();
    }
}
