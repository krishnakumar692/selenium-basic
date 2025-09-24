package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//button[@data-aos='fade-up']")).click();
		Thread.sleep(10000);
		driver.navigate().to("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(10000);
		driver.findElement(By.xpath("//a[@href=\"/ui/link\"]")).click();
		Thread.sleep(10000);
		driver.navigate().to("https://demoapps.qspiders.com/ui/link?sublist=0");
		Thread.sleep(10000);
		driver.findElement(By.xpath("//a[@id=\"women\"]")).click();
		Thread.sleep(10000);
		driver.navigate().to("https://demoapps.qspiders.com/ui/link/women?sublist=0");
		Thread.sleep(10000);
		WebElement price=driver.findElement(By.xpath("//h2[@class=\" w-full text-lg py-1\" and  contains(text(),'Bags')]/../descendant::p[@class=\"text-sm py-1\" and contains(text(),'Price: ')]"));
		System.out.println(price.getText());
		Thread.sleep(10000);
		
		driver.quit();

	}

}
