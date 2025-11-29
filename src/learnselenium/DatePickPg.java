package learnselenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePickPg {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void datePick() {
		WebElement calender=driver.findElement(By.xpath("//*[@id=\"datepicker1\"]"));
		calender.click();
		datePickMethod("December 2025", "25");
		
	}

	private void datePickMethod(String expMonth, String expDate) {
		String month=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]")).getText();
		while(true) {
		if(month.equals(expMonth)) {
			break;
		}else {
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
		}
		}
		
		List<WebElement> dates=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for(WebElement d:dates) {
			String dateText=d.getText();
			if(dateText.equals(expDate)) {
				d.click();
				break;
			}
		}
		
		
	}
	

}
