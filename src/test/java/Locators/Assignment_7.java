package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_7 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
	
		Thread.sleep(2000);
		driver.findElement(By.name("firstname")).sendKeys("ganesh");
//		Thread.sleep(2000);

		driver.findElement(By.name("lastname")).sendKeys("gaikwad");
		//Thread.sleep(1000);
		//driver.findElement(By.)
         driver.findElement(By.xpath("//input[@name='sex' and @value='2']")).click();
		//Thread.sleep(1000);

		driver.findElement(By.name("reg_email__")).sendKeys("ganesh1233@gmail.com");
		
		//Thread.sleep(1000);
        driver.findElement(By.name("reg_passwd__")).sendKeys("ganesh123@#");
		Thread.sleep(1000);
	    driver.findElement(By.name("websubmit")).click();
	    Thread.sleep(2000);
	    driver.quit();
		 
		}

	
	

}
