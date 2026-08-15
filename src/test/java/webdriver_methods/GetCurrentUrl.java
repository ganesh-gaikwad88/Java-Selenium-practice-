package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl {
	public static void main(String[] args) {
		//TODO Auto generated method stub 
				//getTitle()
				//it is used to capture the title of the application 
				//the return type is String 
			//it is used for validation purpose 
				
		WebDriver driver = new ChromeDriver();
		 driver.get("https:/www.flipkart.com/");
		 
		 String currentUrl= driver.getCurrentUrl();
		 System.out.println("url of the web page ==>"+currentUrl);
		 }

}
