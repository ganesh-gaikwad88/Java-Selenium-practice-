package toHandlingPopUp;

import java.time.Duration;
import java.time.LocalDateTime;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToHandelCalenderPopUp {
	public static void main(String[] args) throws InterruptedException {
		LocalDateTime ltd = LocalDateTime.now();
		//System.out.println(ltd);
		String month = ltd.getMonth().toString();
		//System.out.println(month);
		int day = ltd.getDayOfMonth();
       String monthname = month.charAt(0)+month.substring(1).toLowerCase();
	    System.out.println(monthname);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		driver.get("https://www.makemytrip.com/flights/?cmp=SEM|M|DF|B|Brand|B_M_Makemytrip_Search_Exact|Brand_Top_5_Exact|");
		Thread.sleep(2000);
	//	driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
	//	Thread.sleep(1000);
		driver.findElement(By.xpath("//img[@alt='minimize']")).click();
		
		driver.findElement(By.xpath("//span[text()='Departure']")).click();
		driver.findElement(By.xpath("//div[contains(text(),'"+monthname+"')]/../..//p[text()='"+day+"']")).click();
	
		Thread.sleep(4000);
		driver.quit();
		
	}

}

