package methodsOfWebElements;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeMethod {
	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver =new ChromeDriver();
	
    driver.manage().window().maximize();
    driver.get("https://demowebshop.tricentis.com/");
    Thread.sleep(1000);
    //storing the value value of "value attribute name" for entering the email inside the 
    //email text Box 
    String email = "qsp123@gmail.com";
    
    driver .findElement(By.linkText("Log in")).click();
    Thread.sleep(1000);
    //to find email text box
	WebElement emailTb = driver.findElement(By.id("Email"));
	emailTb.clear();
	emailTb.sendKeys(email);
	Thread.sleep(500);
	@Nullable
	String attValue = emailTb.getAttribute("value"); //to fetch the value of value attribute 
	  System.out.println(attValue);
	  //to compare a entered value with attribute value 
	  if (email.equals(attValue)) {
		  System.out.println("email is entered correctly");
		  }
	  else {
		  System.out.println("email is not enterd correctly");
	  }
	  
	  driver.quit();
	}
}
