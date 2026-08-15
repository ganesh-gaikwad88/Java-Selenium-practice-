package webdriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_Windows_SetSize {
	public static void main(String[] args) {
		//TODO Auto generated method stub 
		// setSeize(new Dimension 
		  //launch empty Web browser
		
		WebDriver driver = new ChromeDriver();
		
		
		//set the size of the web browser window 
		driver.manage().window().setSize(new Dimension(500,200));
		
		
		//get the size of the browser window 
		Dimension size = driver.manage().window().getSize();
		System.out.println("(width ,hight)of current webpage --->"+ size );
		System.out.println("width "+size.getWidth());
		System.out.println("width "+size.getHeight());

		
		
		
		
		
	}

}
