package com.example.tests;

import com.example.pages.LoginPage;
import com.example.pages.SecureAreaPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void shouldLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver, timeoutSeconds).open();
        SecureAreaPage secureAreaPage = loginPage.loginExpectSuccess(
                "tomsmith",
                "SuperSecretPassword!"
        );

        Assert.assertTrue(secureAreaPage.getHeading().contains("Secure Area"),
                "Expected secure area heading to be visible.");
        Assert.assertTrue(secureAreaPage.getFlashMessage().contains("You logged into a secure area!"),
                "Expected success message after login.");
    }

    @Test
    public void shouldShowErrorForInvalidCredentials() {
        LoginPage loginPage = new LoginPage(driver, timeoutSeconds).open();
        loginPage.loginExpectFailure("invalid", "invalid");

        Assert.assertTrue(loginPage.getFlashMessage().contains("Your username is invalid!"),
                "Expected invalid username message.");
    }
}
