package com.mycompany.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage {
    private final By myAccountHeader = By.xpath("//h2[text()='My Account']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }
    public boolean isMyAccountHeaderVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(myAccountHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}