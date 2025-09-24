package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsolutePath {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the web page
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("file:///C:/Users/hp/Desktop/samplelogin.html");
		
		//identify username text field
		WebElement un = driver.findElement(By.xpath("./html/body/input[1]"));
		un.sendKeys("selenium");
		Thread.sleep(3000);
		
		//identify password text field
		WebElement pswd = driver.findElement(By.xpath("./html/body/input[2]"));
		pswd.sendKeys("abc123");
		Thread.sleep(3000);
		
		//identify forgotten password link
		driver.findElement(By.xpath("./html/body/a")).click();
		Thread.sleep(3000);
		
        //driver.close();
		driver.quit();
	}

}
