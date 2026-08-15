package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysMethod {
	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	 WebElement RegisterLink = driver.findElement(By.linkText("Log in"));
	 RegisterLink.click();
	 Thread.sleep(1000);
	 WebElement emailtb = driver.findElement(By.id("Email"));
	 emailtb.sendKeys("qsp123@gmail.com",Keys.TAB,"qwewrwty",Keys.ENTER);
	 
	
	}
}
