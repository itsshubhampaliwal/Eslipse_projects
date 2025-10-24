package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_reference {

	public static void main(String[] args) {
		
		//Step1 - Set the system property with the browser driver name and location of the browser driver in your local system
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		
		//Step2 - Create the object of WebDriver Interface according to browser needed.
		WebDriver driver=new ChromeDriver();
		
		//Step3 - Launch UI
		driver.get("https://www.facebook.com/");
		
		//Step4 : 
		  driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
		  
		//Step5
		  driver.findElement(By.id("pass")).sendKeys("Password@123");
		  
		//Step6: 
		  driver.findElement(By.name("login")).click();

	}

}
