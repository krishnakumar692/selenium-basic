package Synchronisation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingThread_Sleep {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate the window
		driver.get("https://shoppersstack.com/");
		Thread.sleep(15000);
		
		//identify login btn and clickk on it
		driver.findElement(By.id("loginBtn")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
