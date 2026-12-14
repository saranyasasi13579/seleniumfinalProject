package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AuthPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By createOneLink = By.cssSelector("a[href*='/register']");
    private final By nameInput = By.cssSelector("input[placeholder*='name' i], input[name*='name' i], input[id*='name' i]");
    private final By emailInput = By.cssSelector("input[type='email'], input[placeholder*='email' i], input[name*='email' i]");
    private final By passwordInputs = By.cssSelector("input[type='password']");
    private final By customerRoleOption = By.xpath(
            "//*[contains(translate(normalize-space(.),'CUSTOMER','customer'),'i am a customer') or normalize-space(.)='I am a customer']"
    );
    private final By termsLabel = By.cssSelector("label[for='agree-terms-and-policy']");
    private final By termsCheckbox = By.cssSelector("input#agree-terms-and-policy[type='checkbox']");
    private final By submitRegisterBtn = By.xpath(
            "//button[@type='submit' and contains(translate(normalize-space(.),'REGISTER','register'),'register')] " +
                    "| //form//button[@type='submit'] | //form//input[@type='submit']"
    );

    public AuthPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openRegisterFormIfNeeded() {
        if (driver.getCurrentUrl().contains("/login")) {
            WebElement createOne = wait.until(ExpectedConditions.presenceOfElementLocated(createOneLink));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", createOne);
            js.executeScript("arguments[0].click();", createOne);
            wait.until(d -> d.getCurrentUrl().contains("/register"));
        }

        wait.until(d -> !d.findElements(nameInput).isEmpty() || !d.findElements(emailInput).isEmpty());
    }

    public void registerCustomer(String fullName, String email, String password) {
        openRegisterFormIfNeeded();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement nameEl = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        nameEl.clear();
        nameEl.sendKeys(fullName);

        WebElement emailEl = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        emailEl.clear();
        emailEl.sendKeys(email);

        wait.until(d -> !d.findElements(passwordInputs).isEmpty());
        for (WebElement passEl : driver.findElements(passwordInputs)) {
            if (passEl.isDisplayed()) {
                passEl.clear();
                passEl.sendKeys(password);
            }
        }

        for (WebElement roleEl : driver.findElements(customerRoleOption)) {
            if (roleEl.isDisplayed()) {
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", roleEl);
                js.executeScript("arguments[0].click();", roleEl);
                break;
            }
        }

        if (!driver.findElements(termsLabel).isEmpty()) {
            WebElement labelEl = driver.findElement(termsLabel);
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", labelEl);
            js.executeScript("arguments[0].click();", labelEl);
        }

        if (!driver.findElements(termsCheckbox).isEmpty()) {
            WebElement inputEl = driver.findElement(termsCheckbox);
            if (!inputEl.isSelected()) {
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", inputEl);
                js.executeScript("arguments[0].click();", inputEl);
            }
        }

        List<WebElement> submits = driver.findElements(submitRegisterBtn);
        for (WebElement btn : submits) {
            if (btn.isDisplayed()) {
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", btn);
                js.executeScript("arguments[0].click();", btn);
                return;
            }
        }
    }
}