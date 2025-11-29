package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class AssertionEbay {

    ChromeDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void titleVerification() {
        String expTitle = "Electronics, Cars, Fashion, Collectibles & More | eBay"; 
        String actTitle = driver.getTitle();

        Assert.assertEquals(expTitle, actTitle);
        System.out.println("Title verified successfully: " + actTitle);
    }

    @Test
    public void logoVerification() {
        boolean logo = driver.findElement(By.xpath("//*[@id='gh-logo']")).isDisplayed();
        Assert.assertTrue(logo);
        System.out.println("Logo is displayed successfully.");
    }

    @AfterTest
    public void close() {
        driver.close();
    }
}
