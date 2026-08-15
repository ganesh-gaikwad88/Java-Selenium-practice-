package methodsOfActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKeysMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement  LoginLink = driver.findElement(By.linkText("Log in"));
		LoginLink.click();
		WebElement  emailTb = driver.findElement(By.id("Email"));
		WebElement  passwordTb = driver.findElement(By.id("Password"));
		WebElement LoginButton  = driver.findElement(By.cssSelector("input[value='Log in']"));
		
		Actions act = new Actions(driver);
		
		act.moveToElement(emailTb).sendKeys("qspiders@gmail.com").perform();
		act.pause(1000).sendKeys(passwordTb, "qspider123").perform();
		act.click(LoginButton).perform();
		
	}

}
