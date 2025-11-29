package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemoPg {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void titleVerification(){
		String expTitle="Google";
		String actTitle=driver.getTitle();
		
		if(expTitle.equalsIgnoreCase(actTitle)) {
			System.out.println("Passed");
		}else {
			System.out.println("Failed");
		}
	}
	
	@After
	public void tearDown(){
		driver.close();
	}
	

}
