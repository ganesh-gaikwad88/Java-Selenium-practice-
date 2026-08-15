package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPageSource {
	public static void main(String[] args) {
		//TODO Auto-generated methods stubs
		
		//getPagesource ()
		//it is to capture the page sourceof current webpage 
		//return type is string 
		//it is also used for validation purpose but least recomended
		
		WebDriver driver = new ChromeDriver();
		 driver.get("https:/www.flipkart.com/");
		 
		 
		 String PageSource= driver.getPageSource();
		 System.out.println("url of the web page ==>"+PageSource);
		
	}

}
