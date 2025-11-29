package junitpkg;

//import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KpXpathRelative {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void loginKp() {
		driver.findElement(By.xpath("//input[@id='ulogin']")).sendKeys("abcd@gmail.com");  //relative path
		driver.findElement(By.xpath("//input[@id='upass']")).sendKeys("abc@1234");
		driver.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
	}
	
//	@After
//	public void tearDown(){
//		driver.close();
//	}

}
