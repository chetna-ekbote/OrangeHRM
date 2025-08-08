package orangeHRM_scenario1;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Scenario1_ExtentReport {
	public static ExtentReports HRM_Report() {
		ExtentSparkReporter htmlReport = new ExtentSparkReporter("OrangeHRM_Report.html");
		ExtentReports report = new ExtentReports();
		report.attachReporter(htmlReport);
		
		report.setSystemInfo("User", "Chetna");
		report.setSystemInfo("OS", "Windows 11");
		report.setSystemInfo("Company", "Open Source");
		report.setSystemInfo("Project","OrangeHRM");
		report.setSystemInfo("Browser", "Google Chrome");
		
		return report;
		
		
	}

}
