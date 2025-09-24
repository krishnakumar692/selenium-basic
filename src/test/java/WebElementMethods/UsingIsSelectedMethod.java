package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIsSelectedMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement radiobtn = driver.findElement(By.id("pollanswers-1"));
		radiobtn.click();
		if(radiobtn.isSelected()) {
			System.out.println("radio btn is selected");
			
		}
		else {
			System.out.println("radio btn is not selected");

	}
		driver.quit();

}
 }
