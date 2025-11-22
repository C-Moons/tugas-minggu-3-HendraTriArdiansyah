package com.juaracoding.hendra.labs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginButton = By.id("login-button");

    public LoginPage(WebDriver driver){
        super(driver);
    }

    public void inputUsername(String userName){
        waitingElementReady(username).sendKeys(userName);
    }

    public void inputPassword(String Password){
        waitingElementReady(password).sendKeys(Password);
    }

    public void clickLoginButton(){
        waitingElementReady(loginButton).click();
    }

        public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    public void login(String username, String password){
        inputUsername(username);
        inputPassword(password);
        clickLoginButton();
    }
}
