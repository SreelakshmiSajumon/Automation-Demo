package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EbayWaitsPg {
    WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void ebayActions() throws Exception {
    	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30)); //Explicit Wait
    	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));        //implicit wait-Dynamic and global
        WebElement electronics = driver.findElement(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/a"));
        
        Actions act = new Actions(driver);
        act.moveToElement(electronics).perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click(); //Explicit wait
        //Thread.sleep(2000);

        // Click on the first submenu under Electronics (example: "Smartphones & accessories")
//        WebElement submenu = driver.findElement(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"));
//        submenu.click();
    }
}
