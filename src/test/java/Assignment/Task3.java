package Assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task3 {

	public static void main(String[] args) throws InterruptedException, IOException {
		         // launch the browser
				WebDriver driver = new ChromeDriver();
				//maximize the window
				driver.manage().window().maximize();
				//implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
				//navigate to an app
				driver.get("https://shoppersstack.com/");
				Thread.sleep(3000);
				//mouse hovering on kids 
				WebElement kids = driver.findElement(By.id("kids"));
				Actions act = new Actions(driver);
				
				act.moveToElement(kids).perform();
				//clicking on tshirt option
				WebElement tshirt = driver.findElement(By.xpath("//a[text()='T-Shirts']"));
				act.click(tshirt).perform();
				//clicking on product
				WebElement product = driver.findElement(By.xpath("//span[text()='Boys Printed Pure Cotton T Shirt '] "));
				act.click(product).perform();
				//clicking on compare button
				driver.findElement(By.id("compare")).click();
				
				
				Set<String> wids = driver.getWindowHandles();
				driver.get("https://www.amazon.in/");
				driver.manage().window().maximize();
				driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles");
				
				//step-1 : Downcast screenshot with webdriver ref variable
				TakesScreenshot ts = (TakesScreenshot)driver;
				
				
				//step-2 : Take the screenshot and store it  in temp file
				
				File scr = ts.getScreenshotAs(OutputType.FILE);
				
				//step-3 : create a new empty file
				File dest = new File("./screenshot/amazon.png");
				
				//step-4 : copy the screenshot from src to dest
			    //FileHandler.copy(scr, dest);
				
				//using fileutils
			    FileUtils.copyFile(scr, dest);
			    driver.quit();

				/*//iterate all the window ids
				for(String s : wids) {
					//switch the window
					driver.switchTo().window(s);
					
					if(driver.get(s)) {
					
						driver.findElement(By.xpath("")).click();
						Thread.sleep(3000);*/
				
				
	}

}
