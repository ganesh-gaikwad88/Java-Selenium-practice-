package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialLinkText {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/s?k=iphone&crid=1M2VAU0WWSY1K&sprefix=iphone%2Caps%2C536&ref=nb_sb_noss_2");
		Thread.sleep(2000);
		driver.findElement(By.linkText(null));
		driver.findElement(By.partialLinkText("iPhone Air 256 GB")).click();
	}

}
