package testngpkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonScreenshot {

    ChromeDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
    }

    @Test
    public void takeScreenshot() throws IOException {
        
       
        // Full Page Screenshot
        
        File page = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(page, new File("./screenshot/amazonFullPage.png"));
        System.out.println("Full page screenshot saved.");

        
        // Element Screenshot (Amazon Logo)
        
        WebElement logo = driver.findElement(By.id("nav-logo-sprites"));

        File logoImg = logo.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(logoImg, new File("./screenshot/amazonLogo.png"));
        System.out.println("Logo screenshot saved.");
    }
}
