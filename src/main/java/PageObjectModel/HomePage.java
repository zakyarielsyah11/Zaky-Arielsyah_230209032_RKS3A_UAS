package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoSuchElementException;
import java.util.List;

public class HomePage {

    WebDriver driver;

    // ===== LOCATORS =====
    private By searchBox = By.id("search_query_top"); // optional
    private By searchButton = By.xpath("//button[@class='btn btn-default']");
    private By addToCartButton = By.xpath("//a[text()='Add to cart']");
    private By productCards = By.cssSelector(".card-title a"); // semua produk

    // ===== CONSTRUCTOR =====
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // ===== HOMEPAGE =====
    public boolean isHomepageDisplayed() {
        return driver.getTitle().contains("STORE");
    }

    // ===== PRICE VALIDATION =====
    public String getProductPriceFromHomepage(String productName) {
        return driver.findElement(
                By.xpath("//a[text()='" + productName + "']/ancestor::div[@class='card-block']//h5")
        ).getText();
    }

    public String getProductPriceFromDetailPage() {
        return driver.findElement(
                By.className("price-container")
        ).getText();
    }


    // ===== CATEGORY (POSITIVE) =====
    public void navigateToSection(String section) {
        By sectionLocator = By.xpath("//a[text()='" + section + "']");
        driver.findElement(sectionLocator).click();
    }

    public boolean isCategoryDisplayed(String category) {
        try {
            By categoryLocator = By.xpath("//a[text()='" + category + "']");
            return driver.findElement(categoryLocator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // ===== CATEGORY (NEGATIVE TEST) =====
    public boolean isCategoryNotDisplayed(String category) {
        By categoryLocator = By.xpath("//a[text()='" + category + "']");
        return driver.findElements(categoryLocator).isEmpty();
    }

    // ===== PRODUCT (FIX UTAMA DI SINI) =====
    public void selectProduct(String productName) {

        // locator lebih fleksibel
        By productLocator = By.xpath("//a[contains(text(),'" + productName + "')]");

        List<?> products = driver.findElements(productLocator);

        if (products.isEmpty()) {
            throw new NoSuchElementException(
                    "Product '" + productName + "' not found on page"
            );
        }

        driver.findElement(productLocator).click();
    }

    // ===== ADD TO CART =====
    public void addToCart() {
        driver.findElement(addToCartButton).click();

        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    // ===== SEARCH / NEGATIVE INPUT =====
    public boolean isProductDisplayed(String productName) {
        List<?> products = driver.findElements(
                By.xpath("//a[contains(text(),'" + productName + "')]")
        );
        return !products.isEmpty();
    }

    public boolean isNoProductDisplayed() {
        return driver.findElements(productCards).isEmpty();
    }
}
