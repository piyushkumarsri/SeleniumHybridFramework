package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.SetUpBrowser;

public class ExtentReport implements ITestListener {
	ExtentSparkReporter spark; //template: title, theme, report name
	ExtentReports extent; // System Information: os name, tester name, browser name
	ExtentTest test; // test case names, Status of test
	String reportName;
	public void onStart(ITestContext context) {
	/*
	SimpleDateFormat sdf=new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss");
      Date dt=new Date();
      reportName=sdf.format(dt); */
	  // method chaining
	  reportName=new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
      spark=new ExtentSparkReporter(System.getProperty("user.dir")+"\\reports\\extentrport"+reportName+".html");
	  spark.config().setDocumentTitle("Automation Testing");
	  spark.config().setTheme(Theme.DARK);
	  spark.config().setReportName("Core functionality");
	  extent=new ExtentReports();
	  extent.attachReporter(spark);
	  //extent.setSystemInfo("Operating System", "Window 10");
	  extent.setSystemInfo("Reporter Name", "saurabh");
	  extent.setSystemInfo("env_name", "production");
	  //extent.setSystemInfo("Browser Name", "chrome");
	  String broVal=context.getCurrentXmlTest().getParameter("browser");
	  extent.setSystemInfo("Browser Name",broVal);
	  String osVal=context.getCurrentXmlTest().getParameter("os");
	  extent.setSystemInfo("Operating System", osVal);
	  
	  }
	public void onTestStart(ITestResult result) {   // result keeps test detail
	 // test= extent.createTest(result.getName());
	  
	  }
	 public void onTestSuccess(ITestResult result) {
		 test= extent.createTest(result.getName());
		 test.log(Status.PASS,"Test Case Pass"+ result.getName());
		  }
	 public void onTestFailure(ITestResult result) {

		 test= extent.createTest(result.getName());
		 test.log(Status.FAIL,"Test Case Fail"+ result.getName());
		 test.log(Status.FAIL," Error Reason"+ result.getThrowable());
	    
			/* try {
				 String imagePath=new SetUpBrowser().captureScreeShot(result.getName());
				 test.addScreenCaptureFromPath(imagePath); 
			 }catch(Exception e) {
				 e.printStackTrace();
			 }*/
	
		  }
	 public void onTestSkipped(ITestResult result) {
		 //test= extent.createTest(result.getName());
		 test= extent.createTest(result.getTestClass().getName());
		 
		 test.log(Status.SKIP,"Test Case Skip"+ result.getName());
		 test.log(Status.SKIP," Skip Reason"+ result.getThrowable());
		
		  }
	 public void onFinish(ITestContext context) {
		extent.flush();
		String pathExtentReport=System.getProperty("user.dir")+"\\reports\\extentrport"+reportName+".html";
		File extReport=new File(pathExtentReport);
		try {
			Desktop.getDesktop().browse(extReport.toURI());
		}catch(IOException e) {
			e.printStackTrace();
		}
		  }



}
