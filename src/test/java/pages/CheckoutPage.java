package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Update locators to match the shipping fields on checkout
    private final By shippingNameInput = By.cssSelector("input[name*='shipping_name'], input[name*='name']");
    private final By phoneInput = By.cssSelector("input[type='tel'], input[name*='phone'], input[name*='mobile']");
    private final By addressInput = By.cssSelector("input[name*='address'], textarea[name*='address']");
    private final By cityInput = By.cssSelector("input[name*='city']");
    private final By pincodeInput = By.cssSelector("input[name*='postcode'], input[name*='pincode'], input[name*='zip']");
    private final By continueOrPlaceOrderBtn = By.xpath("//button[@type='submit'] | //input[@type='submit']");

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void enterShippingDetails(String name, String phone, String address, String city, String pincode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(shippingNameInput)).clear();
        driver.findElement(shippingNameInput).sendKeys(name);

        driver.findElement(phoneInput).clear();
        driver.findElement(phoneInput).sendKeys(phone);

        driver.findElement(addressInput).clear();
        driver.findElement(addressInput).sendKeys(address);

        driver.findElement(cityInput).clear();
        driver.findElement(cityInput).sendKeys(city);

        driver.findElement(pincodeInput).clear();
        driver.findElement(pincodeInput).sendKeys(pincode);
    }

    public void submitShippingDetails() {
        wait.until(ExpectedConditions.elementToBeClickable(continueOrPlaceOrderBtn)).click();
    }
}
