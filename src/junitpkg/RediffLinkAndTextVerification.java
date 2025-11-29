package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffLinkAndTextVerification {
	ChromeDriver driver;
	@Before
	public void setUp() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    }
	
	@Test
	public void verifyLinksAndText() {
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links:" +links.size());
		
		if(links.size()==30) {
			System.out.println("Total number of links is 30");
		}else {
			System.out.println("Total number of links is not 30");
		}
		
		String pageSource=driver.getPageSource();
		if(pageSource.contains("Create a Rediffmail account")) {
			System.out.println("The text is present");
		}else {
			System.out.println("The text is not present");
		}
		
	}
}
