package org.example.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {

	
	
	
	public static ExtentReports reportConfig() {
		//String path =System.getProperty("user.dir")+"/reports/index.html";
		String path= System.getProperty("user.dir")+ "//extreports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	    reporter.config().setDocumentTitle("MakeMyTrip");
	    reporter.config().setReportName("Train Booking");
	    
	    
	    ExtentReports report = new ExtentReports();
	    report.attachReporter(reporter);
	    return report;
	}

	
}
