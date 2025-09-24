package Synchronisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingImplicitelyWait {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
				WebDriver driver = new ChromeDriver();
				
				//maximize the window
				driver.manage().window().maximize();
				
				//implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
				
				//navigate the window
				driver.get("https://shoppersstack.com/");
				
				
				//identify login btn and click on it
				driver.findElement(By.id("loginBtn")).click();
				
				Thread.sleep(3000);
				//close the browser
				driver.quit();


	}

}
