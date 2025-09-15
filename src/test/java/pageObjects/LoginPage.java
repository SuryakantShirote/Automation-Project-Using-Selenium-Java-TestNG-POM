package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // Locators
    private By userField = By.id("user-name");
    private By pwdField = By.id("password");
    private By loginBtn = By.id("login-button");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterUsername(String username) {
        driver.findElement(userField).clear();
        driver.findElement(userField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(pwdField).clear();
        driver.findElement(pwdField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    // Utility method (optional if you want one-shot login)
//    public void login(String username, String password) {
//        enterUsername(username);
//        enterPassword(password);
//        clickLogin();
//    }
}
