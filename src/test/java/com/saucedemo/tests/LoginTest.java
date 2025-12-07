package com.saucedemo.tests;

import com.saucedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testSuccessfulLogin(){
        LoginPage login = new LoginPage(driver);
        login.load();
        login.login("standard_user", "secret_sauce");

        InventoryPage inv = new InventoryPage(driver);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        Assert.assertTrue(inv.isLoaded());
    }
}