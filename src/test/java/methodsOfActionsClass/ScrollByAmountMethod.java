package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByAmountMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		
		//WebElement slideButton = driver.findElement(By.xpath("//div[@id='slider-range']/child::span[contains(@class,'ui-slider-handle')]"));
		
		WebElement CopyTextButton = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		
		// create an object of actions class
		Actions act = new Actions(driver);
		
		act.pause(1000).scrollByAmount(0, 1000).perform();
        
		act.pause(1000).scrollByAmount(0, 1000).perform();

		act.pause(1000).scrollByAmount(0, -800).perform();

	}

}
