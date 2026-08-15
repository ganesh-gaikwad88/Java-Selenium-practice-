package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_omayo_click {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		WebElement fileUploadButton = driver.findElement(By.id("uploadfile"));
		
		//fileUploadButton.click; // not able to click InvalidArgumentException
		
		Actions act = new Actions(driver);
		
		//act.click(fileUploadButton).perform();
		
		act.moveToElement(fileUploadButton).click().build().perform();
		driver.quit();
	}

}
