package stepdefinition;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertThrows;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import PageObjectModel.Login;
import PageObjectModel.Registration;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ReportGenerator;
import utility.Screenshot;

public class TC01_Registration {
	WebDriver driver;
	Registration reg;
	public TC01_Registration(){
		this.driver = hook.driver;
		reg = new Registration(this.driver);
	}
	
	@Given("user is on the registration page")
	public void user_is_on_the_registration_page() {
	    reg.navigateToRegistrationPage();
	}
	
	@When("user register with valid {string} {string} {string} {string} {string}")
	public void user_register_with_valid(String string, String string2, String string3, String string4, String string5) {
	    reg.fillDetails(string, string2, string3, string4, string5);
	    reg.clickRegister();
	}
	@Then("System goes to the confirmation page")
	public void system_goes_to_the_confirmation_page() throws IOException {
	    try {
	    	assertTrue(reg.checkURL());
	    	ReportGenerator.logTestResult("Registration", LogStatus.PASS, "Success");
	    }catch(AssertionError e) {
	    	ReportGenerator.logTestResult("Registration", LogStatus.FAIL, e.getMessage());
	    	Screenshot.takeScreenshot(driver, "validRegistration");
	    }
	}

	
}
