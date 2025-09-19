package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddtocartPage {
	 WebDriver driver;
	
	@FindBy(xpath="//div[normalize-space()='Sauce Labs Backpack']") WebElement lnkBackpack;
	@FindBy(xpath="//button[@id='back-to-products']") WebElement txtbacktoproducts;
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']") WebElement btnaddtocart;
	@FindBy(xpath="//button[@id='remove-sauce-labs-backpack']") WebElement btnremove;
	
	   public AddtocartPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);  // 🔑 initializes all @FindBy elements
	    }

	public void Gotobackpack() {
		lnkBackpack.click();
	}
	
	public void backfrominfo() {
		txtbacktoproducts.click();
	}
	
	public void addtocart() {
		btnaddtocart.click();
	}
	
	public void removefromcart() {
		btnremove.click();
	}
	
}
