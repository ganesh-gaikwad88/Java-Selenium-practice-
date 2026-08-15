package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ScrollFromOriginMethod {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		Thread.sleep(1000);
		
		WebElement OriginPoint = driver.findElement(By.xpath("//button[text()='Point Me']"));
		
		ScrollOrigin scrollOrigin = ScrollOrigin.fromElement(OriginPoint);
		
		Actions act = new Actions(driver);
		
		act.scrollFromOrigin(scrollOrigin, 0,1000).perform();
		Thread.sleep(4000);
		driver.quit();
		
	}

}
