package stepdefinition;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import PageObjectModel.Login;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ReportGenerator;
import utility.Screenshot;

public class TC03_Login {
	WebDriver driver;
	Login login;
	public TC03_Login(){
		this.driver = hook.driver;
		login = new Login(this.driver);
	}
	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
	    login.navigateToLoginPage();
	}
	
	@When("user login with valid {string} and {string}")
	public void user_login_with_valid_and(String string, String string2) throws InterruptedException {
		 login.fillDetails(string, string2);
		 login.clickLogin();
	}
	@Then("System goes to the HOME page")
	public void system_goes_to_the_HOME_page() throws IOException {
	    try {
	    	assertTrue(login.check());
	    	ReportGenerator.logTestResult("Login", LogStatus.PASS, "Success");
	    }catch(AssertionError e) {
	    	ReportGenerator.logTestResult("Login", LogStatus.FAIL, e.getMessage());
	    	Screenshot.takeScreenshot(driver, "validRegistration");
	    }
	}

}
