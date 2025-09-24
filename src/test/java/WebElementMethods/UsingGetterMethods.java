package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetterMethods {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement elem = driver.findElement(By.xpath("//a[text()='Forgotten password?']"));
		System.out.println("visible text :"+elem.getText());
		System.out.println("tagname  :"+elem.getTagName());
		System.out.println("attribute value :"+elem.getAttribute("elem"));
		System.out.println("size (dimension class) of the element :"+elem.getSize());
		System.out.println("location (point class) of the element :"+elem.getLocation());
		System.out.println(elem.getRect().getDimension());
		System.out.println(elem.getRect().getPoint());
		//fetch the css value of the element
		System.out.println("css value :"+elem.getCssValue("color"));
		driver.quit();

	}

}
