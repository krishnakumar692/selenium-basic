package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAuthenticationPopup {

	public static void main(String[] args) throws InterruptedException {
		 // launch the browser
		WebDriver driver =  new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to a webpage
		driver.get("https://admin:admin@demoapps.qspiders.com/ui/auth?sublist=0");
		Thread.sleep(3000);
		
		driver.quit();

	}

}
