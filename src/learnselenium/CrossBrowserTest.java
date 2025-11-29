package learnselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTest {
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeTest
	public void setUp(String browser) {
	if(browser.equalsIgnoreCase("chrome")){
		driver=new ChromeDriver();
		
	}else if(browser.equalsIgnoreCase("edge")) {
		driver=new EdgeDriver();
	}else {
		driver=new FirefoxDriver();
	}
	}
	
	@Test
	public void googleTest() {
		driver.findElement(By.name("a")).sendKeys("books", Keys.ENTER);
	}

}
