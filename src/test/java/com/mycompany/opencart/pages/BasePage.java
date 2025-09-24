package com.mycompany.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // --- Global Element Locators ---
    private final By shoppingCartLink = By.xpath("//a[@title='Shopping Cart']");
    private final By checkoutLink = By.xpath("//div[@id='top-links']//a[@title='Checkout']");
    private final By searchInput = By.name("search");
    private final By searchButton = By.xpath("//div[@id='search']//button");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // --- Global Methods ---
    public ShoppingCartPage navigateToShoppingCart() {
        wait.until(ExpectedConditions.elementToBeClickable(shoppingCartLink)).click();
        return new ShoppingCartPage(driver);
    }

    /**
     * Navigates directly to the checkout page using the header link.
     */
    public CheckoutPage navigateToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutLink)).click();
        return new CheckoutPage(driver);
    }

    public SearchResultsPage searchForProduct(String productName) {
        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        searchField.clear();
        searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        searchField.sendKeys(productName);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        return new SearchResultsPage(driver);
    }
}