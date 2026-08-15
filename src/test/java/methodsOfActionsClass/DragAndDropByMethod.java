package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropByMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop?sublist=0");
		Thread.sleep(2000);
		// to find the element which needs to be double cliked 
		WebElement dragMe = driver.findElement(By.xpath("//div[text()='Drag Me']"));
		
		// create an object of actions class
		Actions act = new Actions(driver);
		
		act.dragAndDropBy(dragMe, 250, 100).perform();
		
	    act.pause(1000).dragAndDropBy(dragMe, -400, -200).perform();
	    
	}
}
