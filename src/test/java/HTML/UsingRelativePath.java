package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelativePath {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to application
		driver.get("file:///C:/Users/hp/Desktop/samplelogin.html");
		
		//identify username TF and pass the text
		 driver.findElement(By.xpath("//input[1]")).sendKeys("selenium");
		 
		 //identify password TF and pass the text 
		 driver.findElement(By.xpath("//input[2]")).sendKeys("abc123");
		 Thread.sleep(3000);
		 //identify forgotten password link and click on it
		 driver.findElement(By.xpath("//a")).click();
		 Thread.sleep(3000);
		 //close the browser
		 driver.quit();

	}

}
