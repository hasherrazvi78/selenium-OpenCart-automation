package com.mycompany.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    private final By emailField = By.id("input-email");
    private final By passwordField = By.id("input-password");
    private final By loginButton = By.xpath("//input[@value='Login']");
    private final By warningMessage = By.xpath("//div[contains(@class, 'alert-danger')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }
    public AccountPage clickLogin() {
        driver.findElement(loginButton).click();
        return new AccountPage(driver);
    }
    public boolean isWarningDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(warningMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}