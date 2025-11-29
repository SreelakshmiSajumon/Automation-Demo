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

public class LinksResponseCode {

    WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }
    String link = "https://www.facebook.com/";
    @Test
    public void verifyAllLinks() throws Exception {
        // Step 1: Find all the links
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());

        // Step 2: Loop through each link and get response code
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
            System.out.println(url + " ---------> is a successful link");
        } else if (code == 404) {
            System.out.println(url + " ---------> is a Broken link");
        } else {
            System.out.println(url + " ---------> Other links" );
        }
		
	}
}


//OR
//package junitpkg;
//
//import java.net.HttpURLConnection;
//import java.net.URI;
//import java.util.List;
//
//import org.junit.Before;
//import org.junit.Test;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class AllLinksResponseCode {
//
//    WebDriver driver;
//
//    @Before
//    public void setUp() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.facebook.com/");
//    }
//    String link = "https://www.facebook.com/";
//    @Test
//    public void verifyAllLinks() throws Exception {
//        // Step 1: Find all the links
//        List<WebElement> links = driver.findElements(By.tagName("a"));
//        System.out.println("Total links found: " + links.size());
//
//        // Step 2: Loop through each link and get response code
//        for (WebElement linkElement : links) {
//            String url = linkElement.getAttribute("href");
//
//            // Open connection
//            URI ob = new URI(link);
//            HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();
//
//            int code = con.getResponseCode();
//            System.out.println(url + " --> Response Code: " + code);
//
//            if (code == 200) {
//                System.out.println("Valid link");
//            } else if (code == 404) {
//                System.out.println("Broken link");
//            } else {
//                System.out.println("Other response: " + code);
//            }
//
//     
//        }
//
//    }
//}


