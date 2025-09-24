package com.mycompany.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchResultsPage extends BasePage {

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicks on the product link to navigate to its dedicated page.
     * @param productName The name of the product to click on.
     * @return An instance of the ProductPage.
     */
    public ProductPage clickOnProduct(String productName) {
        By productLink = By.linkText(productName);
        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
        return new ProductPage(driver);
    }

    // Note: The 'addProductToCart' and alert methods are removed from here
    // because they are not applicable to products without a direct 'Add to Cart' button.
}