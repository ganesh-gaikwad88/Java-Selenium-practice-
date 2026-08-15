package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickingOnElement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver .manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.oracle.com/java/technologies/javase-jdk26-doc-downloads.html");
        driver.findElement(By.linkText("jdk-26_doc-all.zip")).click();
        Thread.sleep(2000);
        
        //to find and clicking on the disabled button without enabling  it 
        WebElement disabledButton = driver.findElement(By.linkText("Download jdk-26_doc-all.zip"));
        Thread.sleep(1000);
        JavascriptExecutor js= (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click()",disabledButton);
        
     }

}
