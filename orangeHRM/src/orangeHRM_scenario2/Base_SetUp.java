package orangeHRM_scenario2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Base_SetUp {
	 public WebDriver d1;
	    public WebDriverWait wait;
	    public ExtentReports report;
	    public ExtentTest test;

		@BeforeSuite
		public void setupReport() {
			report = scenario2_extentReport.HRM_2Report();
		}
		
		@BeforeMethod
		public void SetDriveer() {
			d1 = new ChromeDriver();
			wait = new WebDriverWait(d1, Duration.ofSeconds(10));
			d1.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			d1.manage().window().maximize();
		
		}
		
		@AfterMethod
		public void aftermethod() {
			d1.quit();
			
		}
		
		@AfterSuite
		public void flushReport() {
			report.flush();
		}
		
}
