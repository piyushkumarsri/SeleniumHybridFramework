package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

//@Listeners(utilities.MyListener.class)
public class SetUpBrowser {
	 //private static ThreadLocal<WebDriver> tdriver = new ThreadLocal<>();
	 //public WebDriver driver;
    static public WebDriver driver;
	public Logger logger;
	public Properties pr;

	@BeforeClass
	@Parameters({"browser","os"})
	public void setUp(String br,String os) throws IOException {
		
		//loading properties file
		pr=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
		pr.load(fis);
		//remote
		// OS XML itself
		if(pr.getProperty("env").equalsIgnoreCase("remote")) {
			DesiredCapabilities cap=new DesiredCapabilities();
			if(os.equalsIgnoreCase("window")) {
				cap.setPlatform(Platform.WIN10);
			}else if(os.equalsIgnoreCase("mac")) {
				
				cap.setPlatform(Platform.MAC);
			
			}else if(os.equalsIgnoreCase("linux")) {
				cap.setPlatform(Platform.LINUX);
			}else {
				System.out.println("No OS available");
				return;
			
		}
		
		// browser XML itself
		switch(br) {
		case "chrome":
			cap.setBrowserName("chrome");
			break;
		case "edge":
			cap.setBrowserName("MicrosoftEdge");
			break;
		case "firefox":
			cap.setBrowserName("firefox");
			break;
		case "safari":
			cap.setBrowserName("safari");
			break;
		default:
			Assert.fail();
			
		}
		
		
	//driver=new RemoteWebDriver(new URL("http://172.23.48.1:4444/wd/hub"),cap);
	driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cap);

	if(driver!=null) {
	logger=LogManager.getLogger(this.getClass());
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	driver.get(pr.getProperty("url"));
	logger.info("Browser is succesfully opened");
	}
	
	}	
	 //browser checking
		if(pr.getProperty("env").equalsIgnoreCase("local")) {
		switch(br) {
		case "chrome":
			ChromeOptions option=new ChromeOptions();
			option.addArguments("--guest");
			driver=new ChromeDriver(option);
			break;
		case "edge":
			driver=new EdgeDriver();
			break;
		default:
			Assert.fail();
			
		}
		if(driver!=null) {
		logger=LogManager.getLogger(this.getClass());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(pr.getProperty("url"));
		logger.info("Browser is succesfully opened");
		}
		
	}
	}
	public String captureScreeShot(String tcname) {
   String timeStamp=new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
	TakesScreenshot ts=(TakesScreenshot)driver;
	File source_file=ts.getScreenshotAs(OutputType.FILE);
	String targetFilepath=System.getProperty("user.dir")+"\\screenshots\\"+timeStamp+".png";
	File target_location=new File(targetFilepath);
	System.out.println("checking");
	source_file.renameTo(target_location);
	return targetFilepath;
	}
//	@AfterClass
//	public void tearDown() {
//		driver.quit();
//	}
}
