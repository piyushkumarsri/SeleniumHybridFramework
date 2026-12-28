package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pageBase.ConfigDriver;

public class HomePageObject extends ConfigDriver {
	public HomePageObject(WebDriver driver){
		super(driver);
		PageFactory.initElements(driver, this);
		}
	@FindBy(xpath="//span[text()='My Account']") WebElement myAccount;
	@FindBy(xpath="//a[contains(text(),'Register')]") WebElement registerLink;
	@FindBy(xpath="//a[contains(text(),'Login')]") WebElement loginLink;
	
	public void clickOnMyAccount() {
		myAccount.click();
	}
	public void clickOnMyRegister() {
		registerLink.click();
	}
	public void clickOnLogin() {
		loginLink.click();
	}
}
