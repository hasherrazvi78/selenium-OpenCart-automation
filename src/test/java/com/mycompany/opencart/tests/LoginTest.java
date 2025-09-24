package com.mycompany.opencart.tests;

import com.mycompany.opencart.base.BaseTest;
import com.mycompany.opencart.pages.AccountPage;
import com.mycompany.opencart.pages.HomePage;
import com.mycompany.opencart.pages.LoginPage;
import com.mycompany.opencart.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test(priority = 1, description = "Verify that a user can log in with valid credentials.")
    public void successfulLoginTest() {
        HomePage home = new HomePage(driver);
        LoginPage login = home.navigateToLoginPage();
        login.enterEmail(ConfigReader.get("default.username"));
        login.enterPassword(ConfigReader.get("default.password"));
        AccountPage account = login.clickLogin();
        Assert.assertTrue(account.isMyAccountHeaderVisible(), "My Account header should be visible after login.");
    }
}