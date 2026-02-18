package base;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Base {
	  public WebDriver driver;
	  String url="https://demo.evershop.io/";
	  ExtentHtmlReporter report;
		protected ExtentTest test;
		protected ExtentReports extent;
	
	
	
	@BeforeTest

	public void setup(){
		report=new ExtentHtmlReporter("./Report/myreport.html");
		report.config().setDocumentTitle("Automation testing");
		report.config().setReportName("Functional Testing");
		report.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(report);
		
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("Testername", "Nikitha");
		extent.setSystemInfo("Browser", "Chrome");
		
		
	
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
	}

@BeforeMethod
    public void url() {
        driver.get(url);
}

@AfterMethod
public void browserclose(ITestResult result) {
	if(result.getStatus()==ITestResult.FAILURE)
	{
		test.log(Status.FAIL, "Testcase failed"+result.getName());
		test.log(Status.FAIL, "Testcase failed"+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SKIP)
	{
		test.log(Status.SKIP, "Test case skipped"+result.getName());
		test.log(Status.SKIP, "Test case skipped"+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SUCCESS)
	{
		test.log(Status.PASS, "Test case passed"+result.getName());
	}
	
}

@AfterTest
public void end() {
	driver.quit();
	extent.flush();
}


}
