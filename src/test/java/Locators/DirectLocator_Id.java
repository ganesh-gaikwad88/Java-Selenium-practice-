package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class DirectLocator_Id {
public static void main(String[] args) throws InterruptedException  {
	WebDriver driver = new EdgeDriver();
	driver.get("https://www.instagram.com");
	
		Thread.sleep(2000);
	
	
	driver.manage().window().maximize();
	driver.getTitle();
	WebElement mobno=driver.findElement(By.id("_R_32d9lplcldcpbn6b5ipamH1_"));
	mobno.sendKeys("95366872838");
	    WebElement pass= driver.findElement(By.id("_R_33d9lplcldcpbn6b5ipamH1_"));
	    pass.sendKeys("123435");
}
}
