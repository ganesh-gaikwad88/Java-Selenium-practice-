package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElementMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		
		WebElement menNavBar = driver.findElement(By.xpath("//div[@class='desktop-navLink']/child::a[text()='Men']"));
		
		Actions act = new Actions(driver);
		
		act.moveToElement(menNavBar).perform();
	}

}
