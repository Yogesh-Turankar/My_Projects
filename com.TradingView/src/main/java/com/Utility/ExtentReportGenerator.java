package com.Utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportGenerator {
	
	public static ExtentReports extent;
	
	public static ExtentReports getExtentReports() {
		String reportPath="C:\\Users\\Yogesh\\eclipse-workspace\\com.TradingView\\Reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
		reporter.config().setDocumentTitle("Test report");
		reporter.config().setReportName("Automation report");
		reporter.config().setTheme(Theme.DARK);
		
		extent= new ExtentReports();
		extent.attachReporter(reporter);
		
		extent.setSystemInfo("System", "U-41");
		extent.setSystemInfo("QA", "Yogesh");
		extent.setSystemInfo("Environment", "Stage");
		extent.setSystemInfo("Browser", "Chrome");
		return extent;
	}

}
