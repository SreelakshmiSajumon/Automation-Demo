package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	
   ChromeDriver driver;
   @Before
   public void setUp() {
	   driver=new ChromeDriver();
	   driver.get("https://www.facebook.com/");
   }
   
   @Test
   public void linkCount() {
	   List<WebElement> li = driver.findElements(By.tagName("a"));
	   int linkCount=li.size();
	   System.out.println("Total no. of links present=" +linkCount);
   
   
   for(WebElement ele:li) {
	   String link=ele.getAttribute("href");
	   String linkText=ele.getText();
			   System.out.println(linkText+"-------->"+link);
   }
   }

}
