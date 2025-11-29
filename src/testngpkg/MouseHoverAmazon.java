package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseHoverAmazon {
    ChromeDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/s?k=mobiles&rh=n%3A1389402031&ref=nb_sb_noss");
        driver.manage().window().maximize();
    }
    
    //Mouse Hovering
    @Test
    public void moveToElement() {
       WebElement signIn=driver.findElement(By.xpath("//*[@id='nav-link-accountList']/a/div/span"));
       Actions act=new Actions(driver);
       act.moveToElement(signIn).perform();
       
       WebElement yourAccount=driver.findElement(By.xpath("//*[@id='nav-al-your-account']/ul/li[1]/a/span"));
       yourAccount.click();
        
    }
}
