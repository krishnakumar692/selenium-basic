package JavaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisabledElement {

	public static void main(String[] args) throws InterruptedException {
		        // launch the browser
				WebDriver driver = new ChromeDriver();
				//maximize the webpage
				driver.manage().window().maximize();
				//implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//navigate to an application
				driver.get("file:///C:/Users/hp/Desktop/samplelogin.html");
				
				
				//identify disabled username tf and pass the text
				WebElement untf = driver.findElement(By.id("user"));
				
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].value=arguments[1]", untf,"selenium");
				Thread.sleep(3000);
				
				//identify disabled login btn
				WebElement login = driver.findElement(By.id("login"));
				//enabling the button
				js.executeScript("arguments[0].checked=true", login);
				Thread.sleep(3000);
				
				login.click();
				driver.quit();

	}

}
