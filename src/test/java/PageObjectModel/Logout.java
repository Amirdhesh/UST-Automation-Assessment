package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Logout {
	WebDriver driver;
	public Logout(WebDriver driver){
		this.driver = driver;
	}
	public void logout() {
		driver.findElement(By.linkText("Log out")).click();
	}
	public boolean checkURL() {
		String url = driver.getCurrentUrl();
		return url.contains("/login");
	}
}
