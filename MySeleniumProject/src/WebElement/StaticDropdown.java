package WebElement;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/ref=nav_logo");
		
		driver.manage().window().maximize();
		
		Select s = new Select(driver.findElement(By.xpath("//select[@id=\"searchDropdownBox\"]")));
		List<WebElement> dropdownoption=driver.findElements(By.xpath("//select[@id=\"searchDropdownBox\"]/option"));
		
		int count=dropdownoption.size();
		System.out.println("The no. of options in the drop down are :"+count);
		
		for(int i=0;i<count;i++)
		{
			s.selectByIndex(i);
		}
		
//		int i=1;
//		while(i<count) {
//			s.selectByIndex(i);
//			i++;
//		}


	}

}