package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage extends BasePage {
    private final By heading = By.cssSelector("h2");
    private final By flashMessage = By.id("flash");
    private final By logoutButton = By.cssSelector("a.button.secondary.radius");

    public SecureAreaPage(WebDriver driver, long timeoutSeconds) {
        super(driver, timeoutSeconds);
    }

    public String getHeading() {
        return getText(heading).trim();
    }

    public String getFlashMessage() {
        return normalizeMessage(getText(flashMessage));
    }

    public LoginPage logout() {
        click(logoutButton);
        return new LoginPage(driver, timeoutSeconds);
    }

    private String normalizeMessage(String message) {
        return message.replace("\n", " ").trim();
    }
}
