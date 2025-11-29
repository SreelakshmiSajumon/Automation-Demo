package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Rediff {

    ChromeDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.rediff.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void register() {

        // Navigation to Registration Page
        WebElement reg = driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]"));
        reg.click();

        // Full name
        WebElement fullName = driver.findElement(By.xpath("//html/body/div[2]/div[2]/form/div/div[2]/input"));
        fullName.sendKeys("Sreelakshmi");

        // Choose ID
        WebElement chooseId = driver.findElement(By.xpath("//input[contains(@name,'login')]"));
        chooseId.sendKeys("Sree64r76");

        // Password
        WebElement pwd = driver.findElement(By.id("newpasswd"));
        pwd.sendKeys("gfhDFTG4656@#");

        // Retype password
        WebElement retypePwd = driver.findElement(By.id("newpasswd1"));
        retypePwd.sendKeys("gfhDFTG4656@#");

        // Handling dropdown - Day
        WebElement day = driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
        Select daySelect = new Select(day);
        daySelect.selectByValue("12");

        // Handling dropdown - Month
        WebElement month = driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
        Select monthSelect = new Select(month);
        monthSelect.selectByVisibleText("JUL");

        // Handling dropdown - Year
        WebElement year = driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
        Select yearSelect = new Select(year);
        yearSelect.selectByVisibleText("2000");

        // Handling Radio button - Female
        WebElement genderFemale = driver.findElement(By.xpath("//input[@value='f']"));
        genderFemale.click();

        // Handling dropdown - Country
        WebElement country = driver.findElement(By.xpath("//*[@id=\"country\"]"));
        Select countrySelect = new Select(country);
        countrySelect.selectByValue("99"); 

        // Handling dropdown - City
        WebElement city = driver.findElement(By.xpath("//*[@id=\"div_city\"]/div/select"));
        Select citySelect = new Select(city);
        citySelect.selectByVisibleText("Cochin");

        // Recovery Email
        WebElement recoveryEmail = driver.findElement(By.xpath("//*[@id=\"div_altemail\"]/div/div/input"));
        recoveryEmail.sendKeys("sreelakshmisajumon99@gmail.com");

        // Mobile Number
        WebElement mobileNo = driver.findElement(By.id("mobno"));
        mobileNo.sendKeys("7675476987");

        // Logo Verification
        WebElement logo = driver.findElement(By.xpath("//img[@title='Rediffmail']"));
        if (logo.isDisplayed()) {
            System.out.println("Logo is present on the page.");
        } else {
            System.out.println("Logo is not present on the page.");
        }

        // Find all links and count
        List<WebElement> li = driver.findElements(By.tagName("a"));
        int linkCount = li.size();
        System.out.println("Total no. of links present = " + linkCount);

        // Print link text and href
        for (WebElement ele : li) {
            String link = ele.getAttribute("href");
            String linkText = ele.getText();
            System.out.println(linkText + " --------> " + link);
        }
    }
}
