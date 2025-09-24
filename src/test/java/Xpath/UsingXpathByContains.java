package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByContains {

	public static void main(String[] args) throws InterruptedException {
		// launching the browser
		WebDriver driver = new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate the webpage
		driver.get("https://www.facebook.com/");
		//identify forgotten password link and click on it
		//using xpath by contains-->using attribute
		driver.findElement(By.xpath("//a[contains(text(),'Forgotten')]")).click();
		//identify tf and pass the ph no.
		//using xpath by contains--> using attribute
		driver.findElement(By.xpath("//input[contains(@aria-label,'Email a')]")).sendKeys("7972342793");
		//identify search btn and click on it
		driver.findElement(By.xpath("//button[contains(@id,'did_submit')]")).click();
		
		Thread.sleep(3000);
		
		driver.quit();
	}

}
