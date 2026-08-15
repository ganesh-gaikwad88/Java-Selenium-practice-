package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		Thread.sleep(2000);
		
		WebElement mobileCharge = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		
		WebElement LapCharge = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		
		WebElement mobcover = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		
		WebElement lapCover = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		
		WebElement scrmob = driver.findElement(By.xpath("//div[text()='Mobile Accessories']/.."));
		
	    WebElement scrlap = driver.findElement(By.xpath("//div[text()='Laptop Accessories']/.."));
		
		Actions act = new Actions(driver);
		
		act.dragAndDrop(mobileCharge,scrmob).pause(1000).perform();
		
		act.dragAndDrop(mobcover, scrmob).pause(1000).perform();
		
		act.dragAndDrop(lapCover, scrlap).pause(1000).perform();
		
		act.dragAndDrop(LapCharge, scrlap).pause(1000).perform();
		
		
		 
		

		
	}

}
