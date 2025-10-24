package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FlipkartLocators {

	public static void main(String[] args) {
		
		
		// Instantiation of browser by using WebDriver interface (Created an object to use abstracted method)
		
		System.setProperty("webdriver.edge.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Edge\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.flipkart.com/account/login?ret=%2Faccount%2Forders&fromMyOrdersPage=true");
		
		// Finding different element of a webpage by using different locators like name,id,Css,Xpath,Classname,LinkText
		
		driver.findElement(By.cssSelector("_2IX_2- VJZDxU")).sendKeys("itsshubhampaliwal@gmail.com");
		System.out.println("Check");
		driver.findElement(By.cssSelector("_2IX_2- _3mctLh VJZDxU")).sendKeys("Login#123");
		driver.findElement(By.className("_2KpZ6l _2HKlqd _3AWRsL")).click();
		
		

	}

}
