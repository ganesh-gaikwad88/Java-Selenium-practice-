package assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Flipkart_MobilePrices {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//span[text()='✕']")).click();
		WebElement searchButton = driver.findElement(By.name("q"));
		searchButton.sendKeys("mobiles",Keys.ENTER);
		
		
		WebElement  firstDrag = driver.findElement(By.xpath("(//select[@class='hbnjE2'])[1]"));
		WebElement  SecondDrag = driver.findElement(By.xpath("(//select[@class='hbnjE2'])[2]"));
		
		Select se = new Select(firstDrag);
		
		se.selectByVisibleText("₹15000");
		Thread.sleep(2000);
		
		Select se1 = new Select(SecondDrag);
		
		se1.selectByVisibleText("₹20000");
		Thread.sleep(2000);
		
		
		List<WebElement> MobilePrices = driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
		
	     for(WebElement we:MobilePrices) {
	    	 
	    	String price = we.getText();
	    	System.out.println(price);
	    	Thread.sleep(500);
	    	 
	     }
	     
	     driver.quit();
	     
	     		
	}

}
