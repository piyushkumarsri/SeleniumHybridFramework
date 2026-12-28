package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePageObject;
import pageObjects.LoginObject;
import pageObjects.MyAccountObject;
import testBase.SetUpBrowser;
import utilities.ExcelUtility;

public class LoginTestDDT extends SetUpBrowser {
	
	@Test(dataProvider="dp1")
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
			driver.manage().deleteAllCookies();
			driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		
		
	}
	@DataProvider(name="dp1")
	public String[][] loginData() {
		String[][] datum= {
				{"savkej117@mail.com","ert456@@"},
				{"kej117@mail.com","123abcd"},
				{"saurabh@gmail.com","123456"}
				
				
				         };
		return datum;
		
	}

}
