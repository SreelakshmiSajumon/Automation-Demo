package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Alert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionsGuruContextNDoubleclickPg {
    ChromeDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        driver.manage().window().maximize();
    }

    @Test
    public void rightClickAndHandleAlert() {
       
        WebElement rightClickBtn = driver.findElement(By.xpath("//*[@id='authentication']/span"));
        
        Actions act = new Actions(driver);
        act.contextClick(rightClickBtn).perform();
        
        WebElement editOption = driver.findElement(By.xpath("//*[@id='authentication']/ul/li[1]"));
        editOption.click();
        
        Alert alert = driver.switchTo().alert();
        alert.accept();
        
        WebElement doubleClickBtn = driver.findElement(By.xpath("/html/body/button"));
        act.doubleClick(doubleClickBtn).perform();
        
        Alert alert2 = driver.switchTo().alert();
        System.out.println("Alert text: " + alert2.getText());
        alert.accept();
    }
}
