package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHoldAndReleaseMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		Thread.sleep(2000);
		
		WebElement ClickAndHoldButton = driver.findElement(By.id("circle"));
		
		Actions act = new Actions(driver);
		
		// act.moveToElement(ClickAndHoldButton).clickAndHold().pause(2000).release().perform();
		
		 act.clickAndHold(ClickAndHoldButton).pause(5000).release().perform();
		 
		 Thread.sleep(5000);
		 driver.quit();
		
	}

}
