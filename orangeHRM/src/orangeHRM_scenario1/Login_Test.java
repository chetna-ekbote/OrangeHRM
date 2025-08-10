package orangeHRM_scenario1;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Login_Test {
	WebDriver d1;
	HRM_Scenario1LoginPage login;
	static ExtentReports report;
	ExtentTest test;
	String filePath ="C:\\Users\\prasa\\Desktop\\chetna\\StarAgile Course\\module 3 selenium\\selenium workspace\\automation project\\src\\capstone\\LogInData.xlsx";

	
	@BeforeSuite
	public void setReport() {
		report = Scenario1_ExtentReport.HRM_Report();
	}
	
	@BeforeMethod
	public void Base() {
		d1 = new ChromeDriver();
		d1.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d1.manage().window().maximize();
		login= new HRM_Scenario1LoginPage(d1); 
	}

	@DataProvider(name ="LoginData")
	public Object[][] getdata() throws IOException{
		return ExcelFileReading.senddata(filePath,"Sheet2");
	}
	
	@Test(dataProvider = "LoginData")
	public void loginTest(String user,String pass) {
		test = report.createTest("Login Test");
		login.Login(user, pass);
		login.sleep();
		
		boolean isLoggedIn = false;
		try {
			WebElement dashboard = d1.findElement(By.xpath("//*[@id=\"app\"]/div/div/header/div/div/span/h6"));
			isLoggedIn = dashboard.isDisplayed();
		} catch (Exception e) {
			isLoggedIn = false;
		}
		
		if(isLoggedIn) {
			System.out.println(" Login successful ");
			Assert.assertTrue(isLoggedIn, "Dashboard");
			String SSpath = takeScreenShot(user);
			test.addScreenCaptureFromPath(SSpath);
			login.logout();
			login.sleep();
			test.pass("LogIn sucessfully.");
			


		}else {
			System.out.println("Invalid credential");
		}
		String SSpath = takeScreenShot(user);
		test.addScreenCaptureFromPath(SSpath);

	}
	
	public String takeScreenShot(String user) {
		String timestamp = String.valueOf(System.currentTimeMillis());
		String FileLocationPath =("ss/"+ "Login_Admin_"+ user + "_" + timestamp + ".jpeg");
		try {
			File fileLocation = ((TakesScreenshot)d1).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(fileLocation, new File(FileLocationPath));
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		return FileLocationPath;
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
