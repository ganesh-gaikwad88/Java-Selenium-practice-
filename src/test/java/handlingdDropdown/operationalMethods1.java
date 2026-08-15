package handlingdDropdown;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class operationalMethods1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		WebElement carsDD = driver.findElement(By.id("multiselect1"));//to find the multi select dropdown 
	     Select sel = new Select(carsDD);//create object of select class to handle the dropdown
	     
	     //to verify the dropdown is muliti select or single select
	     if(sel.isMultiple()) {
	    	 System.out.println("Car dropdown is multi select ");
	     }
	     else {
	    	 System.out.println("Cars dropdown is not multi select");
	    	 
	     }
	     
	   List<WebElement> allcars = sel.getOptions();//to fetch all the options inside the multi select dropdown 
	   
	   for (WebElement car:allcars) {
		   @Nullable
		String value = car.getAttribute("value");// to fetch the value of each option 
		   sel.selectByValue(value);//to select all the option using their value
		   Thread.sleep(500);
		   
	   }
	   sel.deselectAll();
		
	}

}
