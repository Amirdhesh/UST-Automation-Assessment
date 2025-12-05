package stepdefinition;

import static org.testng.Assert.assertFalse;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import PageObjectModel.Registration;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ReportGenerator;
import utility.Screenshot;

public class TC02_InvalidRegistration {
	WebDriver driver;
	Registration reg;
	public TC02_InvalidRegistration(){
		this.driver = hook.driver;
		reg = new Registration(this.driver);
	}
	@When("user register with invalid {string} {string} {string} {string} {string}")
	public void user_register_with_invalid(String string, String string2, String string3, String string4, String string5) {
		reg.fillDetails(string, string2, string3, string4, string5);
	    reg.clickRegister();
	}
	
	@Then("System displays error message")
	public void system_displays_error_message() throws IOException {
		try {
	    	assertFalse(reg.checkURL());
	    	ReportGenerator.logTestResult("InvalidRegistration", LogStatus.PASS, "Success");
	    }catch(AssertionError e) {
	    	ReportGenerator.logTestResult("InvalidRegistration", LogStatus.FAIL, e.getMessage());
	    	Screenshot.takeScreenshot(driver, "validRegistration");
	    }
	}
}
