package xpathLogicalOperator;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Position_Scanner {
	public static void main(String[] args) throws InterruptedException {
	       
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);

		 Scanner sc= new Scanner(System.in);
	       System.out.println("enter product name ");
	       String prodName= sc.next();
	
	       
		driver.findElement(By.cssSelector("input[id='twotabsearchtextbox']")).sendKeys(prodName );
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[type='submit']")).click();
		Thread.sleep(2000);
	    List<WebElement>products =driver.findElements(By.xpath("(//button[contains(.,'Add to cart')])[position()<6]"));
		for(WebElement webElement:products ) {
			webElement.click();
			
			
		}
		Thread.sleep(10000);
		
		driver.quit();
       
       
	}

}
