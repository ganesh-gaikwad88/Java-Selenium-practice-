package methodsOfActionsClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveByOffset {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		
		//driver.findElement(By.xpath())
		
		Actions act = new Actions(driver);
		
		act.moveByOffset(590, 40).perform();//to move curser to the Genz
		
		act.moveByOffset(271-590, 0).perform();//to move the to the women
		
		Thread.sleep(5000);
        driver.quit();
	}

}
