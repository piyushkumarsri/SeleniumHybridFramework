package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pageBase.ConfigDriver;

public class RegistraionObject extends ConfigDriver {
	//constructor
	public RegistraionObject(WebDriver driver){
	super(driver);
	PageFactory.initElements(driver, this);
	}
	// Locator

	@FindBy(id="input-firstname") WebElement firstName;
	@FindBy(id="input-lastname") WebElement lastName;
	@FindBy(id="input-email") WebElement email;
	@FindBy(id="input-telephone") WebElement telephone;
	@FindBy(id="input-password") WebElement password;
	@FindBy(id="input-confirm") WebElement confirmPassword;
	@FindBy(xpath="//input[@name='newsletter' and @value='0']") WebElement subscribe;
	@FindBy(xpath="//input[@type='submit']") WebElement continueButton;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") WebElement warningText;
	@FindBy(xpath="//input[@type='checkbox' and @value='1']") WebElement checkBoxPrivacy;
	
	
	
	//Methods
	
	public void setFirstName(String name) {
		firstName.sendKeys(name);
	}
	public void setLastName(String last_name) {
		lastName.sendKeys(last_name);
	}
	public void setEmail(String emalid) {
		email.sendKeys(emalid);
	}
	public void setTelephone(String tele_num) {
		telephone.sendKeys(tele_num);
	}
	public void setPassword(String pasWord) {
		password.sendKeys(pasWord);
	}
	public void setConfirmPassword(String conPassword) {
		confirmPassword.sendKeys(conPassword);
	}
	public boolean selectnewLetterRadioButton() {
		boolean noRadio=subscribe.isSelected();
		return noRadio;
	}
	public void clickOnContinueButton() {
		continueButton.click();
	}
	public String getWarningText() {
		String warnigMessage=warningText.getText();
		return warnigMessage;
	}
	public void clickOnPrivacyCheckBox() {
		checkBoxPrivacy.click();
	}

}
