package basepkge;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITest;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkge.AddPropertyDetailsPage;
import pagepkge.HomePage;
import pagepkge.UserLogin;

public class BaseClass {
	
	
public static WebDriver driver;
	
	public static UserLogin ob;
	public static HomePage ob1;
	public static AddPropertyDetailsPage ob2;
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	
	
	@BeforeTest
	
	public void setUp() {
		
		reporter= new ExtentSparkReporter("./ExtentReport/Report.html");
		reporter.config().setDocumentTitle("AutomationReport");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.STANDARD);
		 extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "windows10");
		extent.setSystemInfo("TesterName", "abc");
		extent.setSystemInfo("Browser Name", "Chrome");
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
		
	}
	
	@BeforeMethod
	
	public void loginPageObject(Method method) {
	
	
		ob= new UserLogin(driver);
	   ob1=new HomePage(driver);
	   ob2=new AddPropertyDetailsPage(driver);
	 //  test=extent.createTest(method.getName());

}
	@AfterMethod
	
	public void browserClose(ITestResult result) throws IOException {
		
		if(result.getStatus()==ITestResult.FAILURE) {
		   test.log(Status.FAIL, "test case failed is"+result.getName());
		   test.log(Status.FAIL, "test case failed is "+result.getThrowable());
		String screenshotpath=screenshotMethod(driver,result.getName());
			test.addScreenCaptureFromPath(screenshotpath);
		}else if (result.getStatus()==ITestResult.SKIP) {
			
		test.log(Status.SKIP, "test case skipped is"+result.getName());
			
			
		}
		else if(result.getStatus()==ITestResult.SUCCESS) {
			
			test.log(Status.PASS,"test case passed is " +result.getName());
			
		}
		
	}
	
	public static String screenshotMethod(WebDriver driver,String screenshotname) throws IOException
	{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination="./ScreenShot/"+screenshotname +".jpeg";
		FileHandler.copy(src, new File(destination));
		return destination;
		
	}
	@AfterTest
	
	public void tearDown() {
		
		extent.flush();
		
		
		driver.quit();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
