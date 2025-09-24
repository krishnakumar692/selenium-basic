package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathKeywords {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("\"https://www.facebook.com/");
		//identify the un tf and pass the text
		driver.findElement(By.xpath("//input[@name='email' or @aria-label='Email address or phone ' ]")).sendKeys("selenium");
		//identify the pass tf and pass the text
		driver.findElement(By.xpath("//input[@aria-label='Password' and @name='pass']")).sendKeys("abc123");
		//identify the login btn and click on it
		driver.findElement(By.xpath("//button[contains(@data-testid,'royal-login-button') or text()='log']")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}

}
