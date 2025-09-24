package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFramesUsingIndexAndWebelement {

	public static void main(String[] args) throws InterruptedException {
		 // launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the webpage
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application 
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(10000);
		driver.switchTo().frame(0);
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys("selenium");
		Thread.sleep(3000);
		driver.findElement(By.id("password")).sendKeys("abc@123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		Thread.sleep(3000);
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		WebElement review = driver.findElement(By.xpath("//p[text()='Scenarios']"));
		System.out.println(review.getText());
		driver.quit();
		
		
	}

}
