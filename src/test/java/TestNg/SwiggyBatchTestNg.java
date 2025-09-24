package TestNg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class SwiggyBatchTestNg  {
	@Test
	public void swiggy() {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://www.swiggy.com/");
		System.out.println("swiggy");
	}


}
