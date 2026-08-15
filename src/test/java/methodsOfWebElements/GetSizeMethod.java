package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSizeMethod {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	//  To click  the  on the login link
	driver.findElement(By.linkText("Log in")).click();
	//find the email text box field 
	WebElement emailTb = driver.findElement(By.id("Email"));
	//to find the email text box  height and width
	Dimension size = emailTb.getSize();
	int height = size.getHeight();
	
	int width = size.getWidth();
	
	System.out.println("Hight of email Text box--> "+height);// to printing the height of the email text box

	System.out.println("Width of email text box--> "+width);// to printing the height of the email text box
	
	driver.quit();
}

}
