package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingAboveAndBelowMethods {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the webpage
		driver.manage().window().maximize();
		//navigate to webpage
		driver.get("https://www.facebook.com/");
		//identify the pass tf
		WebElement pswd = driver.findElement(By.id("pass"));
		//identify un tf
		WebElement un = driver.findElement(RelativeLocator.with(By.tagName("input")).above(pswd));
		//identify login btn
		WebElement login = driver.findElement(RelativeLocator.with(By.tagName("button")).below(pswd));
		un.sendKeys("selenium");
		pswd.sendKeys("abc123");
		login.click();
		
		Thread.sleep(3000);
         //close the browser
		driver.quit();
	}

}
