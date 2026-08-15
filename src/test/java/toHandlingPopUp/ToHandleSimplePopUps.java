package toHandlingPopUp;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToHandleSimplePopUps {

		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub


			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));// to declare Implicit wait
			
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15)); // to declare Exlicit wait
			
			driver.get("https://omayo.blogspot.com/ "); // to lunch the application
			 
			driver.findElement(By.id("alert1")).click(); // to get simple alert popups
			Thread.sleep(500);
			
			Alert simpleAlert = driver.switchTo().alert(); // to switch the control to simple alert
			
			String message = simpleAlert.getText(); // to get the text present in the popups
			System.out.println(message);
			
			simpleAlert.dismiss(); // to click on OK button
			Thread.sleep(500);
			
			driver.close(); // to close the browser window
			
		}

	}


