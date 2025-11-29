package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinksResponseCode {

    WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void verifyAllLinks() throws Exception {

        // Step 1: Find all links
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());

        // Step 2: Loop through each link
        for (WebElement linkElement : links) {

            String url = linkElement.getAttribute("href");
            verifyRC(url);
        }
    }

    private void verifyRC(String url) throws Exception {

        // Open connection
        URI ob = new URI(url);
        HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();

        int code = con.getResponseCode();

        if (code == 200) {
            System.out.println(url + " ---------> SUCCESSFUL LINK");
        } else if (code == 404) {
            System.out.println(url + " ---------> BROKEN LINK");
        } else {
            System.out.println(url + " ---------> OTHER RESPONSE: " + code);
        }
    }
}
