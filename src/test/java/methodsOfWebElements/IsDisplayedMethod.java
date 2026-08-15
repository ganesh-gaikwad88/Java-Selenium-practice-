package methodsOfWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(1000);
		driver .findElement(By.linkText("Hidden Elements & AJAX")).click();
		Thread.sleep(1000);
		WebElement inputBox2 = driver.findElement(By.id("input2"));
		boolean result = inputBox2.isDisplayed();
		System.out.println(result);
		if(!inputBox2.isDisplayed()) {
		driver.findElement(By.id("toggleInput")).click();
		}
		inputBox2.sendKeys("qspider");
	}

}
