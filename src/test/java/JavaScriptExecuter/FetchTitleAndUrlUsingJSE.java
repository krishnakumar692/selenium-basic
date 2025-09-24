package JavaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTitleAndUrlUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		 // launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the webpage
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application 
		driver.get("https://www.flipkart.com/");
		//fetch the title
		JavascriptExecutor js = (JavascriptExecutor) driver;
		System.out.println(js.executeScript("return document.title"));
		Thread.sleep(3000);
		//fetch the url
		System.out.println(js.executeScript("return document.URL"));
		
		//refresh the webpage
		js.executeScript("history.go(0)");
		Thread.sleep(3000);
		driver.quit();
          

	}

}
