package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathContainsRediff {
	
ChromeDriver driver;

		@Before
		public void setUp() {
			driver=new ChromeDriver();
			driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
			driver.manage().window().maximize();
		}
		
		@Test
		public void loginRediff() {
			driver.findElement(By.xpath("//input[contains(@name,'name')]")).sendKeys("abcdf");
			driver.findElement(By.xpath("//*[contains(@name,'login')]")).sendKeys("abc");  //use star if we dont know the tag name..it will include all if we put *
			
		}
	

}
