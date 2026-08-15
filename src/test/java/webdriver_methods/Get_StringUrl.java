package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_StringUrl {
	public static void main(String[] args) {
		// TODO Auto generated method stub 
		// get (String url)
		//IT is used navigate a perticular web apllication 
		// it's return type is void 
		
		
		
		WebDriver driver = new ChromeDriver();
		 driver.get("https:/www.flipkart.com/");
	}

}
