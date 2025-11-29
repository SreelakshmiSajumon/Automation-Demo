package testngpkg;


import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LinkVerifySantaMonica {

    WebDriver driver;
    int successCount = 0;
    int brokenCount = 0;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://santamonicaedu.in/");
    }

    String link = "https://santamonicaedu.in/";

    @Test
    public void verifyAllLinks() throws Exception {
       
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());

        
        for (WebElement linkElement : links) {
            String url = linkElement.getAttribute("href");
            verifyRC(link);
        }

       
        System.out.println("Successful Links: " + successCount);
        System.out.println("Broken Links: " + brokenCount);
        
    }

    private void verifyRC(String url) throws Exception {
        URI ob = new URI(link);
        HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();

        int code = con.getResponseCode();

        if (code == 200) {
            System.out.println(url + " ---------> is a successful link");
            successCount++;
        } else if (code == 404) {
            System.out.println(url + " ---------> is a Broken link");
            brokenCount++;
        } else {
            System.out.println(url + " ---------> Other links");
        }
    }
}
