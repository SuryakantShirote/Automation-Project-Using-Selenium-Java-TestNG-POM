//package pageObjects;
//
//import java.time.Duration;
//
//import org.openqa.selenium.Alert;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class SwagLabsHomePage {
//    WebDriver driver;
//
//    // Locators
//    By menuButton = By.id("react-burger-menu-btn");
//    By logoutLink = By.id("logout_sidebar_link");
//    By inventoryContainer = By.id("inventory_container");
//
//    public SwagLabsHomePage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    // 🔹 To verify user is on Inventory page (Login success check)
//    public boolean isInventoryPageExists() {
//        try {
//            return driver.findElement(inventoryContainer).isDisplayed();
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    // 🔹 Handle alert (if present) and Logout
//    public void handleAlertAndLogout() {
//        try {
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
//            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
//            System.out.println("Alert text: " + alert.getText());
//            alert.accept(); // OK click
//        } catch (Exception e) {
//            System.out.println("No alert present after login.");
//        }
//
//        clickLogout();
//    }
//
//    // 🔹 Click Logout
//    public void clickLogout() {
//        try {
//            driver.findElement(menuButton).click();
//            Thread.sleep(1000); // small wait for menu to open
//            driver.findElement(logoutLink).click();
//        } catch (Exception e) {
//            System.out.println("Unable to logout: " + e.getMessage());
//        }
//    }
//}
package pageObjects;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SwagLabsHomePage {
    WebDriver driver;

    // Locators
    By menuButton = By.id("react-burger-menu-btn");
    By logoutLink = By.id("logout_sidebar_link");
    By inventoryContainer = By.id("inventory_container");

    public SwagLabsHomePage(WebDriver driver) {
        this.driver = driver;
    }

    // ✅ To verify user is on Inventory page
    public boolean isInventoryPageExists() {
        try {
            return driver.findElement(inventoryContainer).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ Handle alert (if present) and Logout
    public void handleAlertAndLogout() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert text: " + alert.getText());
            alert.accept(); // click OK
        } catch (Exception e) {
            System.out.println("No alert present after login.");
        }

        clickLogout();
    }

    // ✅ Click Logout
    public void clickLogout() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            driver.findElement(menuButton).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink)).click();
        } catch (Exception e) {
            System.out.println("Unable to logout: " + e.getMessage());
        }
    }

	public Properties getAllItems() {
		// TODO Auto-generated method stub
		return null;
	}
}
