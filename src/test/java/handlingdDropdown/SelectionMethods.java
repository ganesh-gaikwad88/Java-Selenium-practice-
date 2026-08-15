package handlingdDropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectionMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(By.id("drop1"));
		//create the object of select class and specify which dropdown to handle 
		Select sel = new Select(dropdown);
		sel.selectByIndex(3);//to select 
		Thread.sleep(1000);
		sel.selectByValue("def");
		Thread.sleep(1000);
		sel.selectByVisibleText("doc 4");
		Thread.sleep(1000);
		//sel.deSelectByContainsVisibleText("doc 4");// it throw Unsuportedoperationexaption
		
		
	}

}
