package com.mycompany.opencart.tests;

import com.mycompany.opencart.base.BaseTest;
import com.mycompany.opencart.pages.HomePage;
import com.mycompany.opencart.pages.LoginPage;
import com.mycompany.opencart.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {
    @Test(priority = 2, description = "Verify that a warning message appears for invalid login.")
    public void invalidLoginTest() {
        // driver.get(ConfigReader.get("base.url")); // REMOVE THIS LINE

        HomePage home = new HomePage(driver);
        LoginPage login = home.navigateToLoginPage();
        login.enterEmail("invalid-" + System.currentTimeMillis() + "@test.com");
        login.enterPassword("InvalidPassword123");
        login.clickLogin();

        Assert.assertTrue(login.isWarningDisplayed(), "Warning message should be displayed for invalid credentials.");
    }
}