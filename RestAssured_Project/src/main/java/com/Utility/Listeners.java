package com.Utility;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Listeners implements ITestListener {
	
	ExtentReports extent=ExtentReportGenerator.getExtentReports();
	ThreadLocal<ExtentTest> extentTest=new ThreadLocal<ExtentTest>();
	public void onTestStart(ITestResult result) {
		ObjectRepo.test=extent.createTest(result.getTestClass().getName()+"=="+result.getMethod().getMethodName());
		extentTest.set(ObjectRepo.test);
	}
	public void onTestSuccess(ITestResult result) {
		ObjectRepo.test.log(Status.PASS, "Test Case Pass");
	}
	public void onTestFailure(ITestResult result) {
		ObjectRepo.test.log(Status.FAIL, "Test Failed"+result.getThrowable());
	}
	public void onTestSkipped(ITestResult result) {
		ObjectRepo.test.log(Status.SKIP, "Test Skipped");
	}
	public void onFinish(ITestContext context) {
		extent.flush();
	}
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}
		
	

}
