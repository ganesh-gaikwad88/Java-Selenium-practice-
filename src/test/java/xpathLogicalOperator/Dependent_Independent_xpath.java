package xpathLogicalOperator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dependent_Independent_xpath {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(500);
		driver.findElement(By.name("q")).sendKeys("mobiles");
		Thread.sleep(500);
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		driver.findElement(By.xpath(""));
		
	}

}
