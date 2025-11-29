package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownHandle {
	
	ChromeDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    }
    
    @Test
    public void dropDown() {
    	WebElement day=driver.findElement(By.xpath("//*[contains(@name, 'DOB_Day')]"));
    	Select daydtls=new Select(day);
    	daydtls.selectByValue("12");
    	
    	
    	WebElement month=driver.findElement(By.xpath("//*[contains(@name, 'DOB_Month')]"));
    	Select monthdtls=new Select(month);
    	monthdtls.selectByVisibleText("JUL");
    	
    	
    	WebElement year=driver.findElement(By.xpath("//*[contains(@name, 'DOB_Year')]"));
    	Select yeardtls=new Select(year);
    	yeardtls.selectByVisibleText("2012");
    }

}
