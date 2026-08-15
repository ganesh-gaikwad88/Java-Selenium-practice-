package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick_Methods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		// to find the element which needs to be double cliked 
		WebElement button = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		// create an object of actions class
		Actions act = new Actions(driver);
		//to perform double click operation 
	   // act.doubleClick(button).build().perform();
		act.moveToElement(button).doubleClick().perform();
		//note: text from input box 1 gets copied into input box 2
		
	}

}
