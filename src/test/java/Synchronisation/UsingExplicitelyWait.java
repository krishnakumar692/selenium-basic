package Synchronisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingExplicitelyWait {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
		
		
		//navigate the window
		driver.get("https://shoppersstack.com/");
		
		
		//identify login btn and click on it
	WebElement	login = driver.findElement(By.id("loginBtn"));
	
	//explicit wait using visiblity of element
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(login));
	
	login.click();
	
	//explicit wait using title contains
	wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
	System.out.println("got the title");
	
	//explicit wait using element to be clickable
	driver.findElement(By.id("Email")).sendKeys("selenium");
	driver.findElement(By.id("Password")).sendKeys("abc@123");
	WebElement loginbtn = driver.findElement(By.id("Login"));
	
	wait.until(ExpectedConditions.elementToBeClickable(loginbtn));
	
	loginbtn.click();
	
	
		
		Thread.sleep(3000);
		//close the browser
		driver.quit();

	}

}
