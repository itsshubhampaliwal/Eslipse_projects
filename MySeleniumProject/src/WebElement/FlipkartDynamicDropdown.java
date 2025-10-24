package WebElement;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartDynamicDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
        driver.findElement(By.xpath("//input[@class=\"_2IX_2- VJZDxU\"]")).sendKeys("8239864040");
		driver.findElement(By.xpath("//input[@class=\"_2IX_2- _3mctLh VJZDxU\"]")).sendKeys("Login#123");
		driver.findElement(By.xpath("//button[@class=\"_2KpZ6l _2HKlqd _3AWRsL\"]")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.cssSelector("input[class=\"_3704LK\"]")).sendKeys("watch");
		Thread.sleep(3000);
		List<WebElement> option = driver.findElements(By.cssSelector("ul[class=\"col-12-12 _1MRYA1 _38UFBk\"]>li"));
		
		int count = option.size();
		System.out.println(count);
		
		for(int i=0;i<count;i++)
		{
			String Text=option.get(i).getText();
			System.out.println(Text);
			
			if(Text.equalsIgnoreCase("watch for men"))
			{
				System.out.println("Inside If Loop");
				option.get(i).click();
				System.out.println("click check");
				break;
			}
		}
		System.out.println("the no. of options list are :"+count);
		

	}

}