package assignment;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LicIndia_hindi {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://licindia.in/hi/web/guest/home");
		WebElement lang = driver.findElement(By.xpath("//select[@name='languageId']"));
		
		Select se = new Select(lang);
		se.selectByValue("mr_IN");
		Thread.sleep(1000);
	    Alert  ConformationPop = driver.switchTo().alert();
	    String PopUp = ConformationPop.getText();
	    
	   System.out.println(PopUp);
	   
	   ConformationPop.accept();
	   Thread.sleep(5000);
	   driver.quit();
	
	    
	}

}
