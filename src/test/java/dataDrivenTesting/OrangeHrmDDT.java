package dataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHrmDDT {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
          WebDriver driver = new ChromeDriver();
          driver.manage().window().maximize();
          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
          driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
          Thread.sleep(2000);
          WebElement UserName = driver.findElement(By.name("username"));
          WebElement password = driver.findElement(By.name("password"));
           File file = new File("C:\\Users\\DELL\\OneDrive\\Desktop\\orangeHRM.properties");
           
           FileInputStream fis = new FileInputStream(file);
           
           Properties prop = new Properties();
           prop.load(fis);
           String un = prop.getProperty("Username");
           String pass = prop.getProperty("Password");
            
           UserName.sendKeys(un);
           password.sendKeys(pass);
           driver.findElement(By.xpath("//button[.=' Login ']")).click();
           Thread.sleep(10000);
           driver.quit();
           
           
	}

}
