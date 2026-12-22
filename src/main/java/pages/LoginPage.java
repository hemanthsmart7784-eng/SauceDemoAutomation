
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LoginPage extends BasePage {

    // Locators
    private By usernameField = By.id("user-name");

    private By passwordField = By.id("password");

    private By loginButton = By.id("login-button");

    private By errorMessage =
        By.cssSelector("[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver) {

        super(driver);
    }

    // Enter username
    public void enterUsername(String username) {

        enterText(usernameField, username);
    }

    // Enter password
    public void enterPassword(String password) {

        enterText(passwordField, password);
    }

    // Click login
    public void clickLogin() {

        click(loginButton);
    }

    // Login method
    public void login(String username, String password) {

        enterUsername(username);

        enterPassword(password);

        clickLogin();
    }

    // Get error message
    public String getErrorMessage() {

        return getText(errorMessage);
    }
}
