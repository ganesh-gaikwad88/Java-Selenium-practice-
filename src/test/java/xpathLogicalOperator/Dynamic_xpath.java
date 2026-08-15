package xpathLogicalOperator;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_xpath {
	public static void main(String[] args)  {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));
		
		driver.get("https://www.amazon.in/");
		
		Scanner sc=new Scanner (System.in);
		System.out.println("enter product name ");
		String prodName = sc.nextLine();
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys(prodName);
		
		driver.findElement(By.xpath("//a[starts-with(.,'"+prodName+"')]/../..//button[.='Add to cart']")).click();
		
		
		
		
	}

	

	
	}


