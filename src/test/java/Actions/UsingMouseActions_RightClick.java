package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingMouseActions_RightClick {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the web page
		driver.manage().window().maximize();
		//implicetely wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		//identify right click element
		WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
		//create an obj of actions class and right click on an element
		Actions act = new Actions(driver);
		act.contextClick(rightclick).perform();
		
		//refresh
		driver.navigate().refresh();
		
		//double click
		WebElement doubleclick=driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		
		act.doubleClick(doubleclick).perform();
		
		Thread.sleep(3000);
		driver.quit();
		

	}

}
