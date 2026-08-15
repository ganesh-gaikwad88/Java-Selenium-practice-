package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContextClickMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/button/buttonRight?sublist=1");
		Thread.sleep(2000);
		
		WebElement Rbutton = driver.findElement(By.id("btn_a"));
		
		Actions act = new Actions(driver);
		
		act.moveToElement(Rbutton).contextClick().pause(1000).perform();
		
		WebElement no_options = driver.findElement(By.xpath("//div[text()='No']"));
		
		act.click(no_options).perform();
		
		WebElement text = driver.findElement(By.xpath("//span[text()='You selected \"No\"']"));
		
		System.out.println(text.getText());
	}

}
