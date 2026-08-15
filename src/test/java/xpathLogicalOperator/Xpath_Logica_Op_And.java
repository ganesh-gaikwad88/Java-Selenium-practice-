package xpathLogicalOperator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Logica_Op_And {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver ();
		driver.manage().window().maximize();
		
		driver.get("https://www.zepto.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@class='c2zll' and text()='Cafe']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@data-slot-id='ProductName' and .='Chicken Keema with Pav']")).click();
		Thread.sleep(2000);
		String proprice =driver.findElement(By.xpath("(//span[@class='cp62rX c9OiKy cu4Qk6' and .='169'])[last()]")).getText();
		System.out.println( "Price --> "+proprice);
		Thread.sleep(2000);
		driver.quit();
		
		
	}
}
