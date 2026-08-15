package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Assignment_5 {
	public static void main(String[] args) throws InterruptedException {
		//saucedemo.com webpage
		
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.saucedemo.com");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	
    WebElement username=driver.findElement(By.id("user-name"));
	username.sendKeys("standard_user");
	WebElement pass= driver.findElement(By.id("password"));
	pass.sendKeys("secret_sauce");
	driver.findElement(By.id("login-button")).click();
}

}
