package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Starts_with {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[starts-with(@aria-label,'Confirmation')]")).click();
		 String navi=driver.findElement(By.xpath("//nav[starts-with(@class,'nav-bar')]")).getText();
		 System.out.println(navi);
	}

}
