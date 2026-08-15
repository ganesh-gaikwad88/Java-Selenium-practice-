package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_ByContainsFunction {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Log in')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[contains(@value,'Log in')]")).click();
		
		String error=driver.findElement(By.xpath("//span[contains(text(),'Login was unsuccessful')]")).getText();
		System.out.println(error);
		
		driver.quit();
	}

}
