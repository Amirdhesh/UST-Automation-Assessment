package utility;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class ReportGenerator {
	  public static ExtentReports extent;
	  public static ExtentTest logger;
	  @BeforeSuite
	  public void beforeSuite() {
		  extent = new ExtentReports("C:\\Users\\Administrator\\Desktop\\ASSESSMENT\\DemoWebShop\\reports\\report.html",true);
	  }
	
	  @AfterSuite
	  public void afterSuite() {
		  extent.flush();
		  extent.close();
	  }
	  
	  public static void logTestResult(String testName, LogStatus status, String message) { 
		  if (extent == null) {
	            System.err.println("ExtentReports has not been initialized!");
	            return;
	        }
		  logger = extent.startTest(testName);

	        logger.log(status, message);      
	        extent.endTest(logger);
	    }
}
