package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePageObject;
import pageObjects.LoginObject;
import pageObjects.MyAccountObject;
import testBase.SetUpBrowser;
import utilities.ExcelUtility;

public class LoginTestExcelData extends SetUpBrowser {
	String path=System.getProperty("user.dir")+"\\testData\\loginDeatil.xlsx";
	String sheetName="Sheet1";
	@Test
	public void loginTest() throws IOException {
		//Home Page Element
		HomePageObject hmo=new HomePageObject(driver);
		hmo.clickOnMyAccount();
		hmo.clickOnLogin();
		//Login Page
		LoginObject lo=new LoginObject(driver);
		int rowsCount=ExcelUtility.getRowCount(path, sheetName);
		for(int r=1;r<=rowsCount;r++) {
			String emailID=ExcelUtility.getCellData(path, sheetName, r, 0);
			String password=ExcelUtility.getCellData(path, sheetName, r, 1);
			lo.setEmailAddress(emailID);
			System.out.println(emailID);
			lo.setPassword(password);
			lo.clickonLoginbutton();
			// My Account Page
			try {
			MyAccountObject myacc=new MyAccountObject(driver);
			//validation
			String act_myAccountText=myacc.getMyAccountText();
			Assert.assertEquals(act_myAccountText, "My Account");
				//System.out.println("invalid login detail");
			}catch(Exception ex) {
				System.out.println("login data is not valid");
			}
			finally {
				driver.manage().deleteAllCookies();
				driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
			}
		
			
		}
		
		
	
	}

}
