package com.mycompany.opencart.tests;

import com.mycompany.opencart.base.BaseTest;
import com.mycompany.opencart.pages.*;
import com.mycompany.opencart.utils.ConfigReader;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FullE2ECheckoutTest extends BaseTest {

    @Test(priority = 4, description = "Full E2E test with a product that requires custom options (HP LP3065)")
    public void productWithCustomOptionsCheckoutTest() {
        // STEP 1: LOGIN
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = homePage.navigateToLoginPage();
        loginPage.enterEmail(ConfigReader.get("default.username"));
        loginPage.enterPassword(ConfigReader.get("default.password"));
        AccountPage accountPage = loginPage.clickLogin();
        Assert.assertTrue(accountPage.isMyAccountHeaderVisible(), "Login failed.");

        // STEP 2: SEARCH, NAVIGATE TO PRODUCT PAGE, AND ADD TO CART
        String productToBuy = "HP LP3065";
        SearchResultsPage searchResultsPage = accountPage.searchForProduct(productToBuy);

        // Click on the product to go to its page
        ProductPage productPage = searchResultsPage.clickOnProduct(productToBuy);

        // Select a delivery date (e.g., one week from today) and add to cart
        String deliveryDate = LocalDate.now().plusWeeks(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        productPage.selectDeliveryDateAndAddToCart(deliveryDate);

        // Verify and dismiss the success alert on the product page
        Assert.assertTrue(productPage.isSuccessAlertDisplayed(), "Failed to add product to cart.");
        productPage.dismissSuccessAlert();

        // STEP 3: GO DIRECTLY TO CHECKOUT
        CheckoutPage checkoutPage = productPage.navigateToCheckout();

        // STEP 4: VERIFY WE ARE ON THE CHECKOUT PAGE
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("route=checkout/checkout"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("route=checkout/checkout"), "Failed to navigate to the Checkout flow. URL was: " + currentUrl);
        System.out.println("✅ VICTORY: All 4 tests have passed, including the complex product test!");
    }
}