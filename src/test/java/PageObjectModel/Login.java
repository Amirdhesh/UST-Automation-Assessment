package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Login {
	WebDriver driver;
	WebElement email, password;
	public Login(WebDriver driver){
		this.driver = driver;
	}
	public void navigateToLoginPage() {
		this.driver.findElement(By.linkText("Log in")).click();
	}
	public void fillDetails(String email, String password) throws InterruptedException {
		this.email = driver.findElement(By.id("Email"));
		this.email.sendKeys(email);
		this.password = driver.findElement(By.id("Password"));
		this.password.sendKeys(password);
		Thread.sleep(2000);
	}
	public void clickLogin() {
		driver.findElement(By.xpath("//input[@value='Log in']")).click();;
	}
	public boolean check() {
		return driver.findElement(By.className("topic-html-content-header")).isDisplayed();
	}
}
