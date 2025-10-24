package WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedbusCalendar {

	public static void main(String[] args) throws InterruptedException {

		
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();

		
		driver.findElement(By.xpath("//label[text()='Date']")).click();
		driver.findElement(By.xpath("//td[@class=\"next\"]/button")).click();
		

		List<WebElement> dates = driver.findElements(By.xpath("//td[@class=\"we day\" or @class=\"wd day\"]"));
		
		int count = dates.size();
		System.out.println(count);
		
		for( int i=0;i<count; i++) {
			
			String text = dates.get(i).getText();
			System.out.println(text);
			if(text.contains("25"))
			{
				System.out.println("check");
				dates.get(i).click();
				break;
			}

		}
		
		
		
	}

}
