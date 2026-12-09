package com.toolshop.steps;

import com.thoughtworks.gauge.Step;
import com.toolshop.core.ConfigManager;
import com.toolshop.pages.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();

    @Step("Open the login page")
    public void openLoginPage() {
        loginPage.openLoginPage();
    }

    @Step("Enter valid credentials")
    public void enterValidCredentials() {
        loginPage.enterEmail(ConfigManager.get("valid_email"));

        loginPage.enterPassword(ConfigManager.get("valid_password"));
    }

    @Step("Click the login button")
    public void clickLoginButton() {
        loginPage.clickLoginButton();
    }

    @Step("Verify successful login")
    public void verifySuccessfulLogin() {
        assertThat(loginPage.isLoginSuccessful()).as("User should successfully log in").isTrue();
    }
}