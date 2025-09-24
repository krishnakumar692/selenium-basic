package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingActionMethods {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the webpage
		driver.manage().window().maximize();
		//navigate to webpage
		driver.get("https://demowebshop.tricentis.com/");
		//enter text in tf 
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("mobile");
		Thread.sleep(3000);
		//delete the entered text
		driver.findElement(By.xpath("//input[@type='text']")).clear();
		Thread.sleep(3000);
		//enter text in tf
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("computer");
		Thread.sleep(3000);
		//click on the search btn
		driver.findElement(By.xpath("//input[@type='submit']")).submit();
		Thread.sleep(3000);
		//click on checkbox
		driver.findElement(By.id("As")).click();
		
		driver.findElement(By.id("Isc")).click();
		
		driver.findElement(By.id("Sid")).click();
		
		//click on search btn
		driver.findElement(By.xpath("//input[@class='button-1 search-button']")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}

}
