package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RediffButtonAssertion {
    
    ChromeDriver driver;
    
    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        driver.manage().window().maximize();
    }
    
    @Test
    public void verifyCheckAvailabilityButtonText() {
        WebElement checkButton = driver.findElement(By.xpath("//input[@value='Check availability']"));
        
        // Step 2: Get the text/value of the button
        String actualText = checkButton.getAttribute("value");
        
        String expectedText = "Check availability";
        
        // Step 4: Assertion
        Assert.assertEquals(actualText, expectedText, "Button text does not match!");
        
        System.out.println("Verified: Button text is '" + actualText + "'");
    }
}
