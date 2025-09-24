package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingToLeftOfAndToRightOfMethods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

		// identify the cart link
		WebElement cart = driver.findElement(By.linkText("Cart"));
		System.out.println("cart");

		// using cart identify "login" btn and click on it
		driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(cart)).click();
		Thread.sleep(3000);

		// navigate back to home page
		driver.navigate().back();
		Thread.sleep(3000);

		try { // handle login popup and click on cross icon (x)
			driver.findElement(By.xpath("//span[text()='X']")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			System.out.println("Unable to find element");
		}

		// identify cart link
		WebElement cart_01 = driver.findElement(By.linkText("Cart"));
		
		
		
		System.out.println("About to click become a seller");
		
		driver.findElement(By.xpath("//span[@role='button']")).click();
		

		// using cart identify "become a seller" and click on it
		driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(cart_01)).click();

		Thread.sleep(3000);
		//driver.quit();

	}

}
