package webdriver_methods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Manage_Window_Position {

	public static void main(String[] args) {
		//launch empty browser 
		 WebDriver driver = new EdgeDriver ();
		 
		 //get the position  of the browser window 
		 
		Point pos = driver.manage().window().getPosition();
		System.out.println("(x,y) -->"+pos);
		System.out.println("x-->"+pos.getX());
		System.out.println("y-->"+pos.getY());
		
		//maximize the browser window 
		driver.manage().window().maximize();
		
		// agin get the positsit
		pos = driver.manage().window().getPosition();
		System.out.println("(x,y) -->"+pos);
		System.out.println("x-->"+pos.getX());
		System.out.println("y-->"+pos.getY());
		
	}
}
