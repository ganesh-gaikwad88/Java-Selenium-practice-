package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesAssignment_01 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(2000);
		
		driver.switchTo().frame(0);//to switch the control inside the frame 
		
		//to find the element 
		driver.findElement(By.id("username")).sendKeys("Qspiders");
		Thread.sleep(2000);
		
		driver.switchTo().defaultContent();
		//driver.switchTo().parentFrame();
		
		driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();// to find and click on nested frame 
		Thread.sleep(2000);// to observe the 
		driver.quit();
		
	}

}
