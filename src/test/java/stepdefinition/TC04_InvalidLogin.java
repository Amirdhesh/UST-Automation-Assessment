package stepdefinition;

import static org.testng.Assert.assertFalse;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import PageObjectModel.Login;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ReportGenerator;
import utility.Screenshot;

public class TC04_InvalidLogin {
	WebDriver driver;
	Login login;
	public TC04_InvalidLogin(){
		this.driver = hook.driver;
		login = new Login(this.driver);
	}
	@When("user login with invalid {string} and {string}")
	public void user_login_with_invalid_and(String string, String string2) throws InterruptedException {
		login.fillDetails(string, string2);
		login.clickLogin();
	}
	@Then("System displays invalid credientials")
	public void system_displays_invalid_credientials() throws IOException {
		 try {
		    	assertFalse(login.check());
		    	ReportGenerator.logTestResult("InvalidLogin", LogStatus.PASS, "Success");
		    }catch(AssertionError e) {
		    	ReportGenerator.logTestResult("InvalidLogin", LogStatus.FAIL, e.getMessage());
		    	Screenshot.takeScreenshot(driver, "validRegistration");
		    }
	}
}
