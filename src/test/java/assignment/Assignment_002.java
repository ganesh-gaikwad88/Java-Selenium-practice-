package assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_002 {
	@SuppressWarnings({ "unlikely-arg-type", "unused" })
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		WebElement Facebook = driver.findElement(By.linkText("Facebook"));
		Facebook.click();
		Thread.sleep(1000);
	    WebElement Twitter = driver.findElement(By.linkText("Twitter"));
	    Twitter.click();
	    Thread.sleep(1000);
		WebElement YouTube = driver.findElement(By.linkText("YouTube"));
	    YouTube.click();
	    Thread.sleep(1000);
		WebElement Google = driver.findElement(By.linkText("Google+"));
		Google.click();
		Thread.sleep(1000);
		
		 Set<String> mainTab = (driver.getWindowHandles());
		for(String Tab:driver.getWindowHandles()) {
			driver.switchTo().window(Tab);
			if (driver.getTitle().equals(Google)) {
				
			}
		}
		 
	// System.out.println(mainTab);
	}

}
