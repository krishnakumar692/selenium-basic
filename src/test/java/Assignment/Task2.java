package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//button[.='Quick Start']")).click();
		driver.findElement(By.xpath("//section[.='Check Box']")).click();
		driver.findElement(By.xpath("//a[.='Disabled']")).click();
		
		
		WebElement email=driver.findElement(By.id("domain_a"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()",email);
		Thread.sleep(4000);
		
		WebElement sandals=driver.findElement(By.id("mode_ab"));
		js.executeScript("arguments[0].click()",sandals);
		Thread.sleep(4000);
		
		WebElement similarProduct=driver.findElement(By.id("asb"));
		js.executeScript("arguments[0].click()",similarProduct);
		Thread.sleep(4000);
		
		driver.findElement(By.id("subm")).click();
		Thread.sleep(4000);
		
		driver.quit();

	}

}
