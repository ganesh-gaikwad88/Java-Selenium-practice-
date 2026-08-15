package handlingdDropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class operationMethods2 {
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
	     
	     sel.selectByIndex(8);//to select the rabbit based on index 
	     Thread.sleep(1000);
	     sel.selectByValue("fox");
	     Thread.sleep(1000);
	     
	     sel.selectByVisibleText("Deer");//to select by visible text 
	     Thread.sleep(1000);
	     
	     System.out.println("---------First selected option----------");
	     WebElement FirstSelectedOption = sel.getFirstSelectedOption();
	     
	     
	     System.out.println("========all the selected options from animal dropdown==========");
	     List<WebElement> selctedOptions = sel.getAllSelectedOptions();
	     for(WebElement selctedOption:selctedOptions) {
	    	 System.out.println(selctedOption.getText());
	    	 
	     }
	     
	     System.out.println("======all the options======");
	     List<WebElement> AllOptions = sel.getOptions();
	     
	     for(WebElement option:AllOptions) {
	    	System.out.println(option.getText());
	    	Thread.sleep(500);
	     }
	     
	     System.out.println("  ");
	     
	     AllOptions.removeAll(selctedOptions);//to remove all selected options from the dropdown 
	     
	     
	     for(WebElement unSelectedOptions:AllOptions) {
	    	 System.out.println(unSelectedOptions.getText());//to print all the unselected optipn 
	    	 Thread.sleep(500);
	    	 
	     }
	    
	}

}
