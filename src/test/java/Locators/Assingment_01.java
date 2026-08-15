package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assingment_01 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.get("https://testautomationpractice.blogspot.com/");
		 
		 Thread.sleep(2000);
		 
		 driver.findElement(By.cssSelector("[name=\'start\']")).click();
		 Thread.sleep(2000);
		 
		 driver.findElement(By.cssSelector("#Wikipedia1_wikipedia-search-input")).sendKeys("english");
		 Thread.sleep(2000);
		 
		 driver.findElement(By.cssSelector(".wikipedia-search-button")).click();
		 Thread.sleep(2000);
		 
		 driver.findElement(By.cssSelector("[class='stop']")).click();
	}

	

}
