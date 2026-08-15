package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCssValueMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		//to click on login link 
		 driver.findElement(By.linkText("Log in")).click();
		 Thread.sleep(500);
		 
		 //to find the email textBox 
		 WebElement emailtb = driver.findElement(By.id("Email"));
		 emailtb.clear();
		 emailtb.sendKeys("qspf",Keys.ENTER);
		 Thread.sleep(500);
		 
		 // to find the error massage 
		 WebElement ErrorMassage = driver.findElement(By.xpath("//span[@for='Email']"));
		 
		 //to fetch the color of text error
		 String errorMsgColor = ErrorMassage.getCssValue("color");
		 System.out.println(errorMsgColor);//to print the fetched color
		Thread.sleep(1000);
		 driver.quit();
	}

}
