package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelector_assignment {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.get("https://www.easemytrip.com/");
		 
		 Thread.sleep(2000);
		 
		 driver.findElement(By.cssSelector("#ddate")).click();
		 driver.findElement(By.cssSelector("[id=\"trd_3_18/03/2026\"]")).click();
		 
		 
	}

}
