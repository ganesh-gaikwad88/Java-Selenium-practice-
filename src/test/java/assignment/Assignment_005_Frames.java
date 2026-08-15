package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_005_Frames {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		
		
		driver.switchTo().frame("singleframe");
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Ganesh");
		
		Actions act = new Actions(driver);
		
	    WebElement iframebutton = driver.findElement(By.xpath("//a[contains(text(),'Iframe with in ')]/../."));
	   act.click(iframebutton).perform();
		
		driver.switchTo().parentFrame();
		
		String text = driver.findElement(By.xpath("//h5[text()='Nested iFrames']")).getText();
		
		System.out.println(text);
		
		
		
	}

}
