package utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class Screenshot {
	public static void takeScreenshot(WebDriver driver, String testname) throws IOException {
		File scrFile;
		scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Files.copy(scrFile,new File("C:\\Users\\Administrator\\Desktop\\ASSESSMENT\\DemoWebShop\\screenshots\\"+testname+".jpeg"));
	}
}