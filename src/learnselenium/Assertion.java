package learnselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Assertion {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		}
	
	@Test
	public void assertion() {
		String expectedTitle="Electronics, Cars, Fashion, Collectibles & More | eBay";
		String actualTitle=driver.getTitle();
		Assert.assertEquals(actualTitle, expectedTitle);
		System.out.println("Title verified successfully"+ actualTitle);
		
		boolean logo=driver.findElement(By.xpath("//*[@id='gh-logo']")).isDisplayed();
		Assert.assertTrue(logo);
		System.out.println("Logo verified");
		
	}

}
