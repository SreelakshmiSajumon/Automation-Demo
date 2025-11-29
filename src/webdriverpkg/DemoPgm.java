package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class DemoPgm {

	public static void main(String[] args) {
		// ChromeDriver
		//EdgeDriver
		
		ChromeDriver driver=new ChromeDriver(); //to open browser
		driver.get("https://www.google.com/"); //to launch/load web application or url
		driver.manage().window().maximize();
		driver.close();  //to close current window
//		driver.quit();   //to close entire browser

	}

}
