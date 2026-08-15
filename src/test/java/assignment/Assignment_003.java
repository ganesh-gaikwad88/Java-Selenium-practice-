package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_003 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://omayo.blogspot.com/");
		
		WebElement CheckButton = driver.findElement(By.xpath("//button[text()='Check this']"));
		WebElement CheckBox = driver.findElement(By.id("dte"));
		
	//	Actions act = new Actions(driver);
		
	//	act.scrollToElement(CheckButton).perform();
		
	//	act.click(CheckButton).perform();
		
	//	act.click(CheckBox).perform();
		
		
		
		//driver.quit();
		
		
	}

}
