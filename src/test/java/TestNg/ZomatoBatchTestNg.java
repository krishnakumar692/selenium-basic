package TestNg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class ZomatoBatchTestNg  {
	@Test
	public void zomato() {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://www.zomato.com/hyderabad/delivery");
		System.out.println("zomato");
	}

}
