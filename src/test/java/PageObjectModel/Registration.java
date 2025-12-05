package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Registration {
	WebDriver driver;
	WebElement gender, fname, lname, email, password, conpassword;
	public Registration(WebDriver driver){
		this.driver = driver;
	}
	public void navigateToRegistrationPage() {
		this.driver.findElement(By.linkText("Register")).click();
	}
	public void fillDetails(String gender, String fname, String lname, String email, String password) {
		this.gender = (gender == "male")?driver.findElement(By.id("gender-male")):driver.findElement(By.id("gender-female"));
		this.gender.click();
		this.fname = driver.findElement(By.id("FirstName"));
		this.fname.sendKeys(fname);
		this.lname = driver.findElement(By.id("LastName"));
		this.lname.sendKeys(lname);
		this.email = driver.findElement(By.id("Email"));
		this.email.sendKeys(email);
		this.password = driver.findElement(By.id("Password"));
		this.password.sendKeys(password);
		this.conpassword = driver.findElement(By.id("ConfirmPassword"));
		conpassword.sendKeys(password);
	}
	public void clickRegister() {
		driver.findElement(By.id("register-button")).click();;
	}
	public boolean checkURL() {
		String url = driver.getCurrentUrl();
		return url.contains("registerresult/1");
	}
}
