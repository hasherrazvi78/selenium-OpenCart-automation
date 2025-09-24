package com.mycompany.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.stream.Collectors;

public class ShoppingCartPage extends BasePage {
    private final By pageHeader = By.xpath("//h1[contains(text(), 'Shopping Cart')]");
    private final By cartRows = By.xpath("//div[@id='content']//form//table/tbody/tr");
    private final By productNameInRow = By.xpath("./td[2]/a");

    // THIS IS THE ONLY LINE THAT CHANGES. We are now targeting the reliable header link.
    private final By checkoutButton = By.xpath("//div[@id='top-links']//a[@title='Checkout']");

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageHeaderVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public List<String> getProductNamesInCart() {
        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartRows));
        return rows.stream().map(row -> row.findElement(productNameInRow).getText()).collect(Collectors.toList());
    }

    public CheckoutPage proceedToCheckout() {
        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", checkoutBtn);
        return new CheckoutPage(driver);
    }
}