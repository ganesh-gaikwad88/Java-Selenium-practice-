package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.flipkart.com");
		Thread.sleep(3000);
		//finding the pop up cross sing element 
		driver.findElement(By.xpath("//span[text()='✕']")).click();
		WebElement searchBox = driver.findElement(By.name("q"));
		// storing get TagNanme element the tagName  of search text box 
		
		String searchBoxTagname= searchBox.getTagName();
		
		System.out.println(searchBoxTagname);// printing tagname into the console 
		
		searchBox.sendKeys("best phone under 5000",Keys.ENTER);
		Thread.sleep(500);
		//find the price of the product and and geting the text the product by using getText Method 
		WebElement price = driver.findElement(By.xpath("//div[contains(text(),'BlackZone MINIATURE ')]/../..//div[contains(@class,'hZ3P6w')]"));
		 price.getText();
		//print products value 
		System.out.println(price.getText());
		driver.quit();
		
	}

}
