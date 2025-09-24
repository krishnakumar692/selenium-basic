package HandlingPopups;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChildWindowPopup {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an app
		driver.get("https://www.flipkart.com/");
		//identify the search text field and click on enter
		driver.findElement(By.name("q")).sendKeys("mobile" + Keys.ENTER);
		
		Thread.sleep(3000);
		
		//FETCHING THE PARENT window ID
		String pwid = driver.getWindowHandle();
		
		//click on the product name link
		driver.findElement(By.xpath("//div[text()='IQOO Z10X 5G (Ultramarine, 128 GB)']")).click();
		Thread.sleep(3000);
		
		//fetching all the window ids
		Set<String> wids = driver.getWindowHandles();
		
		//ietrate all the window ids
		for(String s : wids) {
			//switch the window
			driver.switchTo().window(s);
			//give the condition to stop the driver control and perform the action
			if(driver.getTitle().contains("IQOO Z10X 5G (128 GB Storage, 6GB RAM )")) {
				//click on add to cart button
				driver.findElement(By.xpath("//BUTTON[TEXT()='Add to cart']")).click();
				Thread.sleep(3000);
			}
		}
		//switch to parent window
		driver.switchTo().window(pwid);
		Thread.sleep(3000);
		
		//fetch the parent window title
		System.out.println("parent window title: " + driver.getTitle());
		//close the browser
		driver.quit();
		
			}
		
		
		
	}


