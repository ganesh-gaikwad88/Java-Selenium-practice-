package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Assignment_zommato {
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver  ();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/pune/delivery");
		
		Thread.sleep(2000);
		
		List<WebElement> links =driver.findElements(By.tagName("a"));
		System.out.println("no. of links in zomato home page --->"+links.size());
		
		 for(WebElement webelement :links ) {
			if( webelement.getText().contains("Pizza")); {
	       webelement.click();
	      break;
          }
			
					}
		 
		 Thread.sleep(2000);
		 links= driver.findElements(By.tagName("a"));
		 
		 for(WebElement webelement :links ) {
			 String text = webelement.getText();
			 if(text.trim().isEmpty()){
				 continue;
				 
			 }
			 System.out.println(webelement.getText());
			 
		 }
		 
		 for(WebElement webelement : links) {
			 
			 if (webelement.getText().contains("Domino's Pizza")) {
				 webelement.click();
				 break;
				 
			 }         
		 }
	}
}
