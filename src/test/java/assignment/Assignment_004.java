package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment_004 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// to declare implicit wait 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));// to declare explicit wait 
		
		driver.get("https://the-internet.herokuapp.com/");
		
		driver.findElement(By.linkText("Dynamic Controls")).click();
		
		driver.findElement(By.xpath("//button[text()='Enable']")).click();
		
		WebElement enabledMsg = driver.findElement(By.id("message"));
		
		WebElement textBox = driver.findElement(By.xpath("//input[@type='text']"));
		
		wait.until(ExpectedConditions.visibilityOf(enabledMsg));
		
		textBox.sendKeys("qwqewrtyuwqut",Keys.ENTER);
		
		
	}

}
