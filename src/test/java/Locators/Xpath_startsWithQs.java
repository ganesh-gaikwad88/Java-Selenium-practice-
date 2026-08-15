package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_startsWithQs {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://qspiders.com/course/7");
		Thread.sleep(2000);
		
		String content=driver.findElement(By.xpath("//h2[starts-with(.,' Course')]")).getText();
		System.out.println(content);
		
		 }
	}




