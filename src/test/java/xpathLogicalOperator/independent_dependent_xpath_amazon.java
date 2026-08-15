package xpathLogicalOperator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class independent_dependent_xpath_amazon {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[id='twotabsearchtextbox']")).sendKeys("iphone 17 pro");
		
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		WebElement AddToCart=driver.findElement(By.xpath("//span[contains(text(),'iPhone 17 Pro Max 256 GB: 17.42 cm (6.9')]/../../../..//button[text()='Add to cart']"));
		AddToCart.click();
		
			}

}
