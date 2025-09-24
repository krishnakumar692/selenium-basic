package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingMouseActions_DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		WebElement digit=driver.findElement(By.xpath("(//a[text()= 5000])[2]"));
		WebElement digit1=driver.findElement(By.xpath("//a[text()=\" 5000 \"]"));
		WebElement Amount1=driver.findElement(By.xpath("//ol[@id='amt8']"));
		WebElement Account2=driver.findElement(By.xpath("//ol[@id=\"loan\"]"));
		WebElement ThirdAccount=driver.findElement(By.xpath("//h3[contains(text(),'DEBIT SIDE')]/../descendant::ol[@id=\"bank\"]"));
		WebElement Amount=driver.findElement(By.xpath("//ol[@id='amt7']"));
		WebElement bank=driver.findElement(By.xpath("//a[text()=' BANK ']"));
		WebElement loan=driver.findElement(By.xpath("//a[text()=' SALES ']"));
		
		
		
		
           //drag and drop
		Actions act=new Actions(driver);
		act.dragAndDrop(digit,  Amount1).perform();
		Thread.sleep(3000);
		act.dragAndDrop(digit1, Amount).perform();
		Thread.sleep(3000);
		act.dragAndDrop(bank, ThirdAccount).perform();
		Thread.sleep(3000);
		act.dragAndDrop(loan, Account2).perform();
		WebElement text = driver.findElement(By.xpath("//a[text()='Perfect!']"));
		System.out.println(text.getText());
		
		driver.quit();
		Thread.sleep(10000);

	
	}

}
