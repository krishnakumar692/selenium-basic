package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUploadUsingSendkeys {

	public static void main(String[] args) throws InterruptedException {
		//  // launch the browser
		WebDriver driver =  new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to a webpage
		driver.get("https://the-internet.herokuapp.com/upload");
		
		driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\hp\\Desktop\\krishna_cv_2.doc");
		Thread.sleep(3000);
		
		driver.quit();


	}

}
