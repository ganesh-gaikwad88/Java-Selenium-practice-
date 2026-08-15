package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SubmitMetods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		driver .findElement(By.linkText("Log in")).click();
		
		WebElement emailTb = driver.findElement(By.id("Email"));
		emailTb.clear();
		emailTb.sendKeys("qsp123@gamil.com");
		Thread.sleep(500);
		
		 WebElement password = driver.findElement(By.id("Password"));
		 password.clear();
		 password.sendKeys("sjwduedheu");
		 Thread.sleep(500);
		 
		 WebElement login = driver.findElement(By.xpath("//input[@value='Log in']"));
		 login.submit();
		 Thread.sleep(3000);
		 
		 driver.quit();
		
	}
	

}
