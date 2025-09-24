package Assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task1 {

	
		/*public static void main(String[] args) throws InterruptedException, IOException {
			 //launch the browser
			WebDriver driver = new ChromeDriver();
			//maximize the window
			driver.manage().window().maximize();
			//implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			//navigate to an application
			driver.get("https://www.ajio.com/");
			Thread.sleep(3000);
			
			WebElement kids = driver.findElement(By.xpath("//span[text()='KIDS']"));
			Actions act = new Actions(driver);
			act.moveToElement(kids).perform();
		    driver.findElement(By.linkText("Pepe Jeans")).click();
		    
            Thread.sleep(3000);
		
		   driver.findElement(By.id("sortBy")).click();
		   driver.findElement(By.xpath("//option[@value=\"newn\"]")).click();
		   
		 //step-1 : Downcast screenshot with webdriver ref variable
			TakesScreenshot ts = (TakesScreenshot)driver;
			
			
			//step-2 : Take the screenshot and store it  in temp file
			
			File scr = ts.getScreenshotAs(OutputType.FILE);
			
			//step-3 : create a new empty file
			File dest = new File("./ajio/ajio.png");
			
			//step-4 : copy the screenshot from src to dest
		    //FileHandler.copy(scr, dest);
			
			//using fileutils
		    FileUtils.copyFile(scr, dest);
		    
		   WebElement price = driver.findElement(By.xpath("//strong[text()='₹1,169']"));
		   System.out.println(price);
		    driver.quit();*/
            
public static void main(String[] args) throws InterruptedException, IOException {
		
		//launch the browser
		WebDriver driver = new ChromeDriver();
				
		//maximize the browser
		driver.manage().window().maximize();
				
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("https://www.snapdeal.com/");
		Thread.sleep(3000);
		
//1.MOUSEHOVER
		//identify the element
		WebElement mh = driver.findElement(By.xpath("//span[text()=\"Men's Fashion\"]"));
						
		//create an object of actions class and right click on an element
		Actions act = new Actions(driver);
		act.moveToElement(mh).perform();
		Thread.sleep(3000);
		
//2.CLICK ON ONE ELEMENT
		
		//identify the element
		driver.findElement(By.xpath("//a[@data-index='1.1.2']//span[text()='Sports Shoes']")).click();
			
//3. DROPDOWN
		
		//identify the element
		WebElement sortarrow = driver.findElement(By.xpath("//i[@class='sd-icon sd-icon-expand-arrow sort-arrow']"));
		sortarrow.click();
		
		//drag and drop element
	    WebElement FA = driver.findElement(By.xpath("//li[@data-sorttype='rec']"));
	    FA.click();
	    
//4. TAKESSCREENSHOT OF PAGE 
	    
	    //Step 1: Downcast takesScreenShot<<i>> with webDriver<<i>> ref variable
	    TakesScreenshot ts = (TakesScreenshot)driver;
	  		
	  	//Step 2: take the screenShot and store it in temp file 
	  	File src = ts.getScreenshotAs(OutputType.FILE);
	  		
	  	//step 3: create a new empty file 
	  	File dest = new File("./mine/snapdeal.png");
	  		
	  	//step 4: copy the screenShot from src to dest
	  	FileUtils.copyFile(src, dest);		
	  	
//5. FETCH THE PRICE OF ELEMENT
	  	
		 //step 1: Downcast takesScreenShot<<i>> with webDriver<<i>> ref variable
		 WebElement shoe = driver.findElement(By.xpath("//span[text()='Rs.  1,544']"));
		  		
		 //step 2: take the screenShot and store it in temp file 
		 File scr1 = shoe.getScreenshotAs(OutputType.FILE);
		  		
		 //step 3: create a new empty file 
		 File dest1 = new File("./eleSS/snapdeal.png");
		  		
		 //step 4: copy the screenShot from src to dest
		 FileUtils.copyFile(scr1, dest1);	  	
		 
		 System.out.println(shoe.getText());
		
		//close the driver
		driver.quit();
		
			
			

	}

}
