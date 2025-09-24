package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingNearMethod {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		//identify PSWD button
		WebElement pswd = driver.findElement(By.id("pass"));
		
		//identify UN TF
		WebElement un = driver.findElement(RelativeLocator.with(By.tagName("input")).near(pswd));
		Thread.sleep(3000);
		
		//identify login Button
		WebElement login = driver.findElement(RelativeLocator.with(By.tagName("button")).near(pswd));
		Thread.sleep(3000);
		
		un.sendKeys("Selenium");
		pswd.sendKeys("abc123");
		login.click();
		
		Thread.sleep(3000);
		//close the browser
		driver.quit();
	}

	

}
