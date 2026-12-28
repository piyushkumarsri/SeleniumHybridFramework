package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePageObject;
import pageObjects.LoginObject;
import pageObjects.MyAccountObject;
import testBase.SetUpBrowser;

public class LoginTest extends SetUpBrowser {
	
	@Test
	public void loginTest() {
		//Home Page Element
		HomePageObject hmo=new HomePageObject(driver);
		hmo.clickOnMyAccount();
		hmo.clickOnLogin();
		//Login Page
		LoginObject lo=new LoginObject(driver);
		lo.setEmailAddress(pr.getProperty("email"));
		lo.setPassword(pr.getProperty("password"));
		lo.clickonLoginbutton();
		//validation
		MyAccountObject myacc=new MyAccountObject(driver);
		String act_myAccountText=myacc.getMyAccountText();
		Assert.assertEquals(act_myAccountText, "My Account");
	}

}
