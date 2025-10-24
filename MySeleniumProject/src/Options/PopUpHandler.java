package Options;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUpHandler {

	public static void main(String[] args) {
			
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/flights/");
		driver.manage().window().maximize();
		
		//Handle pop up
		try 
		{
			driver.findElement(By.xpath("//p[text()=\"Login/Signup for Best Prices\"]"));
			driver.findElement(By.xpath("//p[text()=\"Login or Create Account\"]/../..")).click();
		}
		catch(NoSuchElementException e)
		{
			System.out.println("Pop up not found");
		}

	}

}
