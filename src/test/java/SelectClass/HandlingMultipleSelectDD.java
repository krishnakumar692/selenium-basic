package SelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingMultipleSelectDD {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("Multi Select")).click();
		Thread.sleep(3000);
		
		//identify the dropdown
		WebElement multi_ssdd = driver.findElement(By.id("select-multiple-native"));
		
		Select s =  new Select(multi_ssdd);
		
		//select the options using index,value,visibility
		s.selectByIndex(2);
		Thread.sleep(3000);
		s.selectByValue("Mens Casual Slim Fit");
		Thread.sleep(3000);
		s.selectByVisibleText("Solid Gold Petite Mi...");
		
		
		//fetch all the options
		List<WebElement> options = s.getOptions();
		for(WebElement ele:options) {
			System.out.println("options: "+ele.getText());
		}
			//fetch all the selected options
			List<WebElement> list = s.getAllSelectedOptions();
		     
			for(WebElement ele:list) {
				System.out.println("selected options: "+ele.getText());
				
			}
			
			//fetch first selected options
			System.out.println("first selected options: "+s.getFirstSelectedOption());
		 
			//deselect the options
			
			s.deselectByIndex(2);
			Thread.sleep(3000);
			s.deselectByValue("Mens Casual Slim Fit");
			Thread.sleep(3000);
			s.deselectByVisibleText("Solid Gold Petite Mi...");
			Thread.sleep(3000);
			
			////check whether dropdown is multi select dropdown
			System.out.println("multi select dd: "+s.isMultiple());
			 driver.quit();
		
		
		

	}

}
