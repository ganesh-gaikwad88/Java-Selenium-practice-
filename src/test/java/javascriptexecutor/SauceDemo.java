package javascriptexecutor;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SauceDemo {
	public static void main(String[] args) throws InterruptedException {
		 ChromeOptions co = new ChromeOptions();
		 co.addArguments("--incognito");
		 Map<String,Object> prefs = new HashMap<>();
		 
//		 prefs.put("credentials_enable_service", false);
//		 
//		 prefs.put("profile.password_manager_enabled", false);
//		 prefs.put("profile.password_manager_leak_detection",false);
//		 
//		co.setExperimentalOption("prefs", prefs);
//		co.addArguments("--disable-save-password-bubble");
//		co.addArguments("--disable-notifications");
//		
		WebDriver driver= new ChromeDriver(co);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	    driver.get("https://www.saucedemo.com/");
	    
	   driver.findElement(By.id("user-name")).sendKeys("standard_user");
	   driver.findElement(By.id("password")).sendKeys("secret_sauce");
	   driver.findElement(By.id("login-button")).click();
	   WebElement facebook = driver.findElement(By.linkText("Facebook"));
       JavascriptExecutor js = (JavascriptExecutor)driver;
       js.executeScript("arguments[0].scrollIntoView(false)",facebook);
       facebook.click();
       Thread.sleep(3000);
//       String mainTab = driver.getWindowHandle();
//       for(String tab:driver.getWindowHandles())
//       {
//    	  if (!tab.equals(mainTab)) {
//    		  driver.switchTo().window(tab);
//    		  driver.close();
//    		  
//    	  }
//       }
       
       Set<String> allTab = driver.getWindowHandles();
       String tab="Sauce Labs | Facebook";
       for(String wi:allTab) {
    	   driver.switchTo().window(wi);
		String actualTab = driver.getTitle();
    	   if (actualTab.equals(tab))
    	   {
    		   driver.close();
    	   }
       }
      
     
	    
	}
}
