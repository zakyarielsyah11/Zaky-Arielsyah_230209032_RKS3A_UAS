package PageObjectModel;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    private By loginMenu = By.id("login2");
    private By usernameField = By.id("loginusername");
    private By passwordField = By.id("loginpassword");
    private By loginButton = By.xpath("//button[text()='Log in']");
    private By userWelcome = By.id("nameofuser");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    // buka modal login
    public void openLoginModal() {
        driver.findElement(loginMenu).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
    }

    public void login(String username, String password) {
        openLoginModal();
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    // ✅ indikator LOGIN GAGAL
    public boolean isLoginFailed() {
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert text: " + alert.getText());
            alert.accept();
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ❌ indikator login berhasil (untuk safety)
    public boolean isLoginSuccessful() {
        try {
            return driver.findElement(userWelcome).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
