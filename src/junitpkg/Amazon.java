package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

ChromeDriver driver;

@Before
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");
    driver.manage().window().maximize();
    
}

@Test
public void LoginAmazon() {
	//driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles");
	driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("mobiles");
	driver.findElement(By.id("nav-search-submit-button")).click();
	driver.findElement(By.name("submit.addToCart")).click();
	driver.findElement(By.id("nav-cart-count")).click();
}

}
