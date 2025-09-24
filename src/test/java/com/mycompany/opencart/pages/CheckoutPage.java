package com.mycompany.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {
    private final By pageHeader = By.xpath("//h1[text()='Checkout']");
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }
    public boolean isPageHeaderVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}