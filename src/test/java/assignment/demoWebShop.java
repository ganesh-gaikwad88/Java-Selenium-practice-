package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoWebShop {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	 WebElement RegisterLink = driver.findElement(By.linkText("Log in"));
	 RegisterLink.click();
	 Thread.sleep(1000);
	 WebElement emailtb = driver.findElement(By.id("Email"));
	WebElement password = driver.findElement(By.id("Password"));
	
	Point emailLocation = emailtb.getLocation();
	Dimension emailsize = emailtb.getSize();
	
	Point passLocation = password.getLocation();
	Dimension passsize = emailtb.getSize();
	int  leftAllignmentDiff = emailLocation.getX()-passLocation.getX();
 
	if(leftAllignmentDiff>-5 && leftAllignmentDiff<5) {
		System.out.println("left allignment is perfect");
	}
	else {
		System.out.println("left allignment is perfect");
	}
	
	int rightAllignment = (emailLocation.getX()+emailsize.getWidth())-(passLocation.getX()+emailsize.getWidth());
	 
	if(rightAllignment>-5 &&rightAllignment<5) {
		System.out.println("right allignment is perfect  ");
		
	}
	else {
		System.out.println("the right allignment is not perfect");
	}
      
	int overlap = passLocation.getY()-(emailLocation.getY()+emailsize.getHeight());
	System.out.println(overlap);
	
	if(overlap>0) {
		System.out.println("text box is not overlaped");
	}
	else {
		System.out.println("textbox is overlaped");
	}
	
	
	
}
}
