package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByStartsWithFunc {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//input[starts-with(@aria-label,'Search Amazon.in')]")).sendKeys("toys");
		driver.findElement(By.xpath("//span[starts-with(@id,'nav-search-s')]")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}

}
