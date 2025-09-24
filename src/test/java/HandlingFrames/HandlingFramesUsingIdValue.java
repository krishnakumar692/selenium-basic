package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFramesUsingIdValue {

	public static void main(String[] args) throws InterruptedException {
		 // launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the webpage
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application 
		driver.get("https://www.zomato.com/hyderabad/restaurants");
		Thread.sleep(3000);
		
		//identify login link
		driver.findElement(By.linkText("Log in")).click();
		
		//switch the driver control to the frame
		driver.switchTo().frame("auth-login-ui");
		Thread.sleep(3000);
		
		//identify phn no tf
		driver.findElement(By.xpath("//input[@type='number']")).sendKeys("7845638978");
		Thread.sleep(3000);
		
		//identify quit option
		driver.findElement(By.xpath("//h2[text()='Login']/following-sibling::i")).click();
		Thread.sleep(3000);
		
		//switch the driver control to the main webpage
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		WebElement home=driver.findElement(By.xpath("//span[text()='Home']"));
		System.out.println(home.getText());
		
		driver.quit();
	}

}
