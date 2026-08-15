package toHandlingPopUp;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToHandleFlieUploadPopUp {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://omayo.blogspot.com/");
		
		 WebElement fileUploadButton = driver.findElement(By.id("uploadfile"));
		Actions act = new Actions(driver);
		act.click(fileUploadButton).perform();
		
		Runtime.getRuntime().exec("./autoItPrograms/OmayoFlieUploadPopUp2.exe");
		Thread.sleep(5000);
		
		driver.quit();
		
		
        
		
	}

}
