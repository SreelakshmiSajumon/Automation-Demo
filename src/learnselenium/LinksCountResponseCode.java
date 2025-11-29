package learnselenium;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksCountResponseCode {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void fbLogin() throws Exception {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		int linkCount=links.size();
		System.out.println("Total number of links" +linkCount);
		
		for(WebElement li:links) {
			String url=li.getAttribute("href");
			verifyRC(url);
		}
	}

	private void verifyRC(String url) throws Exception {
		URI ob=new URI(url);
		HttpURLConnection con=(HttpURLConnection) ob.toURL().openConnection();
		int responseCode=con.getResponseCode();
		if(responseCode==200) {
			System.out.println(url+"----->is successful link");
		}else if(responseCode==404) {
			System.out.println(url+"----->is broken link");
		}else {
			System.out.println("other links");
		}
		
	}

}
