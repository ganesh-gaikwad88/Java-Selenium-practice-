package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetLocationMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		//to click on login link 
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(500);
		
		//to find the email text box 
		WebElement emailTb = driver.findElement(By.id("Email"));
		
		 //to fetch the location (point) of the email text box 
		Point location = emailTb.getLocation();
		
		int xaxis = location.getX();// To fetch the X-Axis location 
		int yaxis = location.getY();//To fetch the Y-axis location 
		
		System.out.println("x - axis of Email textbox--> "+xaxis);// to print the X-axis location 
		System.out.println("y - axis of Email textbox--> "+yaxis);// to print the Y-axis location
		Thread.sleep(1000);
		driver.quit();
	}

}
