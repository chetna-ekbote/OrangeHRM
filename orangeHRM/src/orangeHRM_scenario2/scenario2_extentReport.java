package orangeHRM_scenario2;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class scenario2_extentReport {
	public static ExtentReports HRM_2Report() {
		ExtentSparkReporter htmlReport = new ExtentSparkReporter("HRM_2Report.html");
		ExtentReports report = new ExtentReports();
		report.attachReporter(htmlReport);
		
//		ExtentTest test;
		report.setSystemInfo("User", "Chetna");
		report.setSystemInfo("OS", "Windows 11");
		report.setSystemInfo("Company", "Open Source");
		report.setSystemInfo("Project","OrangeHRM");
		report.setSystemInfo("Browser", "Google Chrome");
		
		return report;
	}	
}
