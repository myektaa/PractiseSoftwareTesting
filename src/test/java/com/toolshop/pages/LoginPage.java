package com.toolshop.pages;

import com.toolshop.core.ConfigManager;
import com.toolshop.core.LocatorManager;
import com.toolshop.utils.WaitUtils;

public class LoginPage extends BasePage {

    private static final String PAGE = "login";

    public void openLoginPage() {
        navigateTo(ConfigManager.getBaseUrl() + "auth/login");
    }

    public void enterEmail(String email) {
        type(LocatorManager.getLocator(PAGE, "emailInput"), email);
    }

    public void enterPassword(String password) {
        type(LocatorManager.getLocator(PAGE, "passwordInput"), password);
    }

    public void enterCredentials(String email, String password) {
        enterEmail(email);
        enterPassword(password);
    }

    public void clickLoginButton() {
        click(LocatorManager.getLocator(PAGE, "loginButton"));
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isLoginSuccessful() {

        WaitUtils.waitForUrlContains("/account");

        WaitUtils.waitForText(LocatorManager.getLocator(PAGE, "pageTitle"), "My account");

        return getText(LocatorManager.getLocator(PAGE, "pageTitle")).equalsIgnoreCase("My account");
    }

    public void enterInvalidEmail(){

    }
}