package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {
	public static void main(String[]args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//button[@data-aos='fade-up']")).click();
		Thread.sleep(10000);
		driver.navigate().to("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(10000);
		driver.findElement(By.xpath("//section[@class=\"poppins text-[14px]\" and contains(.,'Check Box')]")).click();
		Thread.sleep(10000);
		driver.navigate().to("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
		Thread.sleep(10000);
		driver.findElement(By.xpath("//input[@id=\"domain_b\"]")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//input[@id=\"mode_b\"]")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//input[@id=\"mode_f\"]")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//input[@id=\"mode_g\"]")).click();
		Thread.sleep(5000);
		driver.quit();
	}

}
