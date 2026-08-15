package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		 WebElement RegisterLink = driver.findElement(By.linkText("Register"));
		 RegisterLink.click();
		 Thread.sleep(1000);
		 driver.findElement(By.id("gender-male")).click();
		 Thread.sleep(1000);
		 driver.findElement(By.id("FirstName")).click();
		 Thread.sleep(1000);
		 driver.findElement(By.id("register-button")).click();
		 
	}

}
