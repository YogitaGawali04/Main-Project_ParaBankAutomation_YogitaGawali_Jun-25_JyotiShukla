package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.google.common.io.Files;

public class ListenerImplementation extends BaseClass implements ITestListener {
	
	private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> testLog = new ThreadLocal<>();
    
    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        testLog.set(test);
    }

	
	 @Override
	    public void onTestSuccess(ITestResult result) {
	        System.out.println("✔ Test Passed: " + result.getName());
	        testLog.get().pass("Test Passed!");
	        
	        /*
			 * TakesScreenshot screenshot=(TakesScreenshot) driver; File
			 * scr=screenshot.getScreenshotAs(OutputType.FILE); File dest=new
			 * File("./ScreenShots/"+Math.random()+"TestSuccess.png"); try { Files.copy(scr,
			 * dest); }catch(IOException e) { e.printStackTrace(); }
			 */
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        System.out.println("❌ Test Failed: " + result.getName());
	        
	        
			  TakesScreenshot screenshot=(TakesScreenshot) driver; 
			  File scr=screenshot.getScreenshotAs(OutputType.FILE); 
			  File dest=new File("./ScreenShots/"+Math.random()+"TestSuccess.png"); 
			  try { 
				  Files.copy(scr, dest); 
				  }catch(IOException e) {
					  e.printStackTrace(); 
					  }
			 
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        System.out.println("⚠ Test Skipped: " + result.getName());
	        testLog.get().skip("Test Skipped");
	    }
	    
	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush();
	    }
	

}
