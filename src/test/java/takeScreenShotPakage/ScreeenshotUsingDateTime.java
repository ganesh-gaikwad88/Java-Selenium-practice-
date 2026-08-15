package takeScreenShotPakage;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreeenshotUsingDateTime {
public static void main(String[] args) throws InterruptedException, IOException {
	
	String DateTime = LocalDateTime.now().toString();
	//System.out.println(DateTime);
	String date = DateTime.replaceAll(":", "-");
	//System.out.println(date);
	
		WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	
	// To type cast the Ref Variable of webdriver into the Take screenShot 
	TakesScreenshot Ts = (TakesScreenshot)driver;
	
	//To store the screenshot temporarily  to take the screenshot 
	File src = Ts.getScreenshotAs(OutputType.FILE);
	
	// to specify where to store the screenshot with what name and what extension 
	File dest = new File ("./screenshots/dws"+date+".png");
	
	//to copy and paste the screen shot in the specified location 
	FileHandler.copy(src, dest);
	
}
}
