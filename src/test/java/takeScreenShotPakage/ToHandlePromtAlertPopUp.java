package takeScreenShotPakage;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToHandlePromtAlertPopUp {
	
	public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
			

			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));// to declare Implicit wait
			
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15)); // to declare Exlicit wait
			
			driver.get(" https://the-internet.herokuapp.com/javascript_alerts "); // to lunch the application
			

			driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click(); 
			Thread.sleep(500);
			
			Alert promptAlert = driver.switchTo().alert();
			

			String message = promptAlert.getText(); // to get the text present in the popups
			System.out.println(message);
			
			promptAlert.dismiss(); // to click on OK button
			Thread.sleep(500);
			
			driver.close();

		}

	}


