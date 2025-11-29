package learnselenium;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadPg {
	
ChromeDriver driver;
    
    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();

    }
    
    @Test
    public void roboPg() throws InterruptedException, AWTException {
    	driver.get("https://www.ilovepdf.com/word_to_pdf");
    	driver.manage().window().maximize();
    	driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span")).click();
    	Thread.sleep(2000);
    	fileUpload("F:\\LUMINAR TASKS\\Basic Programs.docx");
    	System.out.println("File uploaded successfully!");
    	driver.findElement(By.xpath("//*[@id=\"processTask\"]")).click();
    	System.out.println("File conversion started...");
    	Thread.sleep(3000);
        System.out.println("File converted successfully!");
    }

	private void fileUpload(String filepath) throws AWTException {
	
		StringSelection str=new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		Robot robot=new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.delay(2000);
		
	}

}
