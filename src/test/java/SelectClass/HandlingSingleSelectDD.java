package SelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingSingleSelectDD {

	public static void main(String[] args) throws InterruptedException {
		 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//implicit wait statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(3000);
		//identify dropdown
		
		WebElement dd = driver.findElement(By.id("searchDropdownBox"));
		
		//create an object of select class
		
		Select s = new Select(dd);
		
		//select an option with index
		
		s.selectByIndex(7);
		Thread.sleep(3000);
		
		//select option by value
		
		s.selectByValue("search-alias=amazon-devices");
		Thread.sleep(3000);
		
		//select option by using visible text
		
		s.selectByVisibleText("Video Games");
		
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
		 
			//check whether dropdown is multi select dropdown
			System.out.println("multi select dd: "+s.isMultiple());
			 driver.quit();
		
		
	}

}
