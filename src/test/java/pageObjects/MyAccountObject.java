package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pageBase.ConfigDriver;

public class MyAccountObject extends ConfigDriver{
   public MyAccountObject(WebDriver driver) {
	   super(driver);
	   PageFactory.initElements(driver, this);
   }
   @FindBy(xpath="//h2[contains(text(),'My Account')]") WebElement myAccountText;
   
   public String getMyAccountText() {
		String accountMessage=myAccountText.getText();
		return accountMessage;
	}
}
