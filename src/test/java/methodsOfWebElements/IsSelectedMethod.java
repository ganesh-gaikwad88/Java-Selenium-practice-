package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(1000);
		driver.findElement(By.linkText("Hidden Elements & AJAX")).click();
		Thread.sleep(500);
		WebElement checkBox = driver.findElement(By.id("checkbox1"));// to find the check box 
		boolean result = checkBox.isSelected();
		System.out.println("is the checkbox is selected: ");// before selecting
	}

}
