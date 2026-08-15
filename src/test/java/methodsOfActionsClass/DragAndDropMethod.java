package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		// to find the element which needs to be double cliked 
		WebElement dragable = driver.findElement(By.id("draggable"));
		
		WebElement dropable = driver.findElement(By.id("droppable"));
		// create an object of actions class
		Actions act = new Actions(driver);
		
		act.dragAndDrop(dragable, dropable).perform();
		Thread.sleep(3000);
		
		driver.quit();
	}

}
