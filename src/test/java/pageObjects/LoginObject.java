package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pageBase.ConfigDriver;

public class LoginObject extends ConfigDriver{
	public LoginObject(WebDriver driver){
		super(driver);
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="input-email") WebElement emailAddress;
	@FindBy(id="input-password") WebElement passWord;
	@FindBy(xpath="//input[@type='submit']") WebElement loginButton;
	 
	public void setEmailAddress(String email) {
		emailAddress.sendKeys(email);
	}
	public void setPassword(String password) {
		passWord.sendKeys(password);
	}
	public void clickonLoginbutton() {
		loginButton.click();
	}
	
}
