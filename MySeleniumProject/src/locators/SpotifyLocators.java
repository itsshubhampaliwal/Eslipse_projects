package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SpotifyLocators {

	public static void main(String[] args) {
		
		// Instantiation of browser by using WebDriver interface (Created an object to use abstracted method)
		
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://accounts.spotify.com/en/login?continue=https");
		
		// Finding different element of a webpage by using different locators like name,id,Css,Xpath,Classname,LinkText
		
		driver.findElement(By.id("login-username")).sendKeys("xyz@gmail.com");
		driver.findElement(By.id("login-password")).sendKeys("Password@123");
		driver.findElement(By.className("Type__TypeElement-goli3j-0 dmuHFl sc-hKwDye eKDPqH"));
		
		
	}

}
