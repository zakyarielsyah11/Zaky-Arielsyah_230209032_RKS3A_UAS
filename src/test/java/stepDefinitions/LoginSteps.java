package stepDefinitions;

import PageObjectModel.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("I am on the Demoblaze login page")
    public void openLoginPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
        loginPage = new LoginPage(driver);
    }

    @When("I login using invalid username {string} and password {string}")
    public void loginWithInvalidCredentials(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the login should fail")
    public void verifyLoginFailed() {

        // ✅ test PASS kalau login gagal
        Assert.assertTrue(
                "Login tidak gagal padahal kredensial salah",
                loginPage.isLoginFailed()
        );

        // ❌ pastikan user TIDAK login
        Assert.assertFalse(
                "User malah login!",
                loginPage.isLoginSuccessful()
        );
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
