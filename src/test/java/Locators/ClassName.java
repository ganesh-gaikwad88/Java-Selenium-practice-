package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.youtube.com/");
		 Thread.sleep(2000);
		 
		driver.findElement(By.name("search_query")).sendKeys("");
		
		driver.findElement(By.className("ytSearchboxComponentSearchButton")).click();
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("Paresh Pahuja")).click();
	
		 
		 
		 
		
	}

}
