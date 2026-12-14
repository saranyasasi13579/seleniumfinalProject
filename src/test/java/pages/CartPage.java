package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By checkoutLocator = By.cssSelector(
            ".cart-dropdown-panel a[href*='/checkout'], a[href*='/checkout'], button[onclick*='checkout']"
    );
    private final By checkoutTextLocator = By.xpath(
            "//a[contains(translate(normalize-space(.),'CHECKOUT','checkout'),'checkout')] | //button[contains(translate(normalize-space(.),'CHECKOUT','checkout'),'checkout')]"
    );

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickCheckout() {
        By activeLocator = wait.until(driver -> {
            if (!driver.findElements(checkoutLocator).isEmpty()) {
                return checkoutLocator;
            }
            if (!driver.findElements(checkoutTextLocator).isEmpty()) {
                return checkoutTextLocator;
            }
            return null;
        });

        List<WebElement> elements = driver.findElements(activeLocator);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (WebElement el : elements) {
            if (el.isDisplayed()) {
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
                js.executeScript("arguments[0].click();", el);
                return;
            }
        }

        // If none reported isDisplayed(), click the first matching element in DOM
        if (!elements.isEmpty()) {
            js.executeScript("arguments[0].click();", elements.get(0));
            return;
        }

        // Fallback to /cart page
        driver.get("https://ecom.gotechmasters.com/cart");
        WebElement fallbackEl = wait.until(ExpectedConditions.presenceOfElementLocated(checkoutTextLocator));
        js.executeScript("arguments[0].click();", fallbackEl);
    }
}