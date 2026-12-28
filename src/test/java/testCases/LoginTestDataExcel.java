package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePageObject;
import pageObjects.LoginObject;
import pageObjects.MyAccountObject;
import testBase.SetUpBrowser;
import utilities.ExcelUtility;

public class LoginTestDataExcel extends SetUpBrowser {
	
	@Test(dataProvider="dploginexcel",dataProviderClass=utilities.DataProviderExcel.class)
	public void loginTest(String email, String password) throws IOException {
		//Home Page Element
		HomePageObject hmo=new HomePageObject(driver);
		hmo.clickOnMyAccount();
		hmo.clickOnLogin();
		//Login Page
		LoginObject lo=new LoginObject(driver);
		
		
			lo.setEmailAddress(email);
			lo.setPassword(password);
			lo.clickonLoginbutton();
			// My Account Page
			MyAccountObject myacc=new MyAccountObject(driver);
			//validation
			String act_myAccountText=myacc.getMyAccountText();
			Assert.assertEquals(act_myAccountText, "My Account");
			
		
		
	}
	@AfterMethod
	public void activeSession() {
		driver.manage().deleteAllCookies();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	}

}
