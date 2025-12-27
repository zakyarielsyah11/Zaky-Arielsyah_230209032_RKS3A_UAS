package PageObjectModel;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    private By productTitle = By.cssSelector("h2.name");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Verifikasi halaman detail product
    public boolean verifyProductDisplayed(String expectedProduct) {
        String actualProduct =
                wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle))
                        .getText().trim();

        return actualProduct.equalsIgnoreCase(expectedProduct.trim());
    }
}
