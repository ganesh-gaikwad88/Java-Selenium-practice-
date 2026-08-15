package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_XpathByText {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://paytm.com/");
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[.='Mobile Recharge']")).click();
		Thread.sleep(5000);
		driver.quit();
	}
	}
	


