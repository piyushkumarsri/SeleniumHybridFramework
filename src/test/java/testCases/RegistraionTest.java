package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePageObject;
import pageObjects.RegistraionObject;
import testBase.SetUpBrowser;

public class RegistraionTest extends SetUpBrowser{
	
	@Test
	public void testRegistraionOnShopApp() {
		try {
		HomePageObject hm=new HomePageObject(driver);	
		hm.clickOnMyAccount();
		logger.info("click on MyAccount link....");
		hm.clickOnMyRegister();
		logger.info("click on MyRegister link....");
		RegistraionObject regPageObj=new RegistraionObject(driver);
		
		String[] datum=randomValue();
		regPageObj.setFirstName(datum[0]);
		logger.info("Name is successfully entered....");
		//String lastName=randomValuelastName();
		regPageObj.setLastName("kumari");
		logger.info(" last Name is successfully entered....");
		//System.out.println(datum[2]);
		regPageObj.setEmail(datum[2]);
		regPageObj.setTelephone(datum[1]);
		logger.info(" Telephone Number is successfully entered....");
		regPageObj.setPassword("123abcd");
		logger.info(" Password is successfully entered....");
		regPageObj.setConfirmPassword("123abcd");
		//regPageObj.clickOnPrivacyCheckBox();
		boolean radioButtonNew=regPageObj.selectnewLetterRadioButton();
		Assert.assertEquals(radioButtonNew, true);
		regPageObj.clickOnContinueButton();
		String warningMessage=regPageObj.getWarningText();
		Assert.assertEquals(warningMessage, "Warning: You must agree to the Privacy Policy!","Text is not matched");
		logger.info("Registraion completed.....");
		}catch(Exception ex) {
		logger.debug("check the problem...");
		logger.error("There is issue in app...");
	}
		
	}
	
	public String[] randomValue() {
		String fName=RandomStringUtils.insecure().nextAlphabetic(6).toLowerCase();
		String finalName=fName.substring(0, 1).toUpperCase()+fName.substring(1);
		String tNumber=RandomStringUtils.insecure().nextNumeric(10);
		String emailID=fName.substring(0, 3)+tNumber.substring(0, 3)+"@mail.com";
		String[] data={finalName,tNumber,emailID};
		//return new String[] {finalName,tNumber,};
		return data;
	}
	/*public String randomValuelastName() {
		String lName=RandomStringUtils.insecure().nextAlphabetic(6);
		return lName;
	}*/
	//Annonymous Array, on the spot array elements
	// new String[] {finalName,tNumber};
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}

