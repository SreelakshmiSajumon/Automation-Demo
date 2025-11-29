package learnselenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScreenshotPg {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///F:/SOFTWARE%20TESTING/alert.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screenShot() throws IOException {
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("F:\\SOFTWARE TESTING\\screenshotPg.png"));
		
		WebElement btn=driver.findElement(By.xpath(""));
		File btnimage=btn.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(btnimage, new File("./screenshot/ss.png"));
	                                 
	}
}
