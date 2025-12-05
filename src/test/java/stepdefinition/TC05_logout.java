package stepdefinition;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import PageObjectModel.Login;
import PageObjectModel.Logout;
import PageObjectModel.Registration;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ReportGenerator;
import utility.Screenshot;

public class TC05_logout {
	WebDriver driver;
	Logout logout;
	Login login;
	public TC05_logout(){
		this.driver = hook.driver;
		logout = new Logout(this.driver);
		login = new Login(this.driver);
	}
	@Given("user is logged in {string} {string}")
	public void user_is_logged_in(String string, String string2) throws InterruptedException {
	    login.navigateToLoginPage();
	    login.fillDetails(string, string2);
	    login.clickLogin();
	}
	@When("user logout of the application")
	public void user_logout_of_the_application() {
	    logout.logout();
	}
	@Then("System goes to HOME page")
	public void system_goes_to_HOME_page() throws IOException {
	    	try {
		    	assertTrue(login.check());
		    	ReportGenerator.logTestResult("Logout", LogStatus.PASS, "Success");
		    }catch(AssertionError e) {
		    	ReportGenerator.logTestResult("Logout", LogStatus.FAIL, e.getMessage());
		    	Screenshot.takeScreenshot(driver, "validRegistration");
		    }
	}
	
}
