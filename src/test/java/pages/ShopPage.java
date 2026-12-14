package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShopPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstAddToCartBtn = By.cssSelector("div.product-cart-wrap div.add-cart a");
    private final By cartBadgeCount = By.cssSelector("header a[href*='cart'] span, .cart-count");

    public ShopPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void addFirstItemToCart() {
        WebElement addBtn = wait.until(ExpectedConditions.presenceOfElementLocated(firstAddToCartBtn));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addBtn);
        js.executeScript("arguments[0].click();", addBtn);
        wait.until(ExpectedConditions.presenceOfElementLocated(cartBadgeCount));
    }
}