package com.saucedemo.pages;
import org.openqa.selenium.*;

public class InventoryPage{
    private WebDriver driver;
    private final By productsTitle = By.className("title");

    public InventoryPage(WebDriver driver){ this.driver = driver; }

    public boolean isLoaded(){
        try { return driver.findElement(productsTitle).isDisplayed(); }
        catch(Exception e){ return false; }
    }
}