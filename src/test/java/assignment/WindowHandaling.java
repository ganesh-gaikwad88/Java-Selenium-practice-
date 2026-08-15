package assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;


public class WindowHandaling {
	
	public static void main(String[] args) throws InterruptedException, IOException  {
		String DateTime = LocalDateTime.now().toString();
		
		String date = DateTime.replaceAll(":", "-");
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleWindow?sublist=2");
		
		WebElement MultipleTb = driver.findElement(By.linkText("Multiple Windows"));
	    WebElement ShopnowButton = driver.findElement(By.xpath("//button[text()='Shop Now']"));
		
		Actions act = new Actions(driver);
		act.click(MultipleTb).perform();
		act.click(ShopnowButton).perform();
		
		Set<String> AllWindowId = driver.getWindowHandles();
		
		String ExpectedWindow="Demoapps - High-Performance Laptop";
		
		
		for(String We:AllWindowId) {
			driver.switchTo().window(We);
			
			String actualTitle = driver.getTitle();
			
			if(actualTitle.equals(ExpectedWindow)) {
				break;
			}
		}
		
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		driver.findElement(By.xpath("//*[name()='svg']")).click();
		TakesScreenshot ts= (TakesScreenshot)driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File dest = new File("./screenshots/dws"+date+".png");
		
		FileHandler.copy(src, dest);
		
		Thread.sleep(5000);
		
		driver.quit();
		
		
		
	}

}
