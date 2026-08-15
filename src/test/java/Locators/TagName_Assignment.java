package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName_Assignment {
	

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new  ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		List<WebElement> links =driver.findElements(By.tagName("a"));
		System.out.println("no. of links in demo shop home page --->"+links.size());
		 for(WebElement webelement :links ) {
			 String text = webelement.getText();
			 if (text.trim().isEmpty())
			 continue;
					 System.out.println(text);
					
				 }
		 for(WebElement webelement :links ) {
			 if(webelement.getText().contains("Log in"))
				 
			 {
				 webelement.click();
				 break;
			 }
		 }
		 }
	}
	

	
	


