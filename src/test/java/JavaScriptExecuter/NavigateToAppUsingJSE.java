package JavaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToAppUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		 // launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the webpage
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application using javascript executor
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.location=arguments[0]","https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.quit();

	}

}
