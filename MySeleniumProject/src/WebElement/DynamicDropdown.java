package WebElement;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();

		driver.findElement(By.cssSelector("[id=\"searchDropdownBox\"]")).click();
		Thread.sleep(3000);
		
		List<WebElement> option = driver.findElements(By.xpath("//select[@id=\"searchDropdownBox\"]/option"));
		
		int count = option.size();
		
		for(int i=0;i<count;i++)
		{
			String Text = option.get(i).getText();
			System.out.println(Text);
			if(Text.equalsIgnoreCase("Watches"))
			{
				option.get(i).click();
				break;
			}
		}
		
		System.out.println("The No. of option availabale in Dropdown are:" +count);
		
	}

}