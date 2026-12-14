
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Update these locators to match the header menu on ecom.gotechmasters.com
    private final By shopMenuLink = By.xpath("//header//a[normalize-space()='Shop']");
    private final By cartMenuLink = By.xpath("//header//a[contains(translate(.,'CART','cart'),'cart')]");
    private final By homeLogoLink = By.xpath("//header//a[contains(@href,'gotechmasters.com')][1]");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openShop() {
        wait.until(ExpectedConditions.elementToBeClickable(shopMenuLink)).click();
    }

    public void openCart() {
        By successAlert = By.cssSelector("div.alert.alert-success");
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(successAlert));
        } catch (Exception ignored) {
        }

        // Hover over the visible desktop mini-cart icon to open the dropdown
        java.util.List<org.openqa.selenium.WebElement> cartIcons = driver.findElements(By.cssSelector("header a.mini-cart-icon"));
        for (org.openqa.selenium.WebElement icon : cartIcons) {
            if (icon.isDisplayed()) {
                new org.openqa.selenium.interactions.Actions(driver).moveToElement(icon).perform();
                break;
            }
        }
    }

    public void goToHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeLogoLink)).click();
    }
}