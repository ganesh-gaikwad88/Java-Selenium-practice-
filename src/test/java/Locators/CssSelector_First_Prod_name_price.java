package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector_First_Prod_name_price {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("mobiles");
		Thread.sleep(1000);
		 driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
		 Thread.sleep(1000);
		String productName=driver.findElement(By.cssSelector("h2.a-size-medium")).getText();
		Thread.sleep(1000);
		String productprice=driver.findElement(By.cssSelector(".a-price-whole")).getText();
		System.out.println("product name"+productName);
		System.out.println("product name"+productprice);
		
		
		 Thread.sleep(3000);
		 driver.close();
		 
		
	}

}
//https://www.amazon.in/s?k=mobiles&crid=3S2XE7ZJI0NJY&sprefix=mobiles%2Caps%2C1522&ref=nb_sb_noss_2