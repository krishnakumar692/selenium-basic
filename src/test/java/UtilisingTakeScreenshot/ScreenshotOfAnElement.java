package UtilisingTakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryStream.Filter;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotOfAnElement {

	public static void main(String[] args) throws InterruptedException, IOException {
		 //launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(3000);
		
		WebElement flipcart = driver.findElement(By.xpath("//img[@title=\"Flipkart\"]"));
		
		File scr = flipcart.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ElementSS/FK.png");
		FileUtils.copyFile(scr, dest);
		
		driver.quit();
		

	}

}
