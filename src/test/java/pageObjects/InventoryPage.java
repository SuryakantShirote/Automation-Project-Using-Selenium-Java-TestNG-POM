package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class InventoryPage {

    private WebDriver driver;

    // Locators
    private By items = By.className("inventory_item");
    private By addBtns = By.cssSelector(".inventory_item button");
    private By cartBadge = By.cssSelector(".shopping_cart_badge");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public List<WebElement> getAllItems() {
        return driver.findElements(items);
    }

    public void addFirstItemToCart() {
        driver.findElements(addBtns).get(0).click();
    }

    public void addItemToCartByIndex(int index) {
        List<WebElement> buttons = driver.findElements(addBtns);
        if (index >= 0 && index < buttons.size()) {
            buttons.get(index).click();
        } else {
            throw new IllegalArgumentException("Invalid item index: " + index);
        }
    }

    public String getCartBadge() {
        return driver.findElement(cartBadge).getText();
    }

    public int getCartCount() {
        String badgeText = driver.findElement(cartBadge).getText();
        return Integer.parseInt(badgeText);
    }
}
