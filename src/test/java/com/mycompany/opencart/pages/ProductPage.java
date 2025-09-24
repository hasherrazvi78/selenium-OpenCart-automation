package com.mycompany.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

// This "extends BasePage" gives this class access to all methods in BasePage
public class ProductPage extends BasePage {

    private final By deliveryDateInput = By.xpath("//label[contains(text(),'Delivery Date')]/following-sibling::div//input");
    private final By addToCartButton = By.id("button-cart");
    private final By successAlert = By.xpath("//div[contains(@class, 'alert-success')]");
    private final By successAlertCloseButton = By.xpath("//div[contains(@class, 'alert-success')]/button[@class='close']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void selectDeliveryDateAndAddToCart(String date) {
        WebElement dateInput = wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateInput));
        dateInput.clear();
        dateInput.sendKeys(date);
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public boolean isSuccessAlertDisplayed() {
        try {
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(successAlert, "Success: You have added"));
        } catch (Exception e) {
            return false;
        }
    }

    public void dismissSuccessAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(successAlertCloseButton)).click();
    }
}