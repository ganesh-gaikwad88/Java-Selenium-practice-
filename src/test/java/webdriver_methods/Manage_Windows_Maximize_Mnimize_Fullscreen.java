package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Manage_Windows_Maximize_Mnimize_Fullscreen {
	public static void main(String[] args) {
		
	
	 //TODO Auto generated method stubs 
	
	
	//luanch empty browser window 
	WebDriver driver = new EdgeDriver();
	 
	
	//maximze the the browser window
	 driver.manage().window().maximize();
	 
	 //navigate to amazon .in application 
	   driver.get("https/www.amazon.in");
	   
	   //minimize the browser window 
	   driver.manage().window().maximize();
	

	}
}
