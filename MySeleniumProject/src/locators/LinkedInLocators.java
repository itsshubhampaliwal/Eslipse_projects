package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LinkedInLocators {

	public static void main(String[] args) {
		
		// Instantiation of browser by using WebDriver interface (Created an object to use abstracted method)
		
		System.setProperty("webdriver.edge.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Edge\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.linkedin.com/login?trk=homepage-basic_ispen-login-button/");
		
		// Finding different element of a webpage by using different locators like name,id,Css,Xpath,Classname,LinkText
		
		driver.findElement(By.id("username")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Password@123");
		driver.findElement(By.id("join-form-submit")).click();// ????

	}

}
