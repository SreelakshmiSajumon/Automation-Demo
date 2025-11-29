package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class PageSource {

//	public static String baseUrl="https://www.google.com/";
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
//		driver.get(baseUrl);
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		String pageSrc=driver.getPageSource();
//		System.out.println("PageSrc");
//		String c="Gmail";
		
		if(pageSrc.contains("Gmail")) {
			System.out.println("Text Present");
		}else {
			System.out.println("Text Missing");
		}

	}

}
