package xpathLogicalOperator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_HW_Assignment {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blinkit.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='select-locality']")).sendKeys("qspider wakad");
		Thread.sleep(1000);
	    driver.findElement(By.xpath("(//div[starts-with(@class,'LocationSearchList')])[2]")).click();
	    driver.findElement(By.xpath("(//div[.='ADD'])[last()-1]")).click();
	    driver.findElement(By.xpath("(//div[.='ADD'])[4]")).click();
	    
		
		
	}

}
