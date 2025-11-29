package learnselenium;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPg {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///F:/SOFTWARE%20TESTING/alert.html");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void alertHandling() throws Exception {
		WebElement displayButton=driver.findElement(By.xpath("html/body/input[1]"));
		displayButton.click();
		//Thread.sleep(3000);
		Alert a=driver.switchTo().alert();
		String alertText=a.getText();
		System.out.println(alertText);
;		a.accept(); //accept(), dismiss()
		WebElement firstName=driver.findElement(By.xpath("/html/body/input[2]"));
		firstName.sendKeys("Sree");
		WebElement lastName=driver.findElement(By.xpath("/html/body/input[3]"));
		lastName.sendKeys("Saju");
	}
	

}
