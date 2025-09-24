package JavaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollBar {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the webpage
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		
		//scroll the webpage using hardcoded corordinates
		//step-01 :Downcast JSE with webdriver ref variable
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//step-02 :Execute java script code
		js.executeScript("window.scrollBy(0,700)");
		Thread.sleep(3000);
		
		//scroll the webpage using element co-ordinates
		WebElement amazon=driver.findElement(By.xpath("//a[@aria-label=\"Amazon India Home\"]"));
		int xaxis = amazon.getLocation().getX();
		int yaxis = amazon.getLocation().getY();
		
		//js.executeScript("window.scrollBy("+xaxis+","+yaxis+")");
		
		//scroll the webpage using element reference variable
		//js.executeScript("arguments[0].scrollintoview(true)",amazon);
		
		//scroll till the bottom of the webpage
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
		

	}

}
