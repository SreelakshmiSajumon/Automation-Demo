package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GuruDragNDrop {

    WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        driver.manage().window().maximize();
    }

    @Test
    public void dragAndDrop() {
        // Source elements
        WebElement bank = driver.findElement(By.xpath("//*[@id='credit2']/a"));
        WebElement bankAmt = driver.findElement(By.xpath("//*[@id='fourth']/a"));
        WebElement sales = driver.findElement(By.xpath("//*[@id='credit1']/a"));
        WebElement salesAmt = driver.findElement(By.xpath("//*[@id='fourth']/a"));

        // Destination elements
        WebElement bankDest = driver.findElement(By.xpath("//*[@id='bank']/li"));
        WebElement bankAmtDest = driver.findElement(By.xpath("//*[@id='amt7']/li"));
        WebElement salesDest = driver.findElement(By.xpath("//*[@id='loan']/li"));
        WebElement salesAmtDest = driver.findElement(By.xpath("//*[@id='amt8']/li"));

       
        Actions act = new Actions(driver);
        act.dragAndDrop(bank, bankDest).perform();
        act.dragAndDrop(bankAmt, bankAmtDest).perform();
        act.dragAndDrop(sales, salesDest).perform();
        act.dragAndDrop(salesAmt, salesAmtDest).perform();

        
        WebElement button = driver.findElement(By.xpath("//*[@id='equal']/a"));
        System.out.println(button.getText());
    }
}
