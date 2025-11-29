package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class RishiherbalPg {

    ChromeDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://rishiherbalindia.linker.store/");
        driver.manage().window().maximize();
    }

    @Test
    @Parameters({"email", "password"})
    public void loginRishiHerbal(String uname, String pwd) throws Exception {
        WebElement userAccount = driver.findElement(By.xpath("/html/body/div[1]/header/div/div/div/div[1]/div[2]/div/ul/li[1]/a/span"));
        userAccount.click();
        Thread.sleep(2000);

        WebElement login = driver.findElement(By.xpath("/html/body/div[1]/header/div/div/div/div[1]/div[2]/div/ul/li[1]/ul/li[5]/a"));
        login.click();

        driver.findElement(By.xpath("//*[@id='cont-login-with-email']/form/div[1]/input")).sendKeys(uname);
        driver.findElement(By.xpath("//*[@id='cont-login-with-email']/form/div[2]/input")).sendKeys(pwd);

        driver.findElement(By.xpath("//button[text()='Log in']")).click();
        System.out.println("Login attempted with: " + uname);
    }
}
