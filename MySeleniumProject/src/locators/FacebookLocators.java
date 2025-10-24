package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FacebookLocators {
	
	public static void main(String args[]) {
		
		// Instantiation of browser by using WebDriver interface (Created an object to use abstracted method)
		

		
		WebDriver driver = WebDriverManager.chromedriver().create();
		driver.get("https://www.facebook.com/login/");
		
		// Finding different element of a web page by using different locators like name,id,Css,Xpath,Classname,LinkText
		
		driver.findElement(By.id("email")).sendKeys("8239864040");
		driver.findElement(By.name("pass")).sendKeys("8239864040");
		driver.findElement(By.name("login")).click();

		
	}

}
