package xpathLogicalOperator;

import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class XpathByAxesOnMakeMyTrip {
	
      public static void main(String[] args) throws InterruptedException {
    	  LocalDateTime systemDateTime = LocalDateTime.now();
  		System.out.println(systemDateTime);
  		String monthName = systemDateTime.getMonth().toString();
  		System.out.println(monthName);
  		String month = monthName.charAt(0)+monthName.substring(1).toLowerCase();
  		int year = systemDateTime.getYear();
  		System.out.println(year);
  		int day=systemDateTime.getDayOfMonth();
  		System.out.println(day);
  		String monthYear = month+" "+year;
  		System.out.println(monthYear);
  		
  		WebDriver driver =new FirefoxDriver();
  		driver.manage().window().maximize();
  		driver.get("https://www.makemytrip.com/");
  		Thread.sleep(2000);
  		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
  		Thread.sleep(2000);
  		driver.findElement(By.xpath("//img[@alt='minimize']")).click();
  		Thread.sleep(5000);
  		driver.findElement(By.xpath("//span[text()='Departure']")).click();
  		Thread.sleep(2000);
  		driver.findElement(By.xpath("//div[text()='"+monthYear+"']/ancestor :: div[@class='DayPicker-Month']/descendant :: p[text()='"+day+"']")).click();
  		Thread.sleep(2000);
  		driver.quit();
}
}
