package support;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentReportClass implements ITestListener , constants {
	ExtentReports report = new ExtentReports();
	ExtentSparkReporter htmlReporter = new ExtentSparkReporter("report/myreport.html");
	ExtentTest test;
	
	public void onTestStart(ITestResult result) {
		report.attachReporter(htmlReporter);
		 test = report.createTest(result.getMethod().getMethodName());
		 test.log(Status.INFO, " The test started");
	}

	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "The test passed");
		
	}

	public void onTestFailure(ITestResult result) {
		//to take screenshot when test case fails
		TakesScreenshot ts=(TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		String destination=System.getProperty("user.dir")+ File.separator + "screenshots" +  File.separator + result.getName() + ".png";
		File finalDestination=new File(destination);
		
		try {
			FileUtils.copyFile(source, finalDestination);
		} catch (IOException e) {
			e.printStackTrace();	
		}
		test.log(Status.FAIL, "The test failed").addScreenCaptureFromPath(destination);
		
	}

	public void onFinish(ITestContext context) {
		 test.log(Status.INFO, " The test finished");
		 report.flush();
	}
}
