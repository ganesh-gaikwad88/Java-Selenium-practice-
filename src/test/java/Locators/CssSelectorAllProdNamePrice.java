package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorAllProdNamePrice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("mobiles");
		Thread.sleep(1000);
		 driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
		 
		 Thread.sleep(1000);
		 List<WebElement> proname = driver.findElements(By.cssSelector("h2.a-size-medium"));
		 List<WebElement> proprice = driver.findElements(By.cssSelector(".a-price-whole"));
		 
		int count =Math.min(proname.size() ,proprice.size());
		
		for (int i=0 ;i<count ;i++) {
			String name =proname.get(i).getText();
			String price =proprice.get(i).getText();
			System.out.println("product name --->"+name );
			System.out.println("product price ---> Rs."+price );
		}
		
		 Thread.sleep(3000);
		 driver.close();
	}

}
