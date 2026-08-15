package syncronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// to declare implicit wait 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));// to declare explicit wait 
		
        driver.get("https://omayo.blogspot.com/");// to launch a web application 
		
		WebElement CheckButton = driver.findElement(By.xpath("//button[text()='Check this']"));
		CheckButton.click();
		WebElement mrCheckBox = driver.findElement(By.id("dte"));
		//to apply explicit wait and make script wait until the check box became clickable  
		wait.until(ExpectedConditions.elementToBeClickable(mrCheckBox)).click();
		
		Thread.sleep(5000);// not required and not recommended  just apply for observation
		driver.quit();
		
		
	}

}
