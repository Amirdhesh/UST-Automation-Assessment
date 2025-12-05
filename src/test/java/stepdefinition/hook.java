package stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hook {
	public static WebDriver driver;
	@Before
	public void before() {
		driver = new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com/");
	}
	@After
	public void after() {
		driver.quit();
	}
}
