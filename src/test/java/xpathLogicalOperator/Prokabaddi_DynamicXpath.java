package xpathLogicalOperator;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prokabaddi_DynamicXpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.prokabaddi.com/standings");
		Thread.sleep(2000);

		 Scanner sc= new Scanner(System.in);
	       System.out.println("enter team name  ");
	       String teamName= sc.next();
	       Thread.sleep(2000);
	     String matchesplayed=  driver.findElement(By.xpath("//div[starts-with(.,'"+teamName+"')]/../../../..//div[contains(@class,'matches-play')]")).getText();
	     String matchesWon=  driver.findElement(By.xpath("//div[starts-with(.,'"+teamName+"')]/../../../..//div[contains(@class,'matches-won')]")).getText();
	     String matcheslost=  driver.findElement(By.xpath("//div[starts-with(.,'"+teamName+"')]/../../../..//div[contains(@class,'matches-lost')]")).getText();
	         String points = driver.findElement(By.xpath("//div[starts-with(.,'"+teamName+"')]/../../../..//div[contains(@class,'points')]")).getText();
	         
	         System.out.println("...team :"+teamName+"...");
	         System.out.println("matches played "+matchesplayed);
	         System.out.println(" matches won "+matchesWon);
	         System.out.println("matches lost "+matcheslost);
	         System.out.println("total points"+points);
	         sc.close();
	         driver.quit();
	     	
	}

}
