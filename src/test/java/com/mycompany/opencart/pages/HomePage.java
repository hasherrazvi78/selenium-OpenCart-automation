package com.mycompany.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    // Locators specific to the Home Page
    private final By myAccountDropdown = By.xpath("//a[@title='My Account']");
    private final By loginLink = By.linkText("Login");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage navigateToLoginPage() {
        WebElement myAccount = wait.until(ExpectedConditions.elementToBeClickable(myAccountDropdown));
        myAccount.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginLink)).click();
        return new LoginPage(driver);
    }

    // The searchForProduct method is no longer needed here because it's inherited from BasePage.
}