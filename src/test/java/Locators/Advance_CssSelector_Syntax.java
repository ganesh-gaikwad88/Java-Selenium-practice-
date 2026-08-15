package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Advance_CssSelector_Syntax {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("input[class*='yt-searchbox-input']")).sendKeys("krishna song");
		Thread.sleep(2000);
		 
		driver.findElement(By.cssSelector("button[class*='SearchButtonDark']")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("yt-formatted-string[aria-label*='SHRI KRISHNA GOVIND HARE MURARI']")).click();
		Thread.sleep(9000);
		try {
		driver.findElement(By.cssSelector("button[class^='ytp-skip-ad-button']")).click();
		}catch(Exception e) {
			
		}
		Thread.sleep(10000);
		driver.quit();
		
		

	}

}
//yt-formatted-string[class$='ytd-video-renderer']
//button[class^='ytp-skip-ad-button']