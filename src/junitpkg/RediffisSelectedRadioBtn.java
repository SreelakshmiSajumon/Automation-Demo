package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffisSelectedRadioBtn {
	
	ChromeDriver driver;
	@Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    }

    @Test
    public void selected() {


        // Locate the Male radio button using XPath
        boolean b = driver.findElement(By.xpath("//*[@name='register_mail']/div/div[9]/div/label[1]/input")).isSelected();

        
        if (b) {
            System.out.println("Gender selected");
        }else {
        	System.out.println("Gender Not selected");
        }

    }
}
