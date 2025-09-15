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
    By menuButton = By.xpath("//button[@id='react-burger-menu-btn']");
    By logoutLink = By.xpath("//a[@id='logout_sidebar_link']");
    By inventoryContainer = By.xpath("//div[@class='app_logo']");

    public SwagLabsHomePage(WebDriver driver) {
        this.driver = driver;
    }

    // To verify user is on Inventory page
    public boolean isInventoryPageExists() {
        try {
            return driver.findElement(inventoryContainer).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Handle alert using switchTo() and Logout
    public void handleAlertAndLogout() {
        try {
            Alert alert = driver.switchTo().alert(); // switch to alert
            System.out.println("Alert text: " + alert.getText());
            alert.accept(); // click OK
        } catch (Exception e) {
            System.out.println("No alert present after login.");
        }

        clickLogout();
    }

    // Click Logout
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
