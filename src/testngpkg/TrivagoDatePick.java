package testngpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TrivagoDatePick {
    WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.trivago.in/");
        driver.manage().window().maximize();
    }

    @Test
    public void datePickTest() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[1]/fieldset/button/span/span[2]/span[2]"));
        // Click Check-in date picker
        driver.findElement(By.xpath(
                "//*[@id='__next']/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/fieldset/button"))
                .click();

        // Select Check-in Date
        datePickMethod("November 2025", "20");

        // Click Check-out date (right side of check-in)
        driver.findElement(By.xpath(
                "//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/h3"))
                .click();

        // Select Check-out Date
        datePickMethod("November 2025", "22");
    }

    private void datePickMethod(String expmonth, String expdate) {

        while (true) {
            String month = driver.findElement(By.xpath(
                    "//*[@id='__next']/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/h3"))
                    .getText();

            if (month.equals(expmonth)) {
                break;
            } else {
                driver.findElement(By.xpath(
                        "//*[@id='__next']/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/button[2]/span"))
                        .click();
            }
        }

        List<WebElement> dates = driver.findElements(By.xpath(
                "//*[@id='__next']/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/div[2]/button"));

        for (WebElement d : dates) {
            if (d.getText().equals(expdate)) {
                d.click();
                break;
            }
        }
    }
}
