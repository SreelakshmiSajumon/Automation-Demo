package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonWindowHandlers {

    ChromeDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
    }

    @Test
    public void AmazonWindowHandler() throws InterruptedException {

        // Store parent window
        String parentWindow = driver.getWindowHandle();
        System.out.println("Parent Window Title: " + driver.getTitle());
        
        // Search for mobiles
        WebElement searchBar = driver.findElement(By.id("twotabsearchtextbox"));
        searchBar.sendKeys("mobiles");
        driver.findElement(By.id("nav-search-submit-button")).click();
        Thread.sleep(2000);
        // Scroll
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,400)");

        Thread.sleep(2000);
        WebElement firstMobile = driver.findElement(By.xpath("(//a[@class='a-link-normal s-no-outline'])[1]"));

        js.executeScript("arguments[0].scrollIntoView(true);", firstMobile);
        js.executeScript("arguments[0].click();", firstMobile);

        Thread.sleep(3000);

        // Switch to child window
        Set<String> allWindows = driver.getWindowHandles();

        for (String handle : allWindows) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);

                //Add to cart
                JavascriptExecutor jss = (JavascriptExecutor) driver;
                jss.executeScript("window.scrollBy(0,400)");
                WebElement addToCart = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[40]/div[1]/span/span/span/input"));
                addToCart.click();
                System.out.println("Added to cart from child window.");

                driver.close();
            }
        }

        // Switch back to parent window
        driver.switchTo().window(parentWindow);
        System.out.println("Switched back to parent window.");

        Thread.sleep(2000);

        // Click on cart icon
        WebElement cartIcon = driver.findElement(By.id("nav-cart"));
        cartIcon.click();


     
    }
}
