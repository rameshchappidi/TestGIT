package com.example.framework.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl + "/login");
        return this;
    }

    public LoginPage enterUsername(String username) {
        type(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public LoginPage submitLogin() {
        click(loginButton);
        return this;
    }

    public LoginPage login(String username, String password) {
        return enterUsername(username).enterPassword(password).submitLogin();
    }

    public String getFlashMessage() {
        return getText(flashMessage);
    }
}
