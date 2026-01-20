package com.example.tests;

import com.example.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginDisplaysSuccessMessage() {
        LoginPage loginPage = new LoginPage()
                .open(baseUrl)
                .login("tomsmith", "SuperSecretPassword!");

        String message = loginPage.getFlashMessage();
        Assert.assertTrue(message.contains("You logged into a secure area!"),
                "Success message should be displayed.");
    }

    @Test
    public void invalidLoginShowsErrorMessage() {
        LoginPage loginPage = new LoginPage()
                .open(baseUrl)
                .login("invalid-user", "invalid-pass");

        String message = loginPage.getFlashMessage();
        Assert.assertTrue(message.contains("Your username is invalid!"),
                "Error message should be displayed.");
    }
}
