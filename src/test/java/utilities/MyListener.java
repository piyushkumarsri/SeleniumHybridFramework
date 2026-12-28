package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {
	public void onStart(ITestContext context) {
	   System.out.println("Template creation: report title, name, UI, it has common info, ");
	  }
	public void onTestStart(ITestResult result) {
	   System.out.println("before encountering any test");
	  }
	 public void onTestSuccess(ITestResult result) {
		 System.out.println("Any test case successfully execute");
		  }
	 public void onTestFailure(ITestResult result) {
		 System.out.println("Any test case is failed");
		  }
	 public void onTestSkipped(ITestResult result) {
		 System.out.println("Any test case is skip");
		  }
	 public void onFinish(ITestContext context) {
		 System.out.println("Overwrite the result on html report");
		  }



}
