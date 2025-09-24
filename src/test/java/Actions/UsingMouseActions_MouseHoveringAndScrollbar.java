package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingMouseActions_MouseHoveringAndScrollbar {
	
	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize
		driver.manage().window().maximize();
		//implicetely wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate
		driver.get("https://www.amazon.in/");
		//double click
		WebElement prime =driver.findElement(By.xpath("//span[text()='Prime']"));
		Actions act =  new Actions(driver);
		
		act.moveToElement(prime).perform();
		WebElement join = driver.findElement(By.linkText("Join Prime Now"));
		act.click(join).perform();
		Thread.sleep(3000);
		
		act.scrollByAmount(0, 700).perform();
		Thread.sleep(3000);
		
		WebElement music = driver.findElement(By.xpath("//h3[text()='Prime Music']"));
		
		act.scrollToElement(music).perform();
		Thread.sleep(3000);
		driver.quit();
	}
}

