package com.saucedemo.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.By;

public class LoginPage {
    private WebDriver driver;
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    public static final String URL = "https://www.saucedemo.com";

    public LoginPage(WebDriver driver){ this.driver = driver; }

    public void load(){ driver.get(URL); }

    public void login(String u, String p){
        driver.findElement(username).sendKeys(u);
        driver.findElement(password).sendKeys(p);
        driver.findElement(loginBtn).click();
    }
}