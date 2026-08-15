package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickingOnDisabledCheckBox {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	    driver.findElement(By.xpath("//li[.='Disabled']")).click();
	    Thread.sleep(2000);
	    WebElement name = driver.findElement(By.id("name"));
	    JavascriptExecutor js= (JavascriptExecutor)driver;
	    Thread.sleep(2000);
	    
	    js.executeScript("arguments[0].value='ganesh'", name);
	    
	}

}
