package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoVerification {

    ChromeDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    }

    @Test
    public void verifyLogo() {
       
        WebElement logo = driver.findElement(By.xpath("//img[@title='Rediffmail']"));
        
        
        if (logo.isDisplayed()) {
            System.out.println("Logo is present on the page.");
        } else {
            System.out.println("Logo is not present on the page.");
        }
        
  
    }
}
