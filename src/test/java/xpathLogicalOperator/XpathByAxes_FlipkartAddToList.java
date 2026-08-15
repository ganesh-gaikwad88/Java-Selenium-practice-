package xpathLogicalOperator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAxes_FlipkartAddToList {
public static void main(String[] args) throws InterruptedException {
	WebDriver  driver = new ChromeDriver();
	driver.manage().window().maximize();
	 driver.get("https://www.flipkart.com/");
	 Thread.sleep(3000);
	 driver.findElement(By.cssSelector("span[role='button']")).click();
	 Thread.sleep(1000);
	WebElement Search= driver.findElement(By.xpath("//input[contains(@title,'Search for Products')]"));
	Search.sendKeys("best phone under 5000",Keys.ENTER);
	 Thread.sleep(1000);
	 WebElement add= driver.findElement(By.xpath("//div[contains(text(),'Nokia 5310 Dual SIM Keypad Phone with MP3 Player')]/ancestor::div[@class='jIjQ8S']//*[name()='svg']"));
	 add.click();
	  Thread.sleep(6000);
	  driver.quit();
}
}
//driver.findElement(By.xpath("//div[contains(text(),'Nokia 5310 Dual SIM Keypad Phone with MP3 Player')]/ancestor::a[@class='k7wcnx']/descendant::div[@class='JiknFv']"