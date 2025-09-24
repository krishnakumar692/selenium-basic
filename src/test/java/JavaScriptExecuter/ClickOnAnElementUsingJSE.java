
package JavaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnAnElementUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		 // launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the webpage
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		WebElement untf = driver.findElement(By.id("email"));
		
		WebElement loginbtn = driver.findElement(By.name("login"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value=arguments[1]", untf, "selenium");
		Thread.sleep(3000);
		js.executeScript("arguments[0].click()", loginbtn);
		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
