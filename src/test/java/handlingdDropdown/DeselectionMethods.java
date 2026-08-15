package handlingdDropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DeselectionMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		WebElement multiSelectDD = driver.findElement(By.id("multiselect1"));
	     Select se = new Select(multiSelectDD);
	     se.selectByIndex(0);
	     Thread.sleep(1000);
	     se.selectByValue("Hyundaix");
	     Thread.sleep(1000);
	     se.selectByVisibleText("Audi");
	     Thread.sleep(1000);
	     
	     //deselecting the selected options 
	     se.deselectByIndex(2);
	     Thread.sleep(1000);
	     se.deselectByValue("volvox");
	     Thread.sleep(1000);
	     se.deselectByVisibleText("Audi");
	     Thread.sleep(4000);
	     driver.quit();
	}

}
