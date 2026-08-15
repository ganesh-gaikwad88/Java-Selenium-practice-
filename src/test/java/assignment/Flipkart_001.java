package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart_001 {
	public static void main(String[] args) throws InterruptedException {
		  WebDriver	driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://www.flipkart.com/");
		  Thread.sleep(4000);
		  driver.findElement(By.xpath("//span[text()='✕']")).click();
		  
		  WebElement searchButton = driver.findElement(By.name("q"));
		  searchButton.sendKeys("laptops",Keys.ENTER);
		  Thread.sleep(1000);
		  
		 // driver.findElement(By.xpath("//span[text()='65 MORE']")).click();
		//  Thread.sleep(1000);
				  
		  driver.findElement(By.xpath("//div[text()='Core i5']")).click();
		  Thread.sleep(1000);
		//  driver.findElement(By.xpath("//span[text()='Apply Filters']")).click();
		//  Thread.sleep(1000);
		  driver.findElement(By.xpath("//div[text()='Brand']")).click();
		  Thread.sleep(1000);
		  driver.findElement(By.xpath("//div[text()='HP']")).click();
		  Thread.sleep(1000);
		  driver.findElement(By.xpath("//div[text()='RAM Capacity']")).click();
		  Thread.sleep(1000);
		  driver.findElement(By.xpath("//div[text()='8 GB']")).click();
		  Thread.sleep(1000);
		  driver.findElement(By.xpath("//div[text()='Operating System']")).click();
		  Thread.sleep(1000);
		  driver.findElement(By.xpath("//div[text()='Windows 11 Home']")).click();
		  Thread.sleep(1000);
		  List<WebElement> laptops = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		   List<WebElement> prices = driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
		     
		 for(int i= 0; i<laptops.size();i++) {
			String laptopname = laptops.get(i).getText();
			for(int j= i; j<=i;j++) {
				String laptopprice = prices.get(j).getText();
				System.out.println(laptopname+" : "+laptopprice);
				Thread.sleep(500);
			}
			
			   
		   }
	}

}
