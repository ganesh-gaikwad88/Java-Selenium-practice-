package xpathLogicalOperator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonFindElementsAddToCart {
	public static void main(String[] args) throws InterruptedException {
	  WebDriver	driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.amazon.in/");
	  Thread.sleep(2000);
	  WebElement searchButton = driver.findElement(By.id("twotabsearchtextbox"));
	  searchButton.sendKeys("iphone 17",Keys.ENTER);
	  Thread.sleep(1000);
	  
	  List<WebElement> iphones = driver.findElements(By.xpath("//button[text()='Add to cart']"));
	     
	   for(WebElement element:iphones) {
		   element.click();
		   Thread.sleep(1000);
	   }
	   driver.quit();
	   
	}

}
