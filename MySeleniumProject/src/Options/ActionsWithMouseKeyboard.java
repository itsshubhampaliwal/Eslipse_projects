package Options;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsWithMouseKeyboard {

	public static void main(String[] args) {
		
		
        System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
//		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@class=\"_2IX_2- VJZDxU\"]")).sendKeys("8239864040");
		driver.findElement(By.xpath("//input[@class=\"_2IX_2- _3mctLh VJZDxU\"]")).sendKeys("Login#123");
		driver.findElement(By.xpath("//button[@class=\"_2KpZ6l _2HKlqd _3AWRsL\"]")).click();
		
		Actions act = new Actions(driver);
		
		act.moveToElement(driver.findElement(By.xpath("//img[@src=\"https://rukminim2.flixcart.com/flap/128/128/image/22fddf"
				+ "3c7da4c4f4.png?q=100\"]"))).click().build().perform();
		
//		act.moveToElement(driver.findElement(By.xpath("//a[@class=\"_6WOcW9 _2-k99T\"]"))).build().perform();
		

	}

}
