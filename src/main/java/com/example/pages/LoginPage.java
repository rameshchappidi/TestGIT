package com.example.pages;

import com.example.config.ConfigLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final String PATH = "/login";
    private final String baseUrl;

    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");

    public LoginPage(WebDriver driver, long timeoutSeconds) {
        super(driver, timeoutSeconds);
        this.baseUrl = ConfigLoader.getBaseUrl();
    }

    public LoginPage open() {
        driver.get(baseUrl + PATH);
        return this;
    }

    public SecureAreaPage loginExpectSuccess(String username, String password) {
        submitLogin(username, password);
        return new SecureAreaPage(driver, timeoutSeconds);
    }

    public LoginPage loginExpectFailure(String username, String password) {
        submitLogin(username, password);
        return this;
    }

    public String getFlashMessage() {
        return normalizeMessage(getText(flashMessage));
    }

    private void submitLogin(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    private String normalizeMessage(String message) {
        return message.replace("\n", " ").trim();
    }
}
