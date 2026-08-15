package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		WebElement checkBox = driver.findElement(By.id("dte"));// to find the check box 
		boolean result = checkBox.isEnabled();
		System.out.println("is the checkbox is enabled ? :"+checkBox.isEnabled());
		if(!checkBox.isEnabled()) {
			//click on check this button and wait for 10 seconds to enabled the textbox button 
			driver.findElement(By.xpath("//button[text()='Check this']")).click();
			Thread.sleep(10000);
			checkBox.click();
		}
		
		System.out.println("is the checkbox is enabled ? :"+checkBox.isEnabled());
		Thread.sleep(1000);
		driver.quit();
	}

}
