package xpathLogicalOperator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class XpathByAxesInFlipkart {
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new FirefoxDriver();
		driver.manage().window().maximize();
		 driver.get("https://www.flipkart.com/");
		 Thread.sleep(3000);
		 driver.findElement(By.cssSelector("span[role='button']")).click();
		 Thread.sleep(1000);
		WebElement Search= driver.findElement(By.xpath("//input[contains(@title,'Search for Products')]"));
		Search.sendKeys("best phone under 10000",Keys.ENTER);
		 Thread.sleep(1000);
		 WebElement add= driver.findElement(By.xpath("//div[text()='MOTOROLA g35 5G (Leaf Green, 128 GB)']/ancestor :: div[@class='nZIRY7']/descendant :: label[@']"));
		 add.click();
		  Thread.sleep(6000);
		  driver.quit();
	}

}
