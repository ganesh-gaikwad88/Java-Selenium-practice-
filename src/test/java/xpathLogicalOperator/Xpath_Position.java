package xpathLogicalOperator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Position {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver .manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		List <WebElement> RedioButtons =driver.findElements(By.xpath("(//input[@type='radio'])[position()>1 and position()<4]"));
		for(WebElement element : RedioButtons) {
			 
			element.click();
			Thread.sleep(2000);
		}
	}

}
