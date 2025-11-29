package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaProperty {

    ChromeDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver(); 
        driver.get("https://keralaproperty.in/member/login/"); 
        driver.manage().window().maximize(); 
    }

    @Test
    public void loginKp() throws Exception {

        
        String beforeLoginURL = driver.getCurrentUrl();

        // Username
        WebElement userName = driver.findElement(By.id("ulogin"));
        userName.sendKeys("sreelakshmisajumon29@gmail.com");

        // Password
        WebElement password = driver.findElement(By.id("upass"));
        password.sendKeys("sree@123");

        // Click on Login Button
        WebElement login = driver.findElement(By.id("sub_logbtn"));
        login.click();

        Thread.sleep(3000);

        String afterLoginURL = driver.getCurrentUrl();

        if (!beforeLoginURL.equals(afterLoginURL)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }

        // Dropdown Selection

        // Click the dropdown
        WebElement dropdown = driver.findElement(By.xpath("/html/body/header/div[1]/div/div/a"));
        dropdown.click();
        Thread.sleep(2000);

        // Select "Ernakulam" option
        WebElement ernakulam = driver.findElement(By.xpath("/html/body/header/div[1]/div/div/ul/li[8]/a"));
        ernakulam.click();
        System.out.println("Ernakulam selected successfully");

        // Print page title
        String title = driver.getTitle();
        System.out.println("Title--> " + title);

        // Logo Verification

        WebElement logo = driver.findElement(By.xpath("/html/body/header/div[2]/div/a/img"));

        if (logo.isDisplayed()) {
            System.out.println("Logo is present on the page.");
        } else {
            System.out.println("Logo is not present on the page.");
        }

        // Get All Links on the Page

        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());

        for (WebElement linkElement : links) {

            String url = linkElement.getAttribute("href"); 

            if (url == null || url.isEmpty()) {
                continue;
            }

            verifyResponseCode(url); 
        }

    }


    private void verifyResponseCode(String url) throws Exception {

        try {
            URI uri = new URI(url);

            HttpURLConnection con = (HttpURLConnection) uri.toURL().openConnection();

            int responseCode = con.getResponseCode();

            if (responseCode == 200) {
                System.out.println(url + " ----> Working Link (200 OK)");
            } else if (responseCode == 404) {
                System.out.println(url + " ----> Broken Link (404 Not Found)");
            } else {
                System.out.println(url + " ----> Other Response Code: " + responseCode);
            }
        } catch (Exception e) {
            System.out.println(url + " ----> Invalid / Malformed URL");
        }
    }

     @After
     public void tearDown(){
         driver.close();
     }
}
