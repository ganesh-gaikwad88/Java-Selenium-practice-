package handlingdDropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetWrappedMethod {
	public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	Thread.sleep(2000);
	
	WebElement animalDD = driver.findElement(By.id("animals"));//to find the multi select dropdown 
     Select sel = new Select(animalDD);//create object of select class to handle the dropdown
     if (sel.isMultiple()){
    	 System.out.println("Animal dropDown is multi Selected ");
     }
     else {
    	 System.out.println("Animal dropdown is not multiselect ");
     }
     
     System.out.println("======all the options======");
     
     List<WebElement> AllOptions = sel.getOptions();// to fetch the all the options 
     for(WebElement option:AllOptions) {
    	System.out.println(option.getText());
    	Thread.sleep(500);
     }
     
     System.out.println(" === all the options from the dropdown using getWrapped element method ");
     WebElement allops = sel.getWrappedElement();//to to fetch the all the options 
     System.out.println(allops.getText());//to print all the options from the dropdown 
     
     Thread.sleep(3000);
     driver.quit();
     
     }
}