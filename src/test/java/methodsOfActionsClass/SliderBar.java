package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderBar {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		
		//WebElement slideButton = driver.findElement(By.xpath("//div[@id='slider-range']/child::span[contains(@class,'ui-slider-handle')]"));
		
		WebElement srcSlide = driver.findElement(By.xpath("//span[@style='left: 0%;']"));
		
		// create an object of actions class
		Actions act = new Actions(driver);
		act.dragAndDropBy(srcSlide, 50, 0).perform();
		
		//act.doubleClick(slideButton).moveToElement(slideButton, 0, 0)
		
	}

}
