package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNameLocators {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
        // maximaze the webpage
		driver.manage().window().maximize();
		//navigate to webpage
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(20000);
		driver.findElement(By.name("name")).sendKeys("selenium");
		
		driver.findElement(By.name("email")).sendKeys("sel@gmail.com");
		
		driver.findElement(By.name("password")).sendKeys("abc123");
		
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
