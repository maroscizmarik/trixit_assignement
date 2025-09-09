package ui.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ui.pages.HomePage;
import ui.pages.LoginPage;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UISteps {

    private WebDriver driver;
    private HomePage homePage;

    @Given("Open the Post.ch homepage")
    public void openPostHomepage() throws IOException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
        homePage.open();
    }

    @When("Click on the Login button")
    public void clickOnLoginButton() {
        homePage.clickLogin();
    }

    @Then("Verify SwissID login page is displayed")
    public void verifySwissidLoginPageIsDisplayed() {
        LoginPage loginPage = new LoginPage(driver);
        assertTrue(loginPage.isLoginPageDisplayed(), "SwissID Login page is not displayed.");

    }

    @And("Skip actual login due to environment limitations")
    public void skipActualLogin() {
        System.out.println("Skipping real SwissID login - no test account available.");
        driver.quit();
    }
}
