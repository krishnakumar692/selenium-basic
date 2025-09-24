package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingHiddenDivisionPopup {
	public static void main(String[] args) {
	         // launch the browser
			WebDriver driver =  new ChromeDriver();
			//maximize the window
			driver.manage().window().maximize();
			//implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			//navigate to a webpage
			driver.get("https://www.makemytrip.com/");
			//close the popup
			driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
			//find the date
			driver.findElement(By.xpath("//div[text()='September 2025']"))
			

}
	}

