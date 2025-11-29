package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Ebay {

    WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();
        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void ebayTest() throws Exception {

        //   ASSERTION - TITLE
        String expectedTitle = "Electronics, Cars, Fashion, Collectibles & More | eBay";
        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, expectedTitle, "Page title does NOT match!");
        System.out.println("Title verified successfully");

        //    ASSERTION - LOGO
        boolean logoDisplayed = driver.findElement(By.id("gh-logo")).isDisplayed();
        Assert.assertTrue(logoDisplayed, "Logo is NOT displayed!");
        System.out.println("Logo displayed successfully");

        //    EXPLICIT WAIT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement electronics = driver.findElement(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/a"));
        
        Actions act = new Actions(driver);
        act.moveToElement(electronics).perform();
        System.out.println("Hovered over Electronics");

        WebElement submenu = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a")
            )
        );

        submenu.click();
        System.out.println("Submenu clicked using Explicit Wait");
    }

    @AfterTest
    public void closeBrowser() {
        driver.close();
    }
}