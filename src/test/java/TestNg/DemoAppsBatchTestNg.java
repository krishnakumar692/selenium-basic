package TestNg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class DemoAppsBatchTestNg {
	@Test
	public void demoapp() {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
		System.out.println("demo apps");
	}
	
	

}
