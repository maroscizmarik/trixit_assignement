package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    private final By swissIdTitle = By.xpath("//div[@class='sws-header_logo']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginPageDisplayed() {
        return waitForVisibility(swissIdTitle).isDisplayed();
    }
}
