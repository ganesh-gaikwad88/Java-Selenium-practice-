package takeScreenShotPakage;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import com.google.common.io.Files;

public class ScreenshotOfWebElement {
	public static void main(String[] args) throws InterruptedException, IOException {
		String DateTime = LocalDateTime.now().toString();
		String date = DateTime.replaceAll(":","-");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/accounts/login/");
		Thread.sleep(2000);
		
		
		WebElement loginButton = driver.findElement(By.xpath("//span[text()='Log in']"));
		// To type cast the Ref Variable of webdriver into the Take screenShot 
		
		//To store the screenshot temporarily  to take the screenshot 
		File src = loginButton.getScreenshotAs(OutputType.FILE);
		
		// to specify where to store the screenshot with what name and what extension 
		File dest = new File ("./screenshots/dws"+date+".png");
		
		//to copy and paste the screen shot in the specified location 
		//FileHandler.copy(src, dest);
		Files.copy(src, dest);
	}

}
