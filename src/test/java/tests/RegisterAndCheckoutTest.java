
package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.AuthPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.ShopPage;

public class RegisterAndCheckoutTest extends BaseTest {

    @Test
    public void addItemRegisterFromCheckoutAndFillShipping() {
        HomePage homePage = new HomePage(driver, wait);
        ShopPage shopPage = new ShopPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);
        AuthPage authPage = new AuthPage(driver, wait);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);

        String uniqueEmail = "customer_" + System.currentTimeMillis() + "@testmail.com";

        // 1. Go to Shop -> Add item to cart
        homePage.openShop();
        shopPage.addFirstItemToCart();

        // 2. Open Cart -> Click Checkout (redirects to Login/Register)
        homePage.openCart();
        cartPage.clickCheckout();

        // 3. Register as customer -> Lands on Home
        authPage.registerCustomer("Arjun Nair", uniqueEmail, "Test@12345");
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlToBe(BASE_URL));

        // 4. From Home -> Cart -> Checkout -> Enter shipping details
        homePage.openCart();
        cartPage.clickCheckout();
        checkoutPage.enterShippingDetails(
                "Arjun Nair",
                "9876543210",
                "MG Road, Ernakulam",
                "Kochi",
                "682011"
        );
    }
}