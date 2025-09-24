package Assignment;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task4 {
public static void main(String[] args) throws IOException {
        
        // Step 01: Convert physical file to java object
        FileInputStream fis = new FileInputStream("./src/test/resources/Data.properties");

        // Step 02: Create Properties object
        Properties prop = new Properties();

        // Step 03: Load data into Properties object
        prop.load(fis);

        // Step 04: Fetch data using keys
        String url = prop.getProperty("URL");
        String timeouts = prop.getProperty("timeouts");
        String email = prop.getProperty("email");
        String pass = prop.getProperty("pass");

        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(timeouts)));

       
        driver.get(url);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("pass")).sendKeys(pass);   
        driver.findElement(By.name("login")).click();       

        
        System.out.println("URL: " + url);
        System.out.println("timeouts: " + timeouts);
        System.out.println("Email: " + email);
        System.out.println("Password: " + pass);
    }

}
