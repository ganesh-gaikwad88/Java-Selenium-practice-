package toHandlingPopUp;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ToHandleConformationPopUp {
	
	
		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub

			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));// to declare Implicit wait
			
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15)); // to declare Exlicit wait
			
			driver.get("https://omayo.blogspot.com/ "); // to lunch the application
			
			driver.findElement(By.id("confirm")).click(); // to get confirm alert popups
			Thread.sleep(500);
			
			Alert confirmationAlert = driver.switchTo().alert();
			

			String message = confirmationAlert.getText(); // to get the text present in the popups
			System.out.println(message);
			
			confirmationAlert.dismiss(); // to click on OK button
			Thread.sleep(500);
			
			driver.close();
		}

	}


