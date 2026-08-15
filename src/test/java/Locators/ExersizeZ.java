package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ExersizeZ {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.zomato.com/pune");
		Thread.sleep(2000);
		
		
		List<WebElement> links =driver.findElements(By.tagName("a"));
		System.out.println("print the no.of links on zomato homepage-->"+links.size());
		
		for(WebElement element : links ) {
			
		}
	}

}
