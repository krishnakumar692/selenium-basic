package POMUtilization;

import java.time.Duration;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import POM.LoginPOMPage;

public class LoginPOMTest {

	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui?scenerio=1&scenario=1");
		
		//identify the element to store address 
	/*	WebElement un = driver.findElement(By.id("name"));
		Thread.sleep(3000);
		un.sendKeys("Selenium");
	*/
		
		//restore the element address
		LoginPOMPage  l = new LoginPOMPage(driver);
		l.getNameTF().sendKeys("Selenium");
		Thread.sleep(3000);
		
		//identify the remaining element and pass the text 
		l.getEmailTF().sendKeys("selenium@test.com");
		Thread.sleep(3000);

		l.getPasswordTF().sendKeys("Test123");
		Thread.sleep(3000);

		l.getRegisterBtn().click();
		Thread.sleep(3000);

		//close the browser
		driver.quit();
	}
}
