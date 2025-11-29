package testngpkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GuruFileUpload {
	
ChromeDriver driver;
    
    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
    }
    
    @Test
    public void roboPg() throws InterruptedException, AWTException {
    	driver.get("https://demo.guru99.com/test/upload/");
    	driver.manage().window().maximize();
    	Thread.sleep(2000);
    	driver.findElement(By.xpath("/html/body/div[2]/div/div/div[1]/form/div[2]/div[1]/div/div/input")).click();
    	Thread.sleep(2000);
    	fileUpload("F:\\LUMINAR TASKS\\Basic Programs.docx");
    	driver.findElement(By.xpath("//*[@id=\"terms\"]")).click();
    	driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
    	
    }

	private void fileUpload(String filepath) throws AWTException {
		StringSelection str=new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		Robot robo=new Robot();
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		
		robo.delay(2000);
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
		robo.delay(2000);
		
	}
	

}
