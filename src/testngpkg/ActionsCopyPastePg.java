package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionsCopyPastePg {
	ChromeDriver driver;
	
	
    @BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
    
    @Test
    public void copyPaste() {
    	WebElement fullName=driver.findElement(By.xpath("//*[contains(@name,'name')]"));
    	fullName.sendKeys("Sree");
    	WebElement chooseId=driver.findElement(By.xpath("//*[contains(@name,'login')]"));
    	Actions act=new Actions(driver);
    	act.keyDown(fullName,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
    	act.keyDown(fullName,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
    	act.keyDown(chooseId,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
    	act.perform();
    	
    	
    	
    }

}
