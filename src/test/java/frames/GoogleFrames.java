package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleFrames {
	public static void main(String[] args) throws InterruptedException {
		
	  WebDriver driver =new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://google.co.in");
		driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
		Thread.sleep(2000);
		
		driver.switchTo().frame(0);//to switch the control to the frame by using the index value 
		
		driver.switchTo().frame("app");//to switch the control to the frame by using the index value
		driver.findElement(By.xpath("//span[text()='Maps']")).click();
		WebElement frame = driver.findElement(By.xpath("//iframe[@role='presentation']"));
		
		driver.switchTo().frame(frame);
		
	}

}
