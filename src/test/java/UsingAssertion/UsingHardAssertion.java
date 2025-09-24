package UsingAssertion;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class UsingHardAssertion {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		
		//validate the webpage
		//if(driver.getTitle().contains("Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!")){
		//System.out.println("test pass");
		//}
		//else {
		//	System.out.println("test fail");
	//	}
		
		//using hard assert
		//Assert.assertEquals(driver.getTitle(),"Online Shopping Site for Mobiles, Electronics" );
		//Assert.assertNotNull(driver);
		//Assert.assertTrue(driver.getCurrentUrl().contains("flipcart"));
		
		//fail the test script
		Assert.fail();
		driver.quit();
	}

}
