package stepDefinitions;

import PageObjectModel.HomePage;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomeSteps {

    WebDriver driver;
    HomePage homePage;

    @Given("I launch the Demoblaze website")
    public void iLaunchTheDemoblazeWebsite() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
        homePage = new HomePage(driver);
    }

    @When("I navigate to the {string} section")
    public void iNavigateToTheSection(String section) {
        homePage.navigateToSection(section);
    }

    @Then("I should see the homepage loaded successfully")
    public void iShouldSeeHomepageLoadedSuccessfully() {
        Assert.assertTrue(homePage.isHomepageDisplayed());
        driver.quit();
    }

    @Then("I should see the {string} category displayed")
    public void iShouldSeeTheCategoryDisplayed(String category) {
        Assert.assertTrue(homePage.isCategoryDisplayed(category));
        driver.quit();
    }
}
