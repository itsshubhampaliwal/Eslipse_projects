package Options;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWait {


		public static void main(String[] args) throws InterruptedException {
			
			
			System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.google.co.in/");
			driver.manage().window().maximize();
			
			//Define Implicitly wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

			driver.findElement(By.cssSelector("input[class=\"gLFyf gsfi\"]")).sendKeys("Speed");
			
			List<WebElement> option = driver.findElements(By.cssSelector("ul[class=\"G43f7e\"]>li"));
			
			int count = option.size();
			
			for(int i=0;i<count;i++)
			{
				String Text = option.get(i).getText();
				System.out.println(Text);
				if(Text.equalsIgnoreCase("speed post"))
				{
					option.get(i).click();
					break;
				}
			}
			
			System.out.println("The No. of option availabale in Dropdown are:" +count);
			
		}

	}