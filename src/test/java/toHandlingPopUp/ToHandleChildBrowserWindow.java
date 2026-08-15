package toHandlingPopUp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleChildBrowserWindow {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://omayo.blogspot.com/");
		
		driver.findElement(By.linkText("Open a popup window")).click();
		 
	    Set<String>	AllWindowId=driver.getWindowHandles();
	    
	     String expectedTitle = "New Window";
	     
	     for (String we:AllWindowId) {
	    	 driver.switchTo().window(we);
	    	 String actualTitle= driver.getTitle();
	    	 
	    	 if (actualTitle.equals(expectedTitle)) {
	    		 
	    		 break;
	    	 }
	    	 Thread.sleep(2000);
	    	 driver.close(); 
	     }
	     
	     //driver.close();
		
		
	}

}
