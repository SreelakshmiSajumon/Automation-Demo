package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPrptyLoginValidation {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.getCurrentUrl();
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void loginKp() throws Exception {
		
		String beforeLoginURL=driver.getCurrentUrl();
		
		WebElement userName=driver.findElement(By.id("ulogin"));
		userName.sendKeys("sreelakshmisajumon29@gmail.com");
		WebElement password=driver.findElement(By.id("upass"));
		password.sendKeys("sree@123");
		WebElement login=driver.findElement(By.id("sub_logbtn"));
		login.click();
		
		Thread.sleep(3000);
		
		String afterLoginURL=driver.getCurrentUrl();
		
		if(!beforeLoginURL.equals(afterLoginURL)) {
			System.out.println("Login Successful");
		}else {
			System.out.println("Login Failed");
		}
		
		
		
		WebElement dropdown = driver.findElement(By.xpath("/html/body/header/div[1]/div/div/a"));
        dropdown.click();
        Thread.sleep(2000);

        WebElement ernakulam = driver.findElement(By.xpath("/html/body/header/div[1]/div/div/ul/li[8]/a"));
        ernakulam.click();
        System.out.println("Ernakulam selected successfully");
        
        String title=driver.getTitle();
        System.out.println("Title--> " +title);
        
        WebElement logo=driver.findElement(By.xpath("/html/body/header/div[2]/div/a/img"));
        if (logo.isDisplayed()) {
            System.out.println("Logo is present on the page.");
        } else {
            System.out.println("Logo is not present on the page.");
        }
        


       
		
	}
	
//	@After
//	public void tearDown(){
//		driver.close();
//	}

}
