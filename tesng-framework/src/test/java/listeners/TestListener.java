package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import base.BaseTest;
import reports.ExtentManager;
import utilities.ScreenshotUtil;

public class TestListener implements ITestListener{
	ExtentReports extent=ExtentManager.getReport();
	ExtentTest test;
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		System.out.println("Test Failed" +result.getName());
		if (result.getThrowable()!=null)
		{
			result.getThrowable().printStackTrace();
		}
		
//		try {
//			Object obj=result.getInstance();
//			BaseTest base=(BaseTest)obj;
//			ScreenSshotUtil.takeScreenshot(base.driver,result.getName());
//			test.addScreenCaptureFromPath("screenshots/"+result.getName()+".png");
//			
//		}
//		catch(Exception e)
//		{
//			e.printStackTrace();
//		}
	}
	@Override
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("Test Failed" +result.getName());
	}@Override
	public void onTestStart(ITestResult result)
	{
		test=extent.createTest(result.getName());
	}
	@Override
	public void onFinish(ITestContext context)
	{
		extent.flush();
	}
}
