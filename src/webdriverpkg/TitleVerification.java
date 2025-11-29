package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		String expTitle="GOOGLE";
		String actualTitle=driver.getTitle();   //TO GET TITLE OF ANY WEBPAGE-GOOGLE
		System.out.println(actualTitle);
		
		if(expTitle.equalsIgnoreCase(actualTitle)) {
			System.out.println("PASS");
		}else {
			System.out.println("FAIL");
		}
		}

}
