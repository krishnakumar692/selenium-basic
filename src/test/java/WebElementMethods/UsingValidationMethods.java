package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingValidationMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		//identify the search tf 
		WebElement searchTF = driver.findElement(By.name("q"));
		
		//check whether search tf id displayed or not
		if(searchTF.isDisplayed()) {
			searchTF.sendKeys("mobile");
		}
		else {
			System.out.println("element is not displayed");
		}
		//identify search btn
		WebElement searchBTN = driver.findElement(By.xpath("//*[name()='svg'][@width='24']"));
		
		//check whether the search btn is enabled if enabled click on it
		if(searchBTN.isEnabled()) {
			searchBTN.click();
		}
		else {
			System.out.println("search btn is disabled : test fail");
		}
		
		
		//identify apple check box
		WebElement checkbox = driver.findElement(By.xpath("//div[text()='Apple']/../div[@class='XqNaEv']"));
		
		//click on the check box
		checkbox.click();
		Thread.sleep(3000);
		//check whether the click box is selected 
		if(checkbox.isSelected()) {
			System.out.println("checkbox is selected");
		}
		else {
			System.out.println("checkbox is not selected");
		}
		
		driver.quit();

	}

}
