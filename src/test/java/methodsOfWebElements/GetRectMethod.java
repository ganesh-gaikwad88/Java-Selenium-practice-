package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRectMethod {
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
		Rectangle Rect = emailTb.getRect();
		
		int hight = Rect.getHeight();//to fetch the height of the email text box
		int width = Rect.getWidth();//to fetch the width of the email text box
		 
		int xaxis = Rect.getX();// To fetch the X-Axis location 
		int yaxis = Rect.getY();//To fetch the Y-axis location 
		
		System.out.println("Hight of email Text box--> "+hight);
        System.out.println("Width of email text box--> "+width);
		
		
		System.out.println("X - axis of Email textbox--> "+xaxis);// to print the X-axis location 
		System.out.println("Y - axis of Email textbox--> "+yaxis);// to print the Y-axis location
		Thread.sleep(1000);
		driver.quit();
	}

}
