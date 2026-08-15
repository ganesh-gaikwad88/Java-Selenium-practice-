package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClearMethod {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		 WebElement RegisterLink = driver.findElement(By.linkText("Log in"));
		 RegisterLink.click();
		 Thread.sleep(1000);
		 WebElement emailtb = driver.findElement(By.id("Email"));
		 emailtb.sendKeys("qsp123@gmail.com",Keys.CONTROL+"a");
		 Thread.sleep(500);
		 emailtb.sendKeys(Keys.CONTROL+"c");
		 Thread.sleep(500);
		 emailtb.sendKeys(Keys.TAB,Keys.CONTROL+"v");
		 Thread.sleep(500);
		 emailtb.clear();
		 Thread.sleep(5000);
		
		driver.quit();
		}
	}


