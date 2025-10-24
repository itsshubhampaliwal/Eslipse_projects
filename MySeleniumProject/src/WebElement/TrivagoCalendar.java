package WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TrivagoCalendar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.trivago.in/"); 
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement click =driver.findElement(By.xpath("//input[@id=\"input-auto-complete\"]"));
		click.click();
		click.sendKeys("Mumbai");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[@class=\"block px-2 bg-white text-left disabled:opacity-50 disabled:cursor-default w-full 2xl:rounded-l-sm flex items-center border-r-0 h-11\"]")).click();
		
		
		driver.findElement(By.xpath("//button[@class=\"absolute top-0 left-0\"]")).click();
		
		
	
		

	
	}

}
