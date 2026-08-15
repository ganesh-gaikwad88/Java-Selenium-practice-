package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Assignment_1 {
	
	public static void main(String[] args) {
		
			WebDriver driver = new FirefoxDriver();
		 driver.get("https://www.idfcfirst.bank.in/");
		
		 String PageSource= driver.getPageSource();
		 System.out.println("url of the web page ==>"+PageSource);
		
		 driver = new FirefoxDriver();
		 driver.get("https:/www.orangehrm.com");
		 
		 String currentUrl= driver.getCurrentUrl();
		 System.out.println("url of the web page ==>"+currentUrl);
		 
		 driver = new EdgeDriver();
		 driver.get("https:/www.google.com");
		 
		 String title = driver.getTitle();
		 System.out.println("the title of page is -->"+title);
		 
		  driver = new ChromeDriver();
		 
		  currentUrl = driver.getCurrentUrl();
			 System.out.println(currentUrl);
		 		 
		 
		 }

}
