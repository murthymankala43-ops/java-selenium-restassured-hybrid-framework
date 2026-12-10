package com.automation.tests.ui;

import com.automation.base.BaseTest;
import com.automation.config.ConfigReader;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginUiTests extends BaseTest {

    @Test(description = "Verify standard user can log in successfully")
    public void validUserCanLogin() {
        LoginPage loginPage = new LoginPage()
                .open(ConfigReader.get("ui.baseUrl"));

        ProductsPage productsPage = loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(productsPage.isDisplayed(), "Products page should be displayed after login.");
        Assert.assertEquals(productsPage.getPageTitle(), "Products");
    }
}
